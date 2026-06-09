package com.example.filter_and_countitems.listener;

import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobExecutionListener;
import org.springframework.batch.core.StepExecution;
import org.springframework.stereotype.Component;

@Component
public class JobCompletionListener implements JobExecutionListener {
    @Override
    public void beforeJob(JobExecution jobExecution){
        System.out.println("Job Started");
    }
    @Override
    public void afterJob(JobExecution jobExecution){
        for(StepExecution stepExecution :
        jobExecution.getStepExecutions()){
            System.out.println("Items Read :"
            +stepExecution.getReadCount());
            System.out.println("Items Written : "
            +stepExecution.getWriteCount());
        }
        System.out.println("Job Finished");
    }
}
