package com.springboot.firstjobapp.job.impl;

import com.springboot.firstjobapp.job.Job;
import com.springboot.firstjobapp.job.JobRepository;
import com.springboot.firstjobapp.job.JobService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class JobServiceImpl implements JobService {

    //private List<Job> jobs = new ArrayList<>();
    JobRepository jobRepository;

    public JobServiceImpl(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    //private Long nextId = 1L;

    @Override
    public List<Job> findAll() {
        //return jobs;
        return jobRepository.findAll();
    }

    @Override
    public void createJob(Job job) {
        //job.setId(nextId++);
        //jobs.add(job);
        jobRepository.save(job);

        }

    @Override
    public Job getJobById(Long id) {

        return jobRepository.findById(id).orElse(null);


//        for(Job job : jobs){
//            if(job.getId().equals(id)){
//                return job;
//            }
//        }
//        return null;

    }

    @Override
    public boolean deleteById(Long id) {

        if(jobRepository.findById(id).isPresent()) {
            jobRepository.deleteById(id);
            return true;
        }else {
            return false;
        }



//        for(Job job : jobs){
//            if(job.getId().equals(id)){
//                jobs.remove(job);
//                return true;
//            }
//        }
//
   //     return false;
    }

    @Override
    public boolean updateById(Job updatedJob, Long id) {

        Optional<Job> jobOptional = jobRepository.findById(id);

                if(jobOptional.isPresent()){
                    Job job = jobOptional.get();
                    job.setTitle(updatedJob.getTitle());
                    job.setDescription(updatedJob.getDescription());
                    job.setLocation(updatedJob.getLocation());
                    job.setMinSalary(updatedJob.getMinSalary());
                    job.setMaxSalary(updatedJob.getMaxSalary());
                    job.setCompany(updatedJob.getCompany());
                    jobRepository.save(job);
                return true;
                }
                return false;
    }


}
