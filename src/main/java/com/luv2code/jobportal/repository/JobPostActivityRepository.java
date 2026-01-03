package com.luv2code.jobportal.repository;

import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.luv2code.jobportal.entity.JobPostActivity;
import com.luv2code.jobportal.repository.entity.IRecruiterJobs;

public interface JobPostActivityRepository extends JpaRepository<JobPostActivity, Integer> {

    @Query(value = "SELECT COUNT(s.user_id) AS totalCandidates," +
            " j.job_post_id," +
            " j.job_title," +
            " l.id AS locationId," +
            " l.city," +
            " l.state," +
            " l.country," +
            " c.id AS companyId," +
            " c.name" +
            " FROM job_post_activity j" +
            " INNER JOIN job_location l ON j.job_location_id = l.id" +
            " INNER JOIN job_company c ON j.job_company_id = c.id" +
            " LEFT JOIN job_seeker_apply s ON s.job = j.job_post_id" +
            " WHERE j.posted_by_id = :recruiter" +
            " GROUP BY j.job_post_id", nativeQuery = true)
    List<IRecruiterJobs> getRecruiterJobs(@Param("recruiter") int recruiter);

    // ✅ Corrected quotes for LIKE placeholders
    @Query(value = "SELECT * FROM job_post_activity j INNER JOIN job_location l ON j.job_location_id = l.id " +
            "WHERE j.job_title LIKE CONCAT('%', :job, '%') " +
            "AND (l.city LIKE CONCAT('%', :location, '%') " +
            "OR l.country LIKE CONCAT('%', :location, '%') " +
            "OR l.state LIKE CONCAT('%', :location, '%')) " +
            "AND (j.job_type IN(:type)) " +
            "AND (j.remote IN(:remote))",
            nativeQuery = true)
    
    List<JobPostActivity> searchWithoutDate(@Param("job") String job,
                                            @Param("location") String location,
                                            @Param("remote") List<String> remote,
                                            @Param("type") List<String> type);

    // ✅ Same fix for this one
    @Query(value = "SELECT * FROM job_post_activity j INNER JOIN job_location l ON j.job_location_id = l.id " +
            "WHERE j.job_title LIKE CONCAT('%', :job, '%') " +
            "AND (l.city LIKE CONCAT('%', :location, '%') " +
            "OR l.country LIKE CONCAT('%', :location, '%') " +
            "OR l.state LIKE CONCAT('%', :location, '%')) " +
            "AND (j.job_type IN(:type)) " +
            "AND (j.remote IN(:remote)) " +
            "AND (posted_date >= :date)",
            nativeQuery = true)
    
    List<JobPostActivity> search(@Param("job") String job,
                                 @Param("location") String location,
                                 @Param("remote") List<String> remote,
                                 @Param("type") List<String> type,
                                 @Param("date") LocalDate date);
}
