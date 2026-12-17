package com.pluralsight.demo.internship.repository;

import com.pluralsight.demo.internship.model.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public interface CandidateRepository extends JpaRepository<Candidate, Long> {
    boolean existsByNameAndFieldOfStudy(String Name, String FieldOfStudy);
    List<Candidate> findByCompanyContainingIgnoreCaseAndPublishedTrue(String company);

    // No custom queries yet
}
