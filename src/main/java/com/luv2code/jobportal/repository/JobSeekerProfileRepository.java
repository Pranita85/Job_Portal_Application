//package com.luv2code.jobportal.repository;
//
//import org.springframework.data.jpa.repository.JpaRepository;
//
//import com.luv2code.jobportal.entity.JobSeekerProfile;
//
//public interface JobSeekerProfileRepository extends JpaRepository<JobSeekerProfile, Integer>{
//
//}

package com.luv2code.jobportal.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.luv2code.jobportal.entity.JobSeekerProfile;
import com.luv2code.jobportal.entity.Users;

@Repository
public interface JobSeekerProfileRepository extends JpaRepository<JobSeekerProfile, Long> {
    
    // Custom finder to get JobSeekerProfile by Users object
    Optional<JobSeekerProfile> findByUserId(Users user);
}
