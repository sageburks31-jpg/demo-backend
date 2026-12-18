package com.pluralsight.demo.internship.controller;

import com.pluralsight.demo.internship.exception.DuplicateEmailException;
import com.pluralsight.demo.internship.model.Internship;
import com.pluralsight.demo.internship.service.InternshipService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/internships")
@CrossOrigin(origins = "*") // Allow frontend to connect
public class InternshipController {

    private final InternshipService internshipService;

    public InternshipController(InternshipService internshipService) {
        this.internshipService = internshipService;
        internshipService.internshipExists(1L);
    }

    @GetMapping
    public ResponseEntity<List<Internship>> getAllCandidates() {
        Optional<List<Internship>> candidates = Optional.ofNullable(internshipService.getAllInternships());
        return candidates.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Internship> getInternshipById(@PathVariable Long id) {
        ResponseEntity<Internship> responseEntity;
        try {
            Internship internship = internshipService.getInternshipById(id);
            responseEntity = ResponseEntity.status(HttpStatus.CREATED).body(internship);
        } catch (DuplicateEmailException e) {
            responseEntity = ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        return responseEntity;
    }

    @GetMapping("/search/company={company}")
    public ResponseEntity<List<Internship>> searchByCompany(@RequestParam String company) {
        List<Internship> results = internshipService.searchByCompany(company);
        return ResponseEntity.ok(results);
    }

    @PostMapping
    public ResponseEntity<Internship> createInternship(@RequestBody Internship internship) {
        ResponseEntity<Internship> responseEntity;
        try {
            Internship created = internshipService.createInternship(internship);
            responseEntity = ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (DuplicateEmailException e) {
            responseEntity = ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        return responseEntity;
    }

    @PutMapping("/{id}")
    public ResponseEntity<Internship> updateInternship(@PathVariable Long id, @RequestBody Internship internship) {
        if (!internshipService.internshipExists(id)) {
            return ResponseEntity.notFound().build();
        }
        Internship updated = internshipService.updateInternship(id, internship);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInternship(@PathVariable Long id) {
        if (!internshipService.internshipExists(id)) {
            return ResponseEntity.notFound().build();
        }
        internshipService.deleteInternship(id);
        return ResponseEntity.noContent().build();
    }
}