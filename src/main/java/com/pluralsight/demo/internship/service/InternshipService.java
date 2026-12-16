package com.pluralsight.demo.internship.service;

import com.pluralsight.demo.internship.model.Internship;
import com.pluralsight.demo.internship.repository.InternshipRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InternshipService {

    private final InternshipRepository internshipRepository;
    
    @Value("${internships.auto-publish}")
    private boolean autoPublish;

    public InternshipService(InternshipRepository internshipRepository) {
        this.internshipRepository = internshipRepository;
    }

    public List<Internship> getAllInternships() {
        return internshipRepository.findAll();
    }

    public ResponseEntity<Internship> getInternshipById(Long id) {
        Optional<Internship> internship = Optional.of(internshipRepository.getReferenceById(id));
        return internship.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    public Internship createInternship(Internship internship) {
        // Apply auto-publish config
        if (autoPublish) {
            internship.setPublished(true);
        }
        return internshipRepository.save(internship);
    }

    public Internship updateInternship(Long id, Internship updatedInternship) {
        Internship existing = getInternshipById(id).getBody();
        assert existing != null;
        existing.setTitle(updatedInternship.getTitle());
        existing.setCompany(updatedInternship.getCompany());
        existing.setDescription(updatedInternship.getDescription());
        existing.setLocation(updatedInternship.getLocation());
        existing.setPublished(updatedInternship.isPublished());
        return internshipRepository.save(existing);
    }

    public void deleteInternship(Long id) {
        internshipRepository.deleteById(id);
    }
}
