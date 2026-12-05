package com.researchconnect.config;

import com.researchconnect.model.ResearchProject;
import com.researchconnect.model.Researcher;
import com.researchconnect.repository.ProjectRepository;
import com.researchconnect.repository.ResearcherRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner initDatabase(ResearcherRepository researcherRepo, ProjectRepository projectRepo) {
        return args -> {
            if (researcherRepo.count() == 0) {
                Researcher r1 = researcherRepo.save(new Researcher(null, "Sushant Sonawane", "sushant@terna.edu", "123456",
                        "Terna Engineering College", "Final Year CS Student",
                        "Building full-stack Java Spring Boot & AI recommendation platforms.",
                        "Java, Spring Boot, MySQL, NLP, Machine Learning",
                        "Recommendation Systems, Big Data, Backend Architecture"));

                Researcher r2 = researcherRepo.save(new Researcher(null, "Kunal Deshmukh", "kunal@coep.edu", "123456",
                        "COEP Technological University", "ML Research Intern",
                        "Working on transformer models and scalable data pipelines.",
                        "Python, Machine Learning, NLP, Big Data, PostgreSQL",
                        "Natural Language Processing, Deep Learning, Recommendation Systems"));

                Researcher r3 = researcherRepo.save(new Researcher(null, "Dr. Ananya Sharma", "ananya@iitb.ac.in", "123456",
                        "IIT Bombay", "Assistant Professor",
                        "Leading distributed systems and blockchain consensus research.",
                        "Blockchain, Distributed Systems, Java, Cryptography",
                        "Smart Contracts, Web3 Security, Big Data"));

                Researcher r4 = researcherRepo.save(new Researcher(null, "Meera Nair", "meera@iisc.ac.in", "123456",
                        "IISc Bangalore", "Data Science Fellow",
                        "Exploring graph neural networks for academic collaboration graphs.",
                        "Python, Graph ML, Machine Learning, MySQL, React",
                        "Graph Analytics, Recommendation Systems, AI Ethics"));

                projectRepo.save(new ResearchProject(null,
                        "Hybrid Academic Collaborator Graph Engine",
                        "Designing a real-time graph + Jaccard similarity recommendation system for university researchers.",
                        "Java, Spring Boot, Machine Learning, NLP", "OPEN",
                        r1.getId(), r1.getName(), r1.getInstitution()));

                projectRepo.save(new ResearchProject(null,
                        "Decentralized Peer-Review Verification Protocol",
                        "Using zero-knowledge proofs and smart contracts to verify academic paper reviews.",
                        "Blockchain, Java, Cryptography", "OPEN",
                        r3.getId(), r3.getName(), r3.getInstitution()));
            }
        };
    }
}
