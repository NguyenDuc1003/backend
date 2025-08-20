package com.example.backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.backend.dto.JobDTO;
import com.example.backend.service.JobService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    @Autowired
    private JobService jobService;


    @PostMapping
    public ResponseEntity<JobDTO>createJob(@RequestBody JobDTO jobDTO){
        JobDTO createJob = jobService.createJob(jobDTO);
        return ResponseEntity.ok(createJob);
    }

    @PutMapping("/{jobId}")
    public ResponseEntity<JobDTO>updateJob(@PathVariable Long jobId, @RequestBody JobDTO jobDTO){
        JobDTO updateJob = jobService.updateJob(jobId,jobDTO);
        return ResponseEntity.ok(updateJob);
    }

    @DeleteMapping("/{jobId}")
    public ResponseEntity<Void>deleteJob(@PathVariable Long jobId){
        jobService.deleteJob(jobId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{jobId}")
    public ResponseEntity<JobDTO>getJobById(@PathVariable Long jobId){
        JobDTO getJobById = jobService.getJobById(jobId);
        return ResponseEntity.ok(getJobById);
    }
    
    @GetMapping
    public ResponseEntity<List<JobDTO>>getAllJob(){
        List<JobDTO> allJob = jobService.getAllJob();
        return ResponseEntity.ok(allJob);
    }
}
