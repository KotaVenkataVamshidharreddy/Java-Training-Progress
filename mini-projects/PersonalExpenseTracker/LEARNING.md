# Learn by tracing PersonalExpenseTracker

## Start with a breakpoint

Open PersonalExpenseTrackerApplication.main. @SpringBootApplication enables auto-configuration and scans com.practice.expensetracker and its children for beans. Spring constructs controllers and services, injecting their dependencies through constructors. @RequiredArgsConstructor lets Lombok generate a constructor for final fields. In IntelliJ, run in Debug mode and stop inside TransactionController.add when you submit the browser form.

The static page calls fetch in app.js. Embedded Tomcat accepts the request. Spring MVC matches @RequestMapping and @PostMapping. Jackson converts JSON into a Java request record. @Valid applies Jakarta constraints before the controller runs. ApiErrors.validation handles field errors, invalid handles business input and missing returns 404. A record groups values with generated accessors. A response DTO controls which database fields travel back to the client.

## Follow one expense

1. Enter Lunch, 200, EXPENSE and FOOD. TransactionController.add receives a TransactionRequest. @Positive rejects zero, @Digits limits precision and @PastOrPresent checks the LocalDate.
2. The controller depends on the TransactionService interface. Spring supplies TransactionServiceImpl, whose @Override methods implement that contract. This is polymorphism. A test can substitute another implementation. Entry encapsulates private state, with Lombok providing accessors.
3. TransactionServiceImpl.add calls save. BigDecimal stores decimal amounts. Entries extends JpaRepository<Entry, Long>, so the compiler knows the entity and ID types. saveAndFlush sends SQL before TransactionView.from reads the generated ID and timestamps. The surrounding @Transactional method commits on return. CreationMetrics.created listens after commit, so a failed insert cannot increase expenses.transactions.created.
4. @Entity maps Entry to financial_transactions. @Enumerated(STRING) saves names such as FOOD. Category and TransactionType prevent arbitrary labels. To edit, update uses find and reuses save. findById returns an Optional. orElseThrow turns an absent ID into TransactionNotFoundException. delete checks for existence in the same transaction.
5. TransactionServiceImpl.filter validates the two dates before Entries.findByTransactionDateBetween. category and type delegate to derived Spring Data queries. Read methods inherit the class-level readOnly transaction hint.

## Practice with collections

| Method | What to watch in the debugger |
| --- | --- |
| summary and sum | An ArrayList holds a snapshot. filter keeps the requested type, map extracts each amount and reduce adds them starting at BigDecimal.ZERO. Empty input therefore totals zero. |
| views | map uses the method reference TransactionView::from to build a List of safe responses. |
| all and top | Comparator.comparing selects a sort key. sorted orders rows and limit(3) keeps at most three expenses. |
| max and min | Both return an Optional until orElseThrow handles the empty case. |
| unique | distinct removes repeated categories. collect(toSet()) produces a Set with unique members. |
| categories | collect and groupingBy build a Map backed by HashMap. reducing adds values belonging to the same key. |

Try FOOD 200, FOOD 300 and RENT 10000. The lambda in sum runs for every row. categories builds FOOD 500 and RENT 10000 in Java. Reports.categories runs SUM and GROUP BY in MySQL and receives two rows. Java streams make custom transformations easy. SQL saves network traffic and heap space for large ledgers. Reports.monthly binds the first day and the first day of the next month using placeholders. This includes every date in the selected month.

## Interview practice

**Why use BigDecimal?** It supports exact decimal addition. Construct it from text or integer values and compare numeric values with compareTo when scales may differ.

**Why have two repositories?** Entries provides entity CRUD and generated queries. Reports controls aggregate SQL directly. Both share the configured datasource.

**Quick revision.** Trace add, filter, summary and categories. Run ExpenseTest.rankings and ApiTest.crud. Predict the balance before changing a transaction and check both category reports.

## Build and configuration notes

- The parent POM manages compatible versions. The MVC starter supplies Tomcat and JSON conversion. The validation starter checks the request at TransactionController.add. Lombok runs during compilation on Java 25.
- The JPA starter supplies Hibernate and repository implementations for Entries. JDBC supplies JdbcTemplate for Reports.monthly. Connector/J connects both to MySQL.
- application.yml binds the server to loopback on 8081, reads credentials from the process environment and selects expense_tracker_db. Hibernate update creates missing application tables for local practice. Disabling open-in-view keeps database access out of response serialization.
- Actuator supplies health, info and metrics. The test starter provides JUnit Jupiter assertions and Mockito test doubles. Maven clean verify runs the tests and packages the executable JAR. Look in target/surefire-reports to distinguish executed tests from skipped integration tests.
