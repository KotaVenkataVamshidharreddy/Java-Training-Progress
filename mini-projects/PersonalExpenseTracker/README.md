# PersonalExpenseTracker

Track personal spending and compare two ways of calculating category totals. This independent Maven app serves a small HTML, CSS and JavaScript page at [http://127.0.0.1:8081](http://127.0.0.1:8081). No separate frontend setup is needed.

## Start on Windows

1. Use Java 25, Maven 3.9.16 and a running MySQL server. Open PowerShell in the folder containing this pom.xml. The wrapper downloads Maven on first use.
2. Run the following commands. The MySQL client prompts for the setup account password. The script creates expense_tracker_db and expense_tracker_db_test if missing. Use a local account with table creation and read/write privileges on the practice schema.
   
~~~powershell
Get-Content .\setup.sql | mysql -u root -p
$env:DB_USERNAME = Read-Host "MySQL username"
$env:DB_PASSWORD = [System.Net.NetworkCredential]::new("", (Read-Host "MySQL password" -AsSecureString)).Password
.\mvnw.cmd spring-boot:run
~~~

3. Open [the app](http://127.0.0.1:8081). Stop with Ctrl+C. Variables set this way last for this shell only. DB_HOST defaults to localhost and DB_PORT to 3306. Hibernate creates application tables on first startup. To add examples once, use a second PowerShell window in the same directory after startup.

~~~powershell
Get-Content .\sample.sql | mysql -u root -p
~~~

Refresh the page after loading the examples.

### IntelliJ IDEA

Open this pom.xml as a project. Select JDK 25 for the project and Maven runner, reload Maven, and enable annotation processing for Lombok. In the run configuration for PersonalExpenseTrackerApplication.main set DB_USERNAME and DB_PASSWORD, and set the working directory to this project root. Run the main method.

## Try the app

Use the form to enter income or expenses. The ledger shows the newest dates first. Amounts must be positive with at most two decimals, and dates cannot be in the future. Choose SALARY, FREELANCE, FOOD, RENT, TRAVEL, SHOPPING, ENTERTAINMENT, MEDICAL or OTHER.

With salary 45000, rent 10000, food 2000, travel 1000 and shopping 2000, GET /api/reports/summary returns

~~~json
{"totalIncome":45000,"totalExpenses":15000,"remainingBalance":30000}
~~~

The seed file is a separate 15-row January example. Both category endpoints exclude income. The date filter includes both ends. Use a real transaction ID in place of 1. PUT replaces all editable fields. DELETE permanently removes the entry.

Example request body for POST /api/transactions

~~~json
{
  "description": "Lunch",
  "amount": 200,
  "transactionType": "EXPENSE",
  "category": "FOOD",
  "transactionDate": "2026-01-01"
}
~~~

## REST reference

Run individual examples from this directory. The commands change data where indicated by the HTTP method. Choose IDs from your own responses. Import postman_collection.json as an alternative. GET and updates return 200, creation returns 201, deletion returns 204. Invalid input returns 400 and missing resources return 404.

~~~powershell
curl.exe -X POST "http://127.0.0.1:8081/api/transactions" -H "Content-Type: application/json" --data-binary "@requests/entry.json"
curl.exe -X GET "http://127.0.0.1:8081/api/transactions?sort=date"
curl.exe -X GET "http://127.0.0.1:8081/api/transactions?sort=amount"
curl.exe -X GET "http://127.0.0.1:8081/api/transactions/1"
curl.exe -X PUT "http://127.0.0.1:8081/api/transactions/1" -H "Content-Type: application/json" --data-binary "@requests/edit.json"
curl.exe -X GET "http://127.0.0.1:8081/api/transactions/category/FOOD"
curl.exe -X GET "http://127.0.0.1:8081/api/transactions/type/EXPENSE"
curl.exe -X GET "http://127.0.0.1:8081/api/transactions/filter?startDate=2026-01-01&endDate=2026-01-31"
curl.exe -X GET "http://127.0.0.1:8081/api/transactions/top-expenses"
curl.exe -X GET "http://127.0.0.1:8081/api/transactions/highest-expense"
curl.exe -X GET "http://127.0.0.1:8081/api/transactions/lowest-expense"
curl.exe -X GET "http://127.0.0.1:8081/api/reports/summary"
curl.exe -X GET "http://127.0.0.1:8081/api/reports/categories"
curl.exe -X GET "http://127.0.0.1:8081/api/reports/category-wise"
curl.exe -X GET "http://127.0.0.1:8081/api/reports/category-wise-jdbc"
curl.exe -X GET "http://127.0.0.1:8081/api/reports/monthly?year=2026&month=1"
curl.exe -X DELETE "http://127.0.0.1:8081/api/transactions/1"
~~~

## Tests and dependencies

~~~powershell
mvn clean verify
mvn dependency:tree
mvn spring-boot:run
.\mvnw.cmd clean verify
.\mvnw.cmd dependency:tree
~~~

Choose either Maven or its wrapper. With TEST_USER unset only the unit tests run. **Use a disposable local expense_tracker_db_test database for integration tests.** The test profile recreates its application tables. Use credentials restricted to that schema. Do not override the Spring datasource URL. Test HTTP servers use a random port.

~~~powershell
$env:TEST_USER = Read-Host "Test database username"
$env:TEST_PASSWORD = [System.Net.NetworkCredential]::new("", (Read-Host "Test password" -AsSecureString)).Password
$env:TEST_PORT = "3306"
.\mvnw.cmd clean verify
~~~

Read target/surefire-reports for results. ExpenseTest covers calculations and CRUD. ApiTest checks HTTP, sample data and SQL reports.

## Project map

- pom.xml selects Java 25 and Spring Boot 4.2.1. Boot manages MVC, Tomcat, Spring Data JPA, Hibernate, JDBC, validation, Actuator, Lombok, Connector/J, JUnit Jupiter and Mockito.
- src/main/java/com/practice/expensetracker contains the application, controller, service, repository, entity, DTO, enum and exception packages. Requests flow from the controller to services and repositories, then MySQL.
- src/main/resources holds application.yml and static/ for the browser page. src/test contains tests and the isolated test profile.
- LEARNING.md walks through the code and includes interview practice.

## Troubleshooting and monitoring

Open [health](http://127.0.0.1:8081/actuator/health) to check readiness, [info](http://127.0.0.1:8081/actuator/info) for app details and [metrics](http://127.0.0.1:8081/actuator/metrics) for meter names. After an operation, inspect [expenses.transactions.created](http://127.0.0.1:8081/actuator/metrics/expenses.transactions.created). Counters start from zero when the process restarts.

For access denied, verify the credentials in this run configuration. For unknown database, run setup.sql on the same server. If 8081 is busy, stop the previous run. If Maven reports an invalid target release, check that mvn -v shows JDK 25. Keep these unauthenticated apps on loopback.
