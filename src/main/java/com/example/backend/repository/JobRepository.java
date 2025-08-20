package com.example.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.backend.entity.Job;

public interface JobRepository extends JpaRepository<Job , Long>{

   void deleteByJobId(Long jobId);

    boolean existsById(Long jobId); // Kiểm tra job theo jobId
    boolean existsByJobName(String jobName);
}
