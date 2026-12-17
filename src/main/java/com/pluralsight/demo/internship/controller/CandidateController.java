package com.pluralsight.demo.internship.controller;

import com.pluralsight.demo.internship.exception.DuplicateEmailException;
import com.pluralsight.demo.internship.model.Candidate;
import com.pluralsight.demo.internship.service.CandidateService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/candidates")
@CrossOrigin(origins = "*")
public class CandidateController {

    private final CandidateService candidateService;

    public CandidateController(CandidateService candidateService) {
        this.candidateService = candidateService;
        candidateService.candidateExists(1L);
    }

    @GetMapping
    public ResponseEntity<List<Candidate>> getAllCandidates() {
        Optional<List<Candidate>> candidates = Optional.ofNullable(candidateService.getAllCandidates());
        return candidates.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Candidate> getCandidateById(@PathVariable Long id) {
        Optional<Candidate> supplier = Optional.ofNullable(candidateService.getCandidateById(id));
        return supplier.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/search/company={company}")
    public ResponseEntity<List<Candidate>> searchByCompany(@PathVariable String company) {
        List<Candidate> results = candidateService.searchByCompany(company);
        return ResponseEntity.ok(results);
    }

    @PostMapping
    public ResponseEntity<Candidate> createCandidate(@RequestBody Candidate candidate) {
        ResponseEntity<Candidate> responseEntity;
        try {
            Candidate created = candidateService.createCandidate(candidate);
            responseEntity = ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (DuplicateEmailException e) {
            responseEntity = ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        return responseEntity;
    }

    @PutMapping("/{id}")
    public ResponseEntity<Candidate> updateCandidate(@PathVariable Long id, @RequestBody Candidate candidate) {
        if (!candidateService.candidateExists(id)) {
            return ResponseEntity.notFound().build();
        }
        Candidate updatedActor = candidateService.updateCandidate(id, candidate);
        return ResponseEntity.ok(updatedActor);}

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCandidate(@PathVariable Long id) {
        if (!candidateService.candidateExists(id)) {
            return ResponseEntity.notFound().build();
        }
        candidateService.deleteCandidate(id);
        return ResponseEntity.noContent().build();
    }

}