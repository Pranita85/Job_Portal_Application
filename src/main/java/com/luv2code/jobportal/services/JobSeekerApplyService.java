package com.luv2code.jobportal.services;

import com.luv2code.jobportal.entity.JobPostActivity;
import com.luv2code.jobportal.entity.JobSeekerApply;
import com.luv2code.jobportal.entity.JobSeekerProfile;
import com.luv2code.jobportal.entity.Users;
import com.luv2code.jobportal.repository.JobSeekerApplyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class JobSeekerApplyService {

    private final JobSeekerApplyRepository jobSeekerApplyRepository;
    private final UsersService usersService;
    private final JobPostActivityService jobPostActivityService;

    @Autowired
    public JobSeekerApplyService(JobSeekerApplyRepository jobSeekerApplyRepository,
                                 UsersService usersService,
                                 JobPostActivityService jobPostActivityService) {
        this.jobSeekerApplyRepository = jobSeekerApplyRepository;
        this.usersService = usersService;
        this.jobPostActivityService = jobPostActivityService;
    }

    public List<JobSeekerApply> getCandidatesJobs(JobSeekerProfile userAccountId) {
        return jobSeekerApplyRepository.findByUserId(userAccountId);
    }

    public List<JobSeekerApply> getJobCandidates(JobPostActivity job) {
        return jobSeekerApplyRepository.findByJob(job);
    }

    public void addNew(JobSeekerApply jobSeekerApply) {
        jobSeekerApplyRepository.save(jobSeekerApply);
    }

    // ✅ Apply for a Job
    public void applyForJob(int jobId) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || auth instanceof AnonymousAuthenticationToken) return;

        Users currentUser = usersService.getCurrentUser();
        if (currentUser == null) return;

        JobSeekerProfile seekerProfile = (JobSeekerProfile) usersService.getCurrentUserProfile();
        JobPostActivity job = jobPostActivityService.getOne(jobId);

        boolean alreadyApplied = jobSeekerApplyRepository.existsByJobIdAndUserId(
                job.getJobPostId(),
                seekerProfile.getUserAccountId()
        );

        if (alreadyApplied) return;

        JobSeekerApply apply = new JobSeekerApply();
        apply.setJob(job);
        apply.setUserId(seekerProfile);
        apply.setApplyDate(new Date());

        jobSeekerApplyRepository.save(apply);
    }

    // ✅ Optional: Save Job (bookmark)
    public void saveJob(int jobId) {
        applyForJob(jobId); // placeholder - implement saving logic later
    }
}
