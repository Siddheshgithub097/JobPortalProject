package com.accuresoftech.Jobportal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.accuresoftech.Jobportal.entity.JobPostActivity;
import com.accuresoftech.Jobportal.entity.JobSeekerProfile;
import com.accuresoftech.Jobportal.entity.JobSeekerSave;

import java.util.List;
import java.util.Optional;
@Repository
public interface JobSeekerSaveRepository extends JpaRepository<JobSeekerSave, Integer> {

    List<JobSeekerSave> findByUserId(JobSeekerProfile userAccountId);

    List<JobSeekerSave> findByJob(JobPostActivity job);

    Optional<JobSeekerSave> findByUserIdAndJob(JobSeekerProfile userId, JobPostActivity job); // new add 
}