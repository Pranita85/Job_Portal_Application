//package com.luv2code.jobportal.repository;
//
//import org.springframework.data.jpa.repository.JpaRepository;
//
//import com.luv2code.jobportal.entity.RecruiterProfile;
//
//public interface RecruiterProfileRepository extends JpaRepository<RecruiterProfile, Integer>{
//
//}

package com.luv2code.jobportal.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.luv2code.jobportal.entity.RecruiterProfile;
import com.luv2code.jobportal.entity.Users;

@Repository
public interface RecruiterProfileRepository extends JpaRepository<RecruiterProfile, Long> {

    // Custom finder to get RecruiterProfile by Users object
    Optional<RecruiterProfile> findByUserId(Users user);
}
