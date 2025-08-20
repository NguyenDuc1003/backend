package com.example.backend.serviceimpl;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.backend.dto.JobDTO;
import com.example.backend.entity.Job;
import com.example.backend.entity.Project;
import com.example.backend.mapper.JobMapper;
import com.example.backend.repository.JobRepository;
import com.example.backend.repository.ProjectRepository;
import com.example.backend.service.JobService;
@Service
public class JobServiceImpl implements  JobService{

    @Autowired
    private JobRepository jobRepository;
    @Autowired
    private JobMapper jobMapper;
    @Autowired
    private ProjectRepository projectRepository;
    @Override
    public JobDTO createJob(JobDTO jobDTO) {
        if(jobRepository.existsByJobName(jobDTO.getJobName())) {
            throw new RuntimeException("Job already exists with name: " + jobDTO.getJobName());
        }
       
        Project project = projectRepository.findById(jobDTO.getProjectId())
                .orElseThrow(() -> new RuntimeException("Project not found with id: " + jobDTO.getProjectId()));
         Job job = jobMapper.toEntity(jobDTO);
         job.setProject(project);
         job.setCreatedDate(LocalDate.now());
         Job savedJob = jobRepository.save(job);
         return jobMapper.toDTO(savedJob);
        
    }

    @Override
    public JobDTO updateJob(Long jobId, JobDTO jobDTO) {
       Job extistJob = jobRepository.findById(jobId)
            .orElseThrow(() -> new RuntimeException("Job not found with id: " + jobId));

            jobMapper.updateEntityFromDTO(jobDTO , extistJob);
            Job updateJob= jobRepository.save(extistJob);
            return jobMapper.toDTO(updateJob);

    }

    @Override
    public void deleteJob(Long jobId) {
       if(!jobRepository.existsById(jobId)){
            throw new RuntimeException("Job not found with id: " + jobId);
        }
        jobRepository.deleteById(jobId);
    }

    @Override
    public JobDTO getJobById(Long jobId) {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found with id: " + jobId));
       return jobMapper.toDTO(job);
    }
    

    @Override
    public List<JobDTO> getAllJob() {
        List<Job>job = jobRepository.findAll();
        return jobMapper.toDTOList(job);
    }
    

}
