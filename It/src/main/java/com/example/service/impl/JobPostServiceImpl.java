package com.example.service.impl;

import com.example.model.JobPost;
import com.example.repository.JobPostRepository;
import com.example.service.JobPostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JobPostServiceImpl implements JobPostService {

    private final JobPostRepository jobPostRepository;

    @Autowired
    public JobPostServiceImpl(JobPostRepository jobPostRepository) {
        this.jobPostRepository = jobPostRepository;
    }

    @Override
    public List<JobPost> getAllJobPosts() {
        return jobPostRepository.findAll();
    }

    @Override
    public Optional<JobPost> getJobPostById(Long id) {
        return jobPostRepository.findById(id);
    }

    @Override
    public JobPost saveJobPost(JobPost jobPost) {
        return jobPostRepository.save(jobPost);
    }

    @Override
    public void deleteJobPost(Long id) {
        jobPostRepository.deleteById(id);
    }

    @Override
    public List<JobPost> searchJobPosts(String companyName, String jobTitle) {
        if (companyName != null && !companyName.isEmpty() && jobTitle != null && !jobTitle.isEmpty()) {
            return jobPostRepository.findByCompanyNameContainingAndJobTitleContaining(companyName, jobTitle);
        } else if (companyName != null && !companyName.isEmpty()) {
            return jobPostRepository.findByCompanyNameContaining(companyName);
        } else if (jobTitle != null && !jobTitle.isEmpty()) {
            return jobPostRepository.findByJobTitleContaining(jobTitle);
        } else {
            return jobPostRepository.findAll();
        }
    }

    @Override
    public List<JobPost> findByCompanyName(String companyName) {
        return jobPostRepository.findByCompanyNameContaining(companyName);
    }

    @Override
    public List<JobPost> findByJobTitle(String jobTitle) {
        return jobPostRepository.findByJobTitleContaining(jobTitle);
    }

    @Override
    public List<JobPost> findBySalary(String salary) {
        return jobPostRepository.findBySalaryContaining(salary);
    }
}