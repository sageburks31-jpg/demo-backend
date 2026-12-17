package com.pluralsight.demo.internship.repository;

import com.pluralsight.demo.internship.model.Internship;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public interface InternshipRepository extends JpaRepository<Internship, Long> {
    boolean existsByTitleAndCompany(String title, String company);
    // No custom queries yet
    List<Internship> findByCompanyContainingIgnoreCaseAndPublishedTrue(String company);

}
