package com.example.controller;

import com.example.model.JobPost;
import com.example.service.JobPostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/jobs")
public class JobPostController {

    private final JobPostService jobPostService;

    @Autowired
    public JobPostController(JobPostService jobPostService) {
        this.jobPostService = jobPostService;
    }

    // 显示所有岗位列表
    @GetMapping
    public String getAllJobs(@RequestParam(required = false) String companyName, 
                           @RequestParam(required = false) String jobTitle,
                           Model model) {
        List<JobPost> jobPosts;
        if (companyName != null || jobTitle != null) {
            jobPosts = jobPostService.searchJobPosts(companyName, jobTitle);
        } else {
            jobPosts = jobPostService.getAllJobPosts();
        }
        model.addAttribute("jobPosts", jobPosts);
        model.addAttribute("studentName", "申佳欣");
        model.addAttribute("studentId", "20234001");
        return "job-list";
    }

    // 显示添加岗位的表单
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("jobPost", new JobPost());
        model.addAttribute("studentName", "申佳欣");
        model.addAttribute("studentId", "20234001");
        return "job-form";
    }

    // 保存新岗位
    @PostMapping("/add")
    public String addJobPost(@ModelAttribute JobPost jobPost) {
        jobPostService.saveJobPost(jobPost);
        return "redirect:/jobs";
    }

    // 显示编辑岗位的表单
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        JobPost jobPost = jobPostService.getJobPostById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid job ID: " + id));
        model.addAttribute("jobPost", jobPost);
        model.addAttribute("studentName", "申佳欣");
        model.addAttribute("studentId", "20234001");
        return "job-form";
    }

    // 更新岗位信息
    @PostMapping("/update/{id}")
    public String updateJobPost(@PathVariable Long id, @ModelAttribute JobPost jobPost) {
        jobPost.setId(id); // 确保ID正确设置
        jobPostService.saveJobPost(jobPost);
        return "redirect:/jobs";
    }

    // 删除岗位
    @GetMapping("/delete/{id}")
    public String deleteJobPost(@PathVariable Long id) {
        jobPostService.deleteJobPost(id);
        return "redirect:/jobs";
    }
}