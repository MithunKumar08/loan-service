package com.mithun.eureka.loan.config;

import com.mithun.eureka.loan.entity.PersonalEntity;
import com.mithun.eureka.loan.repo.SpringBatchRepo;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.data.RepositoryItemWriter;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.LineMapper;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.batch.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.batch.item.file.mapping.DefaultLineMapper;
import org.springframework.batch.item.file.transform.DelimitedLineTokenizer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
public class SpringBatchConfig {

    @Autowired
    SpringBatchRepo springBatchRepo;

    @Bean
    public FlatFileItemReader<PersonalEntity> reader(){
        return new FlatFileItemReaderBuilder<PersonalEntity>()
                .name("personItemReader")
                .resource(new ClassPathResource("people1-1000.csv"))
                .linesToSkip(1)
                .lineMapper(lineMapper())
                .targetType(PersonalEntity.class)
                .build();

    }

    @Bean
    public LineMapper<PersonalEntity> lineMapper(){
        DefaultLineMapper<PersonalEntity> lineMapper = new DefaultLineMapper<>();

        DelimitedLineTokenizer lineTokenizer = new DelimitedLineTokenizer();
        lineTokenizer.setDelimiter("\t");
        lineTokenizer.setStrict(false);
        lineTokenizer.setNames("id", "userId", "firstName", "lastName", "gender", "email", "phone", "dateOfBirth", "jobTitle");

        BeanWrapperFieldSetMapper<PersonalEntity> fieldSetMapper = new BeanWrapperFieldSetMapper<>();
        fieldSetMapper.setTargetType(PersonalEntity.class);

        lineMapper.setLineTokenizer(lineTokenizer);
        lineMapper.setFieldSetMapper(fieldSetMapper);

        return lineMapper;
    }

    @Bean
    SpringBatchPerson processor() {
        return new SpringBatchPerson();
    }

    @Bean
    RepositoryItemWriter<PersonalEntity> writer() {
        RepositoryItemWriter<PersonalEntity> writer = new RepositoryItemWriter<>();
        writer.setRepository(springBatchRepo);
        writer.setMethodName("save");
        return writer;
    }


    @Bean
    public Job job(JobRepository jobRepository, Step step){
        return new JobBuilder("importedData",jobRepository)
                .start(step)
                .build();
    }

    @Bean
    public Step step(JobRepository jobRepository, PlatformTransactionManager transactionManager){
        return new StepBuilder("csv-importData",jobRepository)
                .<PersonalEntity,PersonalEntity> chunk(10,transactionManager)
                .reader(reader())
                .processor(processor())
                .writer(writer())
                .build();
    }
}
