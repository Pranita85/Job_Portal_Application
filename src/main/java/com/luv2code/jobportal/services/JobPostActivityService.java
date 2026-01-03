package com.luv2code.jobportal.services;

import com.luv2code.jobportal.entity.JobCompany;
import com.luv2code.jobportal.entity.JobLocation;
import com.luv2code.jobportal.entity.JobPostActivity;
import com.luv2code.jobportal.repository.JobPostActivityRepository;
import com.luv2code.jobportal.repository.entity.IRecruiterJobs;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
public class JobPostActivityService {

    private final JobPostActivityRepository jobPostActivityRepository;

    @Autowired
    public JobPostActivityService(JobPostActivityRepository jobPostActivityRepository) {
        this.jobPostActivityRepository = jobPostActivityRepository;
    }

    // ✅ Add new job
    public JobPostActivity addNew(JobPostActivity jobPostActivity) {
        return jobPostActivityRepository.save(jobPostActivity);
    }

    // ✅ Get all jobs (used in dashboards)
    public List<JobPostActivity> getAllJobs() {
        return jobPostActivityRepository.findAll();
    }

    // ✅ Get one job by ID — required for JobSeekerApplyService
    public JobPostActivity getOne(int id) {
        return jobPostActivityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found with id: " + id));
    }

    // ✅ Used in controller to view details safely (returns null if not found)
    public JobPostActivity getJobById(int id) {
        return jobPostActivityRepository.findById(id).orElse(null);
    }

    // ✅ For recruiter dashboard — builds DTO list
    public List<RecruiterJobsDto> getRecruiterJobs(int recruiterId) {
        List<IRecruiterJobs> recruiterJobsDtos = jobPostActivityRepository.getRecruiterJobs(recruiterId);
        List<RecruiterJobsDto> recruiterJobsDtoList = new ArrayList<>();

        for (IRecruiterJobs rec : recruiterJobsDtos) {
            JobLocation loc = new JobLocation(rec.getLocationId(), rec.getCity(), rec.getState(), rec.getCountry());
            JobCompany comp = new JobCompany(rec.getCompanyId(), rec.getName(), " ");
            recruiterJobsDtoList.add(new RecruiterJobsDto(
                    rec.getTotalCandidates(),
                    rec.getJob_post_id(),
                    rec.getJob_title(),
                    loc,
                    comp
            ));
        }

        return recruiterJobsDtoList;
    }

    // ✅ Simple list getter for convenience
    public List<JobPostActivity> getAll() {
        return jobPostActivityRepository.findAll();
    }

    // ✅ Job search (for filters on dashboard)
    public List<JobPostActivity> search(String job, String location, List<String> type, List<String> remote,
                                        LocalDate searchDate) {
        return Objects.isNull(searchDate)
                ? jobPostActivityRepository.searchWithoutDate(job, location, remote, type)
                : jobPostActivityRepository.search(job, location, remote, type, searchDate);
    }

    // ✅ Save job (for updates)
    public void saveJob(JobPostActivity jobPostActivity) {
        jobPostActivityRepository.save(jobPostActivity);
    }

    // ✅ Delete job
    public void deleteJob(int id) {
        jobPostActivityRepository.deleteById(id);
    }
}
