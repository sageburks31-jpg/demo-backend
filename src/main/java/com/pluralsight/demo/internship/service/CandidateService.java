package com.pluralsight.demo.internship.service;

import com.pluralsight.demo.internship.exception.DuplicateEmailException;
import com.pluralsight.demo.internship.model.Candidate;
import com.pluralsight.demo.internship.repository.CandidateRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class CandidateService {

    private final CandidateRepository candidateRepository;

    public CandidateService(CandidateRepository candidateRepository) {
        this.candidateRepository = candidateRepository;
    }

    public List<Candidate> getAllCandidates() {
        return candidateRepository.findAll();
    }

    public Candidate getCandidateById(Long id) {
        return candidateRepository.findById(id).orElseThrow(() -> new RuntimeException("Candidate not found with id: " + id));
    }

    public List<Candidate> searchByCompany(String company) {
        return candidateRepository.findByNameContainingIgnoreCase(company);
    }

    public Candidate createCandidate(Candidate candidate) {
        if (candidateRepository.existsByNameAndFieldOfStudy(candidate.getName(), candidate.getFieldOfStudy())) {
            throw new DuplicateEmailException(candidate.getName(), candidate.getFieldOfStudy());
        }
        return candidateRepository.save(candidate);
    }
    public Candidate updateCandidate(Long id, Candidate updatedCandidate) {
        Candidate existing = getCandidateById(id);
        existing.setEmail(updatedCandidate.getEmail());
        existing.setFieldOfStudy(updatedCandidate.getFieldOfStudy());
        existing.setName(updatedCandidate.getName());
        return candidateRepository.save(existing);
    }

    public void deleteCandidate(Long id) {
        candidateRepository.deleteById(id);
    }

    public boolean candidateExists(Long id) {
        return candidateRepository.existsById(id);
    }

}