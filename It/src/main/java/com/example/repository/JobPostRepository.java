package com.example.repository;

import com.example.model.JobPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobPostRepository extends JpaRepository<JobPost, Long> {

    // 根据企业名称查询岗位
    List<JobPost> findByCompanyNameContaining(String companyName);

    // 根据岗位名称查询岗位
    List<JobPost> findByJobTitleContaining(String jobTitle);

    // 根据薪资范围查询岗位
    List<JobPost> findBySalaryContaining(String salary);

    // 根据企业名称和岗位名称联合查询
    List<JobPost> findByCompanyNameContainingAndJobTitleContaining(String companyName, String jobTitle);
}