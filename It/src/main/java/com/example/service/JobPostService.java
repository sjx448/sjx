package com.example.service;

import com.example.model.JobPost;

import java.util.List;
import java.util.Optional;

public interface JobPostService {

    List<JobPost> getAllJobPosts();

    Optional<JobPost> getJobPostById(Long id);

    JobPost saveJobPost(JobPost jobPost);

    void deleteJobPost(Long id);

    List<JobPost> searchJobPosts(String companyName, String jobTitle);

    List<JobPost> findByCompanyName(String companyName);

    List<JobPost> findByJobTitle(String jobTitle);

    List<JobPost> findBySalary(String salary);
}