package com.example.filter_and_countitems.config;

import com.example.filter_and_countitems.listener.JobCompletionListener;
import com.example.filter_and_countitems.processor.OddNumberProcessor;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.FlatFileItemWriter;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.FileSystemResource;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
public class batchConfig {

    @Bean
    public FlatFileItemReader<Integer> reader(){
        return new FlatFileItemReaderBuilder<Integer>()
                .name("numberReader")
                .resource(new ClassPathResource("numbers.txt"))
                .lineMapper(
                        (line, lineNumber) -> Integer.parseInt(line)
                )
                .build();
    }
    @Bean
    public FlatFileItemWriter<Integer> writer(){
        FlatFileItemWriter<Integer> writer=
                new FlatFileItemWriter<>();
        writer.setName("numberWriter");
        writer.setResource(new FileSystemResource("output.txt"));
        writer.setLineAggregator(item -> item.toString());
        return writer;
    }
    @Bean
    public Step step1(JobRepository jobRepository,
                      PlatformTransactionManager txManager,
                      ItemReader<Integer> reader,
                      ItemWriter<Integer> writer,
                      OddNumberProcessor processor){
        return new StepBuilder(
                "step1",jobRepository)
                .<Integer,Integer>chunk(3,txManager)
                .reader(reader)
                .processor(processor)
                .writer(writer)
                .build();

    }
    @Bean
    public Job oddNumberJob(JobRepository jobRepository,
                            Step step1,
                            JobCompletionListener listener){
        return new JobBuilder(
                "oddNumberJob",
                jobRepository)
                .listener(listener)
                .start(step1)
                .build();
    }
}
