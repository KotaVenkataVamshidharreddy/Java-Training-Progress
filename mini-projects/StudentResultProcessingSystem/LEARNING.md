# Learn by tracing StudentResultProcessingSystem

## Start with a breakpoint

Open StudentResultProcessingSystemApplication.main. @SpringBootApplication enables auto-configuration and scans com.practice.studentbatch and its children for beans. Spring constructs controllers and services, injecting their dependencies through constructors. @RequiredArgsConstructor lets Lombok generate a constructor for final fields. In IntelliJ, run in Debug mode and stop inside BatchController.start when you submit the browser form.

The static page calls fetch in app.js. Embedded Tomcat accepts the request. Spring MVC matches @RequestMapping and @PostMapping. Jackson converts JSON into a Java request record. @Valid applies Jakarta constraints before the controller runs. ApiErrors.validation handles field errors, invalid handles business input and missing returns 404. A record groups values with generated accessors. A response DTO controls which database fields travel back to the client.

## Follow Vamshi from CSV to MySQL

1. BatchController.start receives ImportRequest. InputFiles.resolve verifies a simple CSV name and checks its real parent directory. Imports.start uses JobParametersBuilder. The job name and identifying importId define a JobInstance. inputFile travels with the execution as a non-identifying parameter so a different filename cannot silently reuse the ID.
2. TaskExecutorJobOperator.start launches work on a virtual thread. The request returns an execution ID. The JobRegistry from BatchConfig.jobRegistry holds jobs. The JDBC JobRepository stores execution state and supplies the exploration methods used by Imports.history and status. In Batch 6 these repository methods cover the older JobExplorer role.
3. BatchConfig.studentResultJob uses JobBuilder to order three Step objects. A JobExecution is one attempt. A StepExecution holds counts and a status for one step in that attempt. @StepScope gives csvReader and GradeProcessor their own state for this step. @JobScope shares ExportFiles.path across the job.
4. BatchConfig.csvReader creates a FlatFileItemReader that skips the header. StudentMapper.mapLine uses DelimitedLineTokenizer and FieldSetMapper to preserve fields, line number and original text in StudentLine. Row 2 carries ID 101 and marks 90, 85 and 95.
5. GradeProcessor.process validates the ID, name and each mark. Total 270 divided by 3 gives 90.00 percent. All subjects are at least 35, so grade returns A+ and the ResultStatus is PASS. Kiran scores 25 in maths and receives a valid F. Ravi scores 120, causing InvalidMarksException. Grade thresholds use the exact total before display rounding.
6. BatchConfig.processStudentResultsStep groups five records per transaction by default. databaseWriter builds a JdbcBatchItemWriter, binding values into a prepared statement. The student_results unique key covers import_id and student_id. GradeProcessor checks committed IDs and tracks pending IDs within a chunk. afterCompletion clears pending IDs on commit or rollback.
7. RejectListener.onSkipInRead captures malformed lines. onSkipInProcess saves validation failures and duplicate IDs with reasons. These JDBC inserts share the chunk transaction. The unique line key protects against repeats. The skip limit is 20. The retry limit is 3 for transient data access errors. Permanent write failures propagate to roll back the chunk. onSkipInWrite guards against accidentally treating such failures as skippable.
8. exportStudentResultsStep uses RejectedExport.beforeStep for rejected rows, then resultReader opens a JdbcCursorItemReader filtered by import ID. resultWriter uses FlatFileItemWriter and Csv.result to quote names and export grades. generateSummaryStep runs SummaryTask.execute once. ResultReports.summary calculates pass percentage over valid results. grades groups counts in SQL. Results and Rejections provide JPA queries for the REST views.
9. Progress.beforeJob and afterJob log timing and outcome. afterStep reports reads, writes, skips, commits and rollbacks. Check students.jobs by status, students.processed and students.rejected. The report queries persisted rows, so it remains available after process restarts.

## Restart lab

For 20 valid rows and a chunk size of five, the four groups are 1–5, 6–10, 11–15 and 16–20. If writing the third group fails, the first ten stay committed. The transaction manager rolls back 11–15. The persisted step ExecutionContext still points to the checkpoint after 10. Imports.restart submits the saved parameters with no timestamp. The next execution resumes at 11.

Run ApiTest.rollbackAndRestart to see this on large.csv. A Mockito spy throws after the third real write. The test checks ten rows, restarts via HTTP, and checks 50 unique rows after eight more chunks. ApiTest.retryTransient simulates a transient first write failure. duplicatesAndMalformedRows tests both within-chunk and cross-chunk duplicates. For a manual failure, use a fresh ID and temporarily point practice.output at an existing regular file. After the export fails, restore a writable output directory, restart the app and restart the failed ID. Keep the same input and database.

## Read the Batch 6 metadata

The JDBC starter initializes the MySQL schema packaged with Spring Batch. Inspect the tables in student_batch_db after a run.

| Table | What to inspect |
| --- | --- |
| BATCH_JOB_INSTANCE | JOB_INSTANCE_ID identifies a logical import by job name and key. |
| BATCH_JOB_EXECUTION | Multiple attempts can reference one instance. Check STATUS and times. |
| BATCH_JOB_EXECUTION_PARAMS | Each execution stores parameter names, types, values and identifying flags. |
| BATCH_STEP_EXECUTION | Children of an execution store step status, read, write, skip and rollback counts. |
| BATCH_JOB_EXECUTION_CONTEXT | Job-level state keyed by execution ID. |
| BATCH_STEP_EXECUTION_CONTEXT | Step-level restart state keyed by step execution ID, including reader position. |
| BATCH_JOB_INSTANCE_SEQ, BATCH_JOB_EXECUTION_SEQ, BATCH_STEP_EXECUTION_SEQ | MySQL sequence tables allocate unique IDs. |

**Interview question. Why keep the same import ID?** A new key creates a new instance with no saved checkpoint. Reusing the parameters lets Spring locate the failed attempt.

**Quick revision.** Trace start, csvReader, process, databaseWriter, resultWriter and execute. Compare execution IDs before and after restart and verify the instance ID stays the same.

## Build and configuration notes

- The parent POM manages compatible versions. The MVC starter supplies Tomcat and JSON conversion. The validation starter checks the request at BatchController.start. Lombok runs during compilation on Java 25.
- The JPA starter supplies Hibernate and repository implementations for Results. JDBC supplies JdbcTemplate for ResultReports.summary. Connector/J connects both to MySQL. The Batch JDBC starter adds the persistent job repository.
- application.yml binds the server to loopback on 8083, reads credentials from the process environment and selects student_batch_db. Hibernate update creates missing application tables for local practice. Disabling open-in-view keeps database access out of response serialization. The practice section controls input, output, chunk size and fault limits. Automatic job execution is disabled.
- Actuator supplies health, info and metrics. The test starter provides JUnit Jupiter assertions and Mockito test doubles. Maven clean verify runs the tests and packages the executable JAR. Look in target/surefire-reports to distinguish executed tests from skipped integration tests.
