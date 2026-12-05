package com.researchconnect.service;

import com.researchconnect.model.Researcher;
import com.researchconnect.repository.ResearcherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class RecommendationService {

    @Autowired
    private ResearcherRepository researcherRepository;

    public List<Map<String, Object>> getRecommendations(Long targetId) {
        Researcher target = researcherRepository.findById(targetId)
                .orElseThrow(() -> new RuntimeException("Researcher not found"));

        Set<String> targetSet = tokenize(target);
        List<Researcher> all = researcherRepository.findAll();
        List<Map<String, Object>> results = new ArrayList<>();

        for (Researcher candidate : all) {
            if (candidate.getId().equals(targetId)) continue;

            Set<String> candSet = tokenize(candidate);
            double score = jaccard(targetSet, candSet);

            Set<String> shared = new HashSet<>(targetSet);
            shared.retainAll(candSet);

            Map<String, Object> item = new HashMap<>();
            candidate.setPassword(null);
            item.put("researcher", candidate);
            item.put("matchScore", Math.round(score * 100.0));
            item.put("sharedKeywords", shared);
            results.add(item);
        }

        results.sort((a, b) -> Long.compare((Long) b.get("matchScore"), (Long) a.get("matchScore")));
        return results;
    }

    private Set<String> tokenize(Researcher r) {
        String raw = (r.getSkills() != null ? r.getSkills() : "") + "," +
                     (r.getResearchInterests() != null ? r.getResearchInterests() : "");
        return Arrays.stream(raw.split(","))
                .map(String::trim)
                .map(String::toLowerCase)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toSet());
    }

    private double jaccard(Set<String> s1, Set<String> s2) {
        if (s1.isEmpty() || s2.isEmpty()) return 0.0;
        Set<String> inter = new HashSet<>(s1);
        inter.retainAll(s2);
        Set<String> union = new HashSet<>(s1);
        union.addAll(s2);
        return (double) inter.size() / union.size();
    }
}
