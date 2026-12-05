package com.researchconnect.repository;

import com.researchconnect.model.ResearchProject;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<ResearchProject, Long> {
}
