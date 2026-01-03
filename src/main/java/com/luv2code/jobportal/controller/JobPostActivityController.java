package com.luv2code.jobportal.controller;

import com.luv2code.jobportal.entity.JobPostActivity;
import com.luv2code.jobportal.entity.JobSeekerApply;
import com.luv2code.jobportal.services.JobPostActivityService;
import com.luv2code.jobportal.services.JobSeekerApplyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class JobPostActivityController {

    @Autowired
    private JobPostActivityService jobPostActivityService;

    @Autowired
    private JobSeekerApplyService jobSeekerApplyService;

    // ✅ Load Job Details Page
    @GetMapping("/job-details/{id}")
    public String showJobDetails(@PathVariable("id") int id, Model model) {
        JobPostActivity jobDetails = jobPostActivityService.getJobById(id);

        if (jobDetails == null) {
            return "redirect:/dashboard";
        }

        model.addAttribute("jobDetails", jobDetails);
        model.addAttribute("applyJob", new JobSeekerApply());

        // Optional flags (future features)
        model.addAttribute("alreadyApplied", false);
        model.addAttribute("alreadySaved", false);

        return "job-details";
    }

    // ✅ Apply Button Handler
    @PostMapping("/job-details/apply/{id}")
    public String applyForJob(@PathVariable("id") int id) {
        jobSeekerApplyService.applyForJob(id);
        return "redirect:/job-details/" + id;
    }

    // ✅ Save Job Button Handler (using same apply method temporarily)
    @PostMapping("/job-details/save/{id}")
    public String saveJob(@PathVariable("id") int id) {
        try {
            jobSeekerApplyService.applyForJob(id);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/job-details/" + id;
    }

    // ✅ Optional: quick apply for testing
    @GetMapping("/apply-job-direct/{id}")
    public String applyJobDirect(@PathVariable("id") int id) {
        jobSeekerApplyService.applyForJob(id);
        return "redirect:/dashboard";
    }
}
