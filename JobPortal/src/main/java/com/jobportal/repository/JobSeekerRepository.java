package com.jobportal.repository;

import com.jobportal.model.JobSeeker;
import java.util.List;

public interface JobSeekerRepository {

    JobSeeker create(JobSeeker jobSeeker);

    JobSeeker findById(int id);

    List<JobSeeker> findAll();

    JobSeeker update(JobSeeker jobSeeker);

    int softDelete(int id);
}
