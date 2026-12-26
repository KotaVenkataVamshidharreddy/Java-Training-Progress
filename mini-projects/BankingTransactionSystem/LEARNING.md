# Learn by tracing BankingTransactionSystem

## Start with a breakpoint

Open BankingTransactionSystemApplication.main. @SpringBootApplication enables auto-configuration and scans com.practice.banking and its children for beans. Spring constructs controllers and services, injecting their dependencies through constructors. @RequiredArgsConstructor lets Lombok generate a constructor for final fields. In IntelliJ, run in Debug mode and stop inside BankController.transfer when you submit the browser form.

The static page calls fetch in app.js. Embedded Tomcat accepts the request. Spring MVC matches @RequestMapping and @PostMapping. Jackson converts JSON into a Java request record. @Valid applies Jakarta constraints before the controller runs. ApiErrors.validation handles field errors, invalid handles business input and missing returns 404. A record groups values with generated accessors. A response DTO controls which database fields travel back to the client.

## Transfer 2000 from ACC1001 to ACC1002

1. BankController.transfer accepts its Transfer record and calls BankService.transfer through a Spring proxy. The proxy opens a REQUIRED transaction at READ_COMMITTED. BankService.post generates a reference, registers a completion callback and rejects invalid amounts.
2. Accounts.idFor fetches scalar IDs first. BankService.lock uses Accounts.findLockedById with PESSIMISTIC_WRITE. post sorts the IDs before locking. Two transfers in opposite directions acquire locks in the same order, reducing deadlock risk. An account waiting on a lock sees the updated balance before making its decision.
3. active checks each account. debit computes the candidate balance and asks AccountPolicy.forType to select a rule. SavingsAccountPolicy.minimum returns 500 and CurrentAccountPolicy.minimum returns 1000. Both override the interface method and inherit its default check. The caller uses one abstraction. Dispatch to different implementations gives polymorphism. Account keeps fields private. The custom exceptions inherit RuntimeException.
4. The sender falls from 10000 to 8000 and the receiver rises from 5000 to 7000. JPA tracks changes to both managed Account objects. Ledger.record saves a BankTransaction using History. Its two @ManyToOne links identify the parties. A deposit has no sender and a withdrawal has no recipient. REQUIRED joins the existing transaction.
5. A successful commit makes balances and history durable. BankController.receipt returns the reference. The afterCompletion callback in post records bank.operations tagged by type and outcome. A validation failure before the service starts has no transaction to count.

## Rollback lab

BankTest.rollback calls BankService.demonstrateRollback. It debits and flushes 2000, then throws a checked IOException before credit. Flush sends the change to MySQL. A commit would make it permanent. The explicit rollbackFor = Exception.class includes checked exceptions. Spring normally rolls back on an escaping RuntimeException or Error. A checked exception normally allows commit.

AuditService.failure uses REQUIRES_NEW. Spring suspends the outer transaction and uses a separate connection to insert an AuditLog through Audits. Its reference is plain text with no foreign keys to locked accounts. The audit commits independently. After the outer rollback expect 10000, 5000, no history and one audit. BankTest.rejected also exercises the normal service failure path.

**Why separate beans?** A proxy intercepts external calls. Calling this.failure inside the same object could bypass transaction advice. Ledger and AuditService are injected so their propagation rules apply. Reports.daily and statement use SUPPORTS with readOnly. They join an existing transaction when present and can execute without one. JdbcTemplate binds parameters to SQL to build statements and totals. Spring Data handles ordinary entity operations.

**Where is programmatic control?** DepositExample.deposit calls TransactionTemplate.execute to choose the boundary in Java. BankService.deposit joins that transaction. In the usual API @Transactional declares the boundary around the service method.

## ACID and isolation

- Atomicity keeps the debit, credit and history together.
- Consistency preserves rules such as minimum balances and unique references.
- Isolation controls what concurrent requests can see. BankTest.concurrent starts two withdrawals of 7000. One commits and the other finds only 3000.
- Durability means committed rows survive a normal server restart.

| Level | Example for a second balance read |
| --- | --- |
| READ_UNCOMMITTED | You might see a debit that later rolls back. |
| READ_COMMITTED | Each consistent read sees committed data. A later read can see another commit. |
| REPEATABLE_READ | InnoDB consistent reads normally reuse a snapshot. Locking reads can see newer committed changes. |
| SERIALIZABLE | Concurrent work must behave like a serial order. This may require more blocking or retries. |

**Interview question. Why lock at READ_COMMITTED?** Reading committed values alone does not reserve a balance. A write lock keeps another withdrawal from passing a stale check.

**Quick revision.** Predict balances, inspect the lock order, then compare BankTest.operations, rollback and concurrent. Use fictional money only.

## Build and configuration notes

- The parent POM manages compatible versions. The MVC starter supplies Tomcat and JSON conversion. The validation starter checks the request at BankController.transfer. Lombok runs during compilation on Java 25.
- The JPA starter supplies Hibernate and repository implementations for Accounts. JDBC supplies JdbcTemplate for Reports.daily. Connector/J connects both to MySQL.
- application.yml binds the server to loopback on 8082, reads credentials from the process environment and selects banking_db. Hibernate update creates missing application tables for local practice. Disabling open-in-view keeps database access out of response serialization.
- Actuator supplies health, info and metrics. The test starter provides JUnit Jupiter assertions and Mockito test doubles. Maven clean verify runs the tests and packages the executable JAR. Look in target/surefire-reports to distinguish executed tests from skipped integration tests.
