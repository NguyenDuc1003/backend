package com.example.backend.service;

import java.util.List;

import com.example.backend.dto.JobDTO;

public interface JobService {
    JobDTO createJob (JobDTO jobDTO);
    JobDTO updateJob (Long jobId, JobDTO jobDTO);
    void deleteJob(Long jobId);
    JobDTO getJobById(Long jobId);
    List<JobDTO>getAllJob();
}
