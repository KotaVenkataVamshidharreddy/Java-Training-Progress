# BankingTransactionSystem

Explore transfers, concurrent withdrawals and rollback with fictional money. This independent Maven app serves a small HTML, CSS and JavaScript page at [http://127.0.0.1:8082](http://127.0.0.1:8082). No separate frontend setup is needed.

## Start on Windows

1. Use Java 25, Maven 3.9.16 and a running MySQL server. Open PowerShell in the folder containing this pom.xml. The wrapper downloads Maven on first use.
2. Run the following commands. The MySQL client prompts for the setup account password. The script creates banking_db and banking_db_test if missing. Use a local account with table creation and read/write privileges on the practice schema.
   
~~~powershell
Get-Content .\setup.sql | mysql -u root -p
$env:DB_USERNAME = Read-Host "MySQL username"
$env:DB_PASSWORD = [System.Net.NetworkCredential]::new("", (Read-Host "MySQL password" -AsSecureString)).Password
.\mvnw.cmd spring-boot:run
~~~

3. Open [the app](http://127.0.0.1:8082). Stop with Ctrl+C. Variables set this way last for this shell only. DB_HOST defaults to localhost and DB_PORT to 3306. Hibernate creates application tables on first startup. To add examples once, use a second PowerShell window in the same directory after startup.

~~~powershell
Get-Content .\sample.sql | mysql -u root -p
~~~

Refresh the page after loading the examples.

### IntelliJ IDEA

Open this pom.xml as a project. Select JDK 25 for the project and Maven runner, reload Maven, and enable annotation processing for Lombok. In the run configuration for BankingTransactionSystemApplication.main set DB_USERNAME and DB_PASSWORD, and set the working directory to this project root. Run the main method.

## Try the app

Only use fictional accounts. Create two accounts in the browser or load the sample file. The first sample accounts are ACC1001 with 10000 and ACC1002 with 5000. New numbers use a UUID. Keep at least 500 in SAVINGS and 1000 in CURRENT. Deposits and withdrawals use accountNumber. Transfers use two different active accounts.

A transfer of 2000 between the original sample balances leaves 8000 and 7000. A typical response is

~~~json
{"transactionReference":"TXN…","message":"Money transferred successfully","amount":2000,"status":"SUCCESS"}
~~~

Statements accept optional startDate and endDate in YYYY-MM-DD format, inclusive. Use the operation date for daily totals. Deactivation blocks future activity. Run BankTest.rollback for the controlled failure. No public endpoint triggers that failure.

Example request body for POST /api/accounts

~~~json
{
  "accountHolderName": "Vamshi",
  "accountType": "SAVINGS",
  "initialBalance": 10000
}
~~~

## REST reference

Run individual examples from this directory. The commands change data where indicated by the HTTP method. Choose IDs from your own responses. Import postman_collection.json as an alternative. GET and updates return 200, creation returns 201. Invalid input returns 400 and missing resources return 404.

~~~powershell
curl.exe -X POST "http://127.0.0.1:8082/api/accounts" -H "Content-Type: application/json" --data-binary "@requests/opening.json"
curl.exe -X GET "http://127.0.0.1:8082/api/accounts"
curl.exe -X GET "http://127.0.0.1:8082/api/accounts/ACC1001"
curl.exe -X GET "http://127.0.0.1:8082/api/accounts/ACC1001/balance"
curl.exe -X POST "http://127.0.0.1:8082/api/transactions/deposit" -H "Content-Type: application/json" --data-binary "@requests/deposit.json"
curl.exe -X POST "http://127.0.0.1:8082/api/transactions/withdraw" -H "Content-Type: application/json" --data-binary "@requests/withdrawal.json"
curl.exe -X POST "http://127.0.0.1:8082/api/transactions/transfer" -H "Content-Type: application/json" --data-binary "@requests/transfer.json"
curl.exe -X GET "http://127.0.0.1:8082/api/transactions/history/ACC1001"
curl.exe -X GET "http://127.0.0.1:8082/api/reports/statement/ACC1001"
curl.exe -X GET "http://127.0.0.1:8082/api/reports/daily?date=2026-12-01"
curl.exe -X GET "http://127.0.0.1:8082/api/audit-logs"
curl.exe -X PATCH "http://127.0.0.1:8082/api/accounts/ACC1005/deactivate"
~~~

## Tests and dependencies

~~~powershell
mvn clean verify
mvn dependency:tree
mvn spring-boot:run
.\mvnw.cmd clean verify
.\mvnw.cmd dependency:tree
~~~

Choose either Maven or its wrapper. With TEST_USER unset only the unit tests run. **Use a disposable local banking_db_test database for integration tests.** The test profile recreates its application tables. Use credentials restricted to that schema. Do not override the Spring datasource URL. Test HTTP servers use a random port.

~~~powershell
$env:TEST_USER = Read-Host "Test database username"
$env:TEST_PASSWORD = [System.Net.NetworkCredential]::new("", (Read-Host "Test password" -AsSecureString)).Password
$env:TEST_PORT = "3306"
.\mvnw.cmd clean verify
~~~

Read target/surefire-reports for results. PolicyTest checks policy rules. BankTest checks account operations, rollback, audits and locking. ApiTest checks the HTTP API and sample records.

## Project map

- pom.xml selects Java 25 and Spring Boot 4.2.1. Boot manages MVC, Tomcat, Spring Data JPA, Hibernate, JDBC, validation, Actuator, Lombok, Connector/J, JUnit Jupiter and Mockito.
- src/main/java/com/practice/banking contains the application, controller, service, repository, entity, DTO, enum and exception packages. Requests flow from the controller to services and repositories, then MySQL.
- src/main/resources holds application.yml and static/ for the browser page. src/test contains tests and the isolated test profile.
- LEARNING.md walks through the code and includes interview practice.

## Troubleshooting and monitoring

Open [health](http://127.0.0.1:8082/actuator/health) to check readiness, [info](http://127.0.0.1:8082/actuator/info) for app details and [metrics](http://127.0.0.1:8082/actuator/metrics) for meter names. After an operation, inspect [bank.operations](http://127.0.0.1:8082/actuator/metrics/bank.operations). Counters start from zero when the process restarts.

For access denied, verify the credentials in this run configuration. For unknown database, run setup.sql on the same server. If 8082 is busy, stop the previous run. If Maven reports an invalid target release, check that mvn -v shows JDK 25. Keep these unauthenticated apps on loopback.
