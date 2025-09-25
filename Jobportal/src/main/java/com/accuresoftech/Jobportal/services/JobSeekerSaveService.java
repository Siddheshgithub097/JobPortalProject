package com.accuresoftech.Jobportal.services;


import org.springframework.stereotype.Service;

import com.accuresoftech.Jobportal.entity.JobPostActivity;
import com.accuresoftech.Jobportal.entity.JobSeekerProfile;
import com.accuresoftech.Jobportal.entity.JobSeekerSave;
import com.accuresoftech.Jobportal.repository.JobSeekerSaveRepository;

import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class JobSeekerSaveService {

    private final JobSeekerSaveRepository jobSeekerSaveRepository;

    public JobSeekerSaveService(JobSeekerSaveRepository jobSeekerSaveRepository) {
        this.jobSeekerSaveRepository = jobSeekerSaveRepository;
    }

//    public List<JobSeekerSave> getCandidatesJob(JobSeekerProfile userAccountId) {
//        return jobSeekerSaveRepository.findByUserId(userAccountId);
//    }

    public List<JobSeekerSave> getJobCandidates(JobPostActivity job) {
        return jobSeekerSaveRepository.findByJob(job);
    }

    @Transactional
    public JobSeekerSave addNew(JobSeekerSave jobSeekerSave) {
        Optional<JobSeekerSave> existing = jobSeekerSaveRepository
            .findByUserIdAndJob(jobSeekerSave.getUserId(), jobSeekerSave.getJob());

        if (existing.isPresent()) {
            // Already saved, just return existing
            return existing.get();
        }

        return jobSeekerSaveRepository.save(jobSeekerSave);
    }

    public List<JobSeekerSave> getCandidatesJob(JobSeekerProfile profile) {
        return jobSeekerSaveRepository.findByUserId(profile);
    }
}
