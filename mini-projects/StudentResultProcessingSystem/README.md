# StudentResultProcessingSystem

Process exam marks from local CSV files and restart failed imports. This independent Maven app serves a small HTML, CSS and JavaScript page at [http://127.0.0.1:8083](http://127.0.0.1:8083). No separate frontend setup is needed.

## Start on Windows

1. Use Java 25, Maven 3.9.16 and a running MySQL server. Open PowerShell in the folder containing this pom.xml. The wrapper downloads Maven on first use.
2. Run the following commands. The MySQL client prompts for the setup account password. The script creates student_batch_db and student_batch_db_test if missing. Use a local account with table creation and read/write privileges on the practice schema.
   
~~~powershell
Get-Content .\setup.sql | mysql -u root -p
$env:DB_USERNAME = Read-Host "MySQL username"
$env:DB_PASSWORD = [System.Net.NetworkCredential]::new("", (Read-Host "MySQL password" -AsSecureString)).Password
.\mvnw.cmd spring-boot:run
~~~

3. Open [the app](http://127.0.0.1:8083). Stop with Ctrl+C. Variables set this way last for this shell only. DB_HOST defaults to localhost and DB_PORT to 3306. Hibernate creates application tables on first startup. Spring Boot also initializes the Batch JDBC schema. Jobs start only on request.

### IntelliJ IDEA

Open this pom.xml as a project. Select JDK 25 for the project and Maven runner, reload Maven, and enable annotation processing for Lombok. In the run configuration for StudentResultProcessingSystemApplication.main set DB_USERNAME and DB_PASSWORD, and set the working directory to this project root. Run the main method.

## Try the app

Start from the project root so the application can read input/students.csv. Supply an uppercase import ID of 1–50 letters, digits, underscores or hyphens. Use a new ID for each file. POST returns HTTP 202. Use the returned executionId in place of 1. The browser polls for completion.

~~~json
{"jobName":"studentResultJob","executionId":1,"status":"STARTING","message":"Batch job submitted successfully"}
~~~

The sample gives 8 rows, 6 stored results, 5 passes, 1 fail and 2 rejections. Vamshi scores 270 and A+. Compare output/ with expected/. Try large.csv for 50 students or validation.csv for duplicates and bad input. Use one physical line per student with the same header and column order. Keep the file unchanged until the job completes. Correct infrastructure issues before restarting the latest FAILED execution. Use a fresh import for changed data. History covers the latest 100 instances.

Example request body for POST /api/batch/start

~~~json
{
  "importId": "IMPORT001",
  "inputFile": "students.csv"
}
~~~

## REST reference

Run individual examples from this directory. The commands change data where indicated by the HTTP method. Choose IDs from your own responses. Import postman_collection.json as an alternative. GET and updates return 200, creation returns 202 for submission. Invalid input returns 400 and missing resources return 404.

~~~powershell
curl.exe -X POST "http://127.0.0.1:8083/api/batch/start" -H "Content-Type: application/json" --data-binary "@requests/job.json"
curl.exe -X GET "http://127.0.0.1:8083/api/batch/status/1"
curl.exe -X GET "http://127.0.0.1:8083/api/batch/history"
curl.exe -X GET "http://127.0.0.1:8083/api/results?importId=IMPORT001"
curl.exe -X GET "http://127.0.0.1:8083/api/results/101?importId=IMPORT001"
curl.exe -X GET "http://127.0.0.1:8083/api/results/passed?importId=IMPORT001"
curl.exe -X GET "http://127.0.0.1:8083/api/results/failed?importId=IMPORT001"
curl.exe -X GET "http://127.0.0.1:8083/api/results/top?importId=IMPORT001"
curl.exe -X GET "http://127.0.0.1:8083/api/reports/summary?importId=IMPORT001"
curl.exe -X GET "http://127.0.0.1:8083/api/reports/rejected?importId=IMPORT001"
curl.exe -X GET "http://127.0.0.1:8083/api/reports/grade-wise?importId=IMPORT001"
curl.exe -X POST "http://127.0.0.1:8083/api/batch/restart/1"
~~~

## Tests and dependencies

~~~powershell
mvn clean verify
mvn dependency:tree
mvn spring-boot:run
.\mvnw.cmd clean verify
.\mvnw.cmd dependency:tree
~~~

Choose either Maven or its wrapper. With TEST_USER unset only the unit tests run. **Use a disposable local student_batch_db_test database for integration tests.** The test profile recreates its application tables. Use credentials restricted to that schema. Do not override the Spring datasource URL. Test HTTP servers use a random port.

~~~powershell
$env:TEST_USER = Read-Host "Test database username"
$env:TEST_PASSWORD = [System.Net.NetworkCredential]::new("", (Read-Host "Test password" -AsSecureString)).Password
$env:TEST_PORT = "3306"
.\mvnw.cmd clean verify
~~~

Read target/surefire-reports for results. GradeTest checks marks and grades. ApiTest simulates a temporary outage and a deliberate third-chunk failure. An error log during that test is expected. Test exports go to target/test-output.

## Project map

- pom.xml selects Java 25 and Spring Boot 4.2.1. Boot manages MVC, Tomcat, Spring Data JPA, Hibernate, JDBC, validation, Actuator, Lombok, Connector/J, JUnit Jupiter and Mockito, plus Spring Batch JDBC and Batch Test.
- src/main/java/com/practice/studentbatch contains the application, controller, service, repository, entity, DTO, enum and exception packages. Requests flow from the controller to services and repositories, then MySQL.
- src/main/resources holds application.yml and static/ for the browser page. src/test contains tests and the isolated test profile.
- LEARNING.md walks through the code and includes interview practice.

## Troubleshooting and monitoring

Open [health](http://127.0.0.1:8083/actuator/health) to check readiness, [info](http://127.0.0.1:8083/actuator/info) for app details and [metrics](http://127.0.0.1:8083/actuator/metrics) for meter names. After an operation, inspect [students.processed](http://127.0.0.1:8083/actuator/metrics/students.processed). Counters start from zero when the process restarts.

For access denied, verify the credentials in this run configuration. For unknown database, run setup.sql on the same server. If 8083 is busy, stop the previous run. If Maven reports an invalid target release, check that mvn -v shows JDK 25. Keep these unauthenticated apps on loopback.
