package com.springboot.firstjobapp.job;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
//@RequestMapping("/jobs") at the class level the request maping used to reduce the boilerplate code(repetative code) the /jobs will be added to every mapping.
public class JobController {

    private JobService jobService;


    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    //@GetMapping("/jobs")
    @RequestMapping(value = "/jobs", method = RequestMethod.GET)
    //use of request maping at the method level
    public ResponseEntity<List<Job>> findAll(){

        return ResponseEntity.ok(jobService.findAll());
    }

    @PostMapping("/jobs")
    public ResponseEntity<String> createJob(@RequestBody Job job){

        jobService.createJob(job);

        return new ResponseEntity<>("Job Craeted successfully", HttpStatus.CREATED);
    }
    @GetMapping("/jobs/{id}")
    public ResponseEntity<Job> getJobById(@PathVariable Long id){

        Job job = jobService.getJobById(id);

        if(job != null){
            return new ResponseEntity<>(job, HttpStatus.OK);
        }

        else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/jobs/{id}")
    public ResponseEntity<String> deleteById(@PathVariable Long id){
        if(jobService.deleteById(id)){
            return ResponseEntity.ok("Job Deleted successfully");
        }
        else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/jobs/{id}")
    public  ResponseEntity<String> updatedById(@RequestBody Job updatedJob, @PathVariable Long id){

        boolean updated = jobService.updateById(updatedJob, id);

        if(updated){
            return ResponseEntity.ok("Job Updated successfully");
        }
        else{
            return new ResponseEntity<>("Job not found", HttpStatus.NOT_FOUND);
        }
    }

}
