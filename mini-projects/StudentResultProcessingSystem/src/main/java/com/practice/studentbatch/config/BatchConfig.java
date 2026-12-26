package com.practice.studentbatch.config;

import com.practice.studentbatch.batch.listener.Progress;
import com.practice.studentbatch.batch.listener.RejectListener;
import com.practice.studentbatch.batch.processor.GradeProcessor;
import com.practice.studentbatch.batch.reader.StudentMapper;
import com.practice.studentbatch.batch.tasklet.SummaryTask;
import com.practice.studentbatch.batch.writer.Csv;
import com.practice.studentbatch.batch.writer.ExportFiles;
import com.practice.studentbatch.batch.writer.RejectedExport;
import com.practice.studentbatch.dto.StudentLine;
import com.practice.studentbatch.entity.StudentResult;
import com.practice.studentbatch.exception.InvalidStudentException;
import com.practice.studentbatch.validation.InputFiles;
import javax.sql.DataSource;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.infrastructure.item.database.JdbcBatchItemWriter;
import org.springframework.batch.infrastructure.item.database.JdbcCursorItemReader;
import org.springframework.batch.infrastructure.item.database.builder.JdbcBatchItemWriterBuilder;
import org.springframework.batch.infrastructure.item.database.builder.JdbcCursorItemReaderBuilder;
import org.springframework.batch.infrastructure.item.file.FlatFileItemReader;
import org.springframework.batch.infrastructure.item.file.FlatFileItemWriter;
import org.springframework.batch.infrastructure.item.file.FlatFileParseException;
import org.springframework.batch.infrastructure.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.batch.infrastructure.item.file.builder.FlatFileItemWriterBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.core.io.FileSystemResource;
import org.springframework.transaction.PlatformTransactionManager;

@org.springframework.context.annotation.Configuration
@RequiredArgsConstructor
public class BatchConfig {
  @Bean
  public static org.springframework.batch.core.configuration.support.MapJobRegistry jobRegistry() {
    return new org.springframework.batch.core.configuration.support.MapJobRegistry();
  }

  private final JobRepository repository;
  private final PlatformTransactionManager transactions;
  private final DataSource dataSource;
  private final Progress progress;

  @Value("${practice.chunk}")
  private int chunkSize;

  @Value("${practice.skip}")
  private int skipLimit;

  @Value("${practice.retry}")
  private int retryLimit;

  @Bean
  @StepScope
  public FlatFileItemReader<StudentLine> csvReader(
      InputFiles files, @Value("#{jobParameters['inputFile']}") String filename) {
    return new FlatFileItemReaderBuilder<StudentLine>()
        .name("marks")
        .resource(new FileSystemResource(files.resolve(filename)))
        .linesToSkip(1)
        .lineMapper(new StudentMapper())
        .build();
  }

  @Bean
  public JdbcBatchItemWriter<StudentResult> databaseWriter() {
    return new JdbcBatchItemWriterBuilder<StudentResult>()
        .dataSource(dataSource)
        .sql(
"""
insert into student_results(import_id,student_id,student_name,maths,physics,chemistry,total_marks,percentage,grade,result_status,processed_at)
values (?,?,?,?,?,?,?,?,?,?,?)
""")
        .itemPreparedStatementSetter(
            (r, s) -> {
              s.setString(1, r.getImportId());
              s.setLong(2, r.getStudentId());
              s.setString(3, r.getStudentName());
              s.setInt(4, r.getMaths());
              s.setInt(5, r.getPhysics());
              s.setInt(6, r.getChemistry());
              s.setInt(7, r.getTotalMarks());
              s.setBigDecimal(8, r.getPercentage());
              s.setString(9, r.getGrade());
              s.setString(10, r.getResultStatus().name());
              s.setObject(11, r.getProcessedAt());
            })
        .build();
  }

  @Bean
  public Step processStudentResultsStep(
      FlatFileItemReader<StudentLine> csvReader,
      GradeProcessor processor,
      JdbcBatchItemWriter<StudentResult> databaseWriter,
      RejectListener rejects) {
    // Each committed chunk advances the reader checkpoint. A failed chunk can be replayed.
    return new StepBuilder("processStudentResultsStep", repository)
        .<StudentLine, StudentResult>chunk(chunkSize)
        .transactionManager(transactions)
        .reader(csvReader)
        .processor(processor)
        .writer(databaseWriter)
        .faultTolerant()
        .skip(InvalidStudentException.class, FlatFileParseException.class)
        .skipLimit(skipLimit)
        .skipListener(rejects)
        .retry(org.springframework.dao.TransientDataAccessException.class)
        .retryLimit(retryLimit)
        .listener(progress)
        .build();
  }

  @Bean
  @StepScope
  public JdbcCursorItemReader<StudentResult> resultReader(
      @Value("#{jobParameters['importId']}") String id) {
    return new JdbcCursorItemReaderBuilder<StudentResult>()
        .name("results")
        .dataSource(dataSource)
        .sql("select * from student_results where import_id=? order by student_id")
        .preparedStatementSetter(s -> s.setString(1, id))
        .rowMapper(new org.springframework.jdbc.core.BeanPropertyRowMapper<>(StudentResult.class))
        .build();
  }

  @Bean
  @StepScope
  public FlatFileItemWriter<StudentResult> resultWriter(ExportFiles files) throws Exception {
    return new FlatFileItemWriterBuilder<StudentResult>()
        .name("export")
        .resource(new FileSystemResource(files.path("student-results", "csv")))
        .headerCallback(
            w ->
                w.write(
                    "studentId,name,maths,physics,chemistry,totalMarks,percentage,grade,resultStatus"))
        .lineAggregator(Csv::result)
        .build();
  }

  @Bean
  public Step exportStudentResultsStep(
      JdbcCursorItemReader<StudentResult> resultReader,
      FlatFileItemWriter<StudentResult> resultWriter,
      RejectedExport rejects) {
    return new StepBuilder("exportStudentResultsStep", repository)
        .<StudentResult, StudentResult>chunk(chunkSize)
        .transactionManager(transactions)
        .reader(resultReader)
        .writer(resultWriter)
        .listener(rejects)
        .listener(progress)
        .build();
  }

  @Bean
  public Step generateSummaryStep(SummaryTask task) {
    return new StepBuilder("generateSummaryStep", repository)
        .tasklet(task, transactions)
        .listener(progress)
        .build();
  }

  @Bean
  public Job studentResultJob(
      Step processStudentResultsStep, Step exportStudentResultsStep, Step generateSummaryStep) {
    return new JobBuilder("studentResultJob", repository)
        .start(processStudentResultsStep)
        .next(exportStudentResultsStep)
        .next(generateSummaryStep)
        .listener(progress)
        .build();
  }
}
