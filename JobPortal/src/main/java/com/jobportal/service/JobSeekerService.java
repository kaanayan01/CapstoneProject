package com.jobportal.service;

import com.jobportal.exception.BadRequestException;
import com.jobportal.model.JobSeeker;
import com.jobportal.model.User;
import com.jobportal.model.enums.UserType;
import com.jobportal.repository.JobSeekerRepository;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobSeekerService {

	private final JobSeekerRepository repository;
	
	@Autowired
	private UserService userService;

	public JobSeekerService(JobSeekerRepository repository) {
		this.repository = repository;
	}

	public JobSeeker create(JobSeeker jobSeeker) {
		User user = userService.findById(jobSeeker.getUserId());
		if(!UserType.JOB_SEEKER.equals(user.getUserType())) {
			throw new BadRequestException("Required role is missing");
		}
		return repository.create(jobSeeker);
	}

	public JobSeeker findById(int id) {
		return repository.findById(id);
	}

	public List<JobSeeker> findAll() {
		return repository.findAll();
	}

	public JobSeeker update(JobSeeker jobSeeker) {
		return repository.update(jobSeeker);
	}

	public int softDelete(int id) {
		return repository.softDelete(id);
	}
}
