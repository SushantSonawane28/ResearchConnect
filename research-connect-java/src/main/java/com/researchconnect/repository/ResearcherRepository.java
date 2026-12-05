package com.researchconnect.repository;

import com.researchconnect.model.Researcher;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ResearcherRepository extends JpaRepository<Researcher, Long> {
    Optional<Researcher> findByEmail(String email);
}
