package com.researchconnect.controller;

import com.researchconnect.model.CollaborationRequest;
import com.researchconnect.model.ResearchProject;
import com.researchconnect.model.Researcher;
import com.researchconnect.repository.ProjectRepository;
import com.researchconnect.repository.RequestRepository;
import com.researchconnect.repository.ResearcherRepository;
import com.researchconnect.service.RecommendationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ResearchController {

    @Autowired private ResearcherRepository researcherRepo;
    @Autowired private ProjectRepository projectRepo;
    @Autowired private RequestRepository requestRepo;
    @Autowired private RecommendationService recommendationService;

    // --- AUTHENTICATION ---
    @PostMapping("/auth/register")
    public ResponseEntity<?> register(@RequestBody Researcher researcher) {
        if (researcherRepo.findByEmail(researcher.getEmail()).isPresent()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", "Email already registered!"));
        }
        Researcher saved = researcherRepo.save(researcher);
        saved.setPassword(null);
        return ResponseEntity.ok(saved);
    }

    @PostMapping("/auth/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> creds) {
        String email = creds.get("email");
        String password = creds.get("password");

        Optional<Researcher> opt = researcherRepo.findByEmail(email);
        if (opt.isPresent() && opt.get().getPassword().equals(password)) {
            Researcher user = opt.get();
            user.setPassword(null);
            return ResponseEntity.ok(user);
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(Map.of("error", "Invalid email or password"));
    }

    // --- RESEARCHERS & PROFILE ---
    @PutMapping("/researchers/{id}")
    public ResponseEntity<?> updateProfile(@PathVariable Long id, @RequestBody Researcher updated) {
        return researcherRepo.findById(id).map(existing -> {
            existing.setName(updated.getName());
            existing.setInstitution(updated.getInstitution());
            existing.setRoleTitle(updated.getRoleTitle());
            existing.setBio(updated.getBio());
            existing.setSkills(updated.getSkills());
            existing.setResearchInterests(updated.getResearchInterests());
            Researcher saved = researcherRepo.save(existing);
            saved.setPassword(null);
            return ResponseEntity.ok(saved);
        }).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/researchers/{id}/recommendations")
    public List<Map<String, Object>> getRecommendations(@PathVariable Long id) {
        return recommendationService.getRecommendations(id);
    }

    // --- PROJECTS ---
    @GetMapping("/projects")
    public List<ResearchProject> getAllProjects() {
        return projectRepo.findAll();
    }

    @PostMapping("/projects")
    public ResearchProject createProject(@RequestBody ResearchProject project) {
        project.setStatus("OPEN");
        return projectRepo.save(project);
    }

    // --- COLLABORATION REQUESTS ---
    @GetMapping("/requests/user/{userId}")
    public List<CollaborationRequest> getUserRequests(@PathVariable Long userId) {
        return requestRepo.findByReceiverIdOrSenderId(userId, userId);
    }

    @PostMapping("/requests")
    public CollaborationRequest sendRequest(@RequestBody CollaborationRequest req) {
        req.setStatus("PENDING");
        return requestRepo.save(req);
    }

    @PutMapping("/requests/{id}/status")
    public ResponseEntity<?> updateRequestStatus(@PathVariable Long id, @RequestBody Map<String, String> body) {
        return requestRepo.findById(id).map(req -> {
            req.setStatus(body.get("status"));
            return ResponseEntity.ok(requestRepo.save(req));
        }).orElse(ResponseEntity.notFound().build());
    }
}
