package com.luv2code.jobportal.services;

import com.luv2code.jobportal.entity.JobCompany;
import com.luv2code.jobportal.entity.JobLocation;

public class RecruiterJobsDto {

	private Long totalCandidates;
	private Integer jobPostId;
	private String jobTitle;
	private JobLocation jobLocation;
	private JobCompany jobCompany;
	
	public RecruiterJobsDto(Long totalCandidates, Integer jobPostId, String jobTitle, JobLocation jobLocation,
			JobCompany jobCompany) {
		super();
		this.totalCandidates = totalCandidates;
		this.jobPostId = jobPostId;
		this.jobTitle = jobTitle;
		this.jobLocation = jobLocation;
		this.jobCompany = jobCompany;
	}

	public Long getTotalCandidates() {
		return totalCandidates;
	}

	public void setTotalCandidates(Long totalCandidates) {
		this.totalCandidates = totalCandidates;
	}

	public Integer getJobPostId() {
		return jobPostId;
	}

	public void setJobPostId(Integer jobPostId) {
		this.jobPostId = jobPostId;
	}

	public String getJobTitle() {
		return jobTitle;
	}

	public void setJobTitle(String jobTitle) {
		this.jobTitle = jobTitle;
	}

	public JobLocation getJobLocation() {
		return jobLocation;
	}

	public void setJobLocation(JobLocation jobLocation) {
		this.jobLocation = jobLocation;
	}

	public JobCompany getJobCompany() {
		return jobCompany;
	}

	public void setJobCompany(JobCompany jobCompany) {
		this.jobCompany = jobCompany;
	}
	
	public String getCity() {
	    return jobLocation != null ? jobLocation.getCity() : "";
	}

	public String getState() {
	    return jobLocation != null ? jobLocation.getState() : "";
	}

	public String getName() {
	    return jobCompany != null ? jobCompany.getName() : "";
	}

	
}
