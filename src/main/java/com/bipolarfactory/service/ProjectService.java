package com.bipolarfactory.service;

import com.bipolarfactory.model.Project;
import com.bipolarfactory.repository.ProjectRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository projectRepository;

    @PostConstruct
    public void seedProjects() {
        if (projectRepository.count() == 0) {
            log.info("Seeding initial project data...");
            projectRepository.saveAll(List.of(
                Project.builder()
                    .title("Neural Flux")
                    .shortDescription("AI-powered real-time data intelligence platform")
                    .description("A bleeding-edge machine learning system that processes 2M+ data points per second, surfacing actionable insights across distributed networks. Built with transformer architectures and edge computing principles.")
                    .category("AI & ML")
                    .client("QuantumEdge Corp")
                    .year("2024")
                    .tags(List.of("AI", "Machine Learning", "Real-time", "Python", "Kubernetes"))
                    .imageUrl("https://images.unsplash.com/photo-1677442135703-1787eea5ce01?w=800&q=80")
                    .accentColor("#FF2D55")
                    .featured(true)
                    .sortOrder(1)
                    .build(),
                Project.builder()
                    .title("Vortex OS")
                    .shortDescription("Next-generation operating environment for enterprise teams")
                    .description("A radical rethinking of how enterprise teams interact with software. Vortex OS provides a unified cognitive layer across all tools, eliminating context-switching and cognitive load through ambient AI assistance.")
                    .category("Product Design")
                    .client("Meridian Systems")
                    .year("2024")
                    .tags(List.of("UX Design", "React", "Electron", "TypeScript"))
                    .imageUrl("https://images.unsplash.com/photo-1558618666-fcd25c85cd64?w=800&q=80")
                    .accentColor("#5E5CE6")
                    .featured(true)
                    .sortOrder(2)
                    .build(),
                Project.builder()
                    .title("Chrome Manifesto")
                    .shortDescription("Brutalist brand identity for a crypto-native collective")
                    .description("A provocative brand system built on tension and contradiction. Chrome Manifesto merges brutalist typography with liquid metal aesthetics to create an identity that challenges every convention of financial branding.")
                    .category("Branding")
                    .client("DarkPool DAO")
                    .year("2023")
                    .tags(List.of("Brand Identity", "Motion Design", "3D", "Web3"))
                    .imageUrl("https://images.unsplash.com/photo-1634017839464-5c339ebe3cb4?w=800&q=80")
                    .accentColor("#FF9F0A")
                    .featured(true)
                    .sortOrder(3)
                    .build(),
                Project.builder()
                    .title("Phantom Commerce")
                    .shortDescription("Invisible infrastructure for frictionless global trade")
                    .description("A headless commerce architecture serving 50+ markets simultaneously. Phantom Commerce processes $40M+ monthly GMV through an API-first approach that renders storefronts in under 800ms globally.")
                    .category("Development")
                    .client("NovaTrade Global")
                    .year("2023")
                    .tags(List.of("Next.js", "GraphQL", "Microservices", "AWS"))
                    .imageUrl("https://images.unsplash.com/photo-1563013544-824ae1b704d3?w=800&q=80")
                    .accentColor("#30D158")
                    .featured(false)
                    .sortOrder(4)
                    .build(),
                Project.builder()
                    .title("Signal & Noise")
                    .shortDescription("Data visualization platform for financial intelligence")
                    .description("Transforming complex market data into visceral, real-time visual narratives. Signal & Noise processes terabytes of financial signals into intuitive dashboards used by 200+ trading desks worldwide.")
                    .category("Data & Analytics")
                    .client("Obsidian Capital")
                    .year("2024")
                    .tags(List.of("D3.js", "WebGL", "Python", "Kafka", "Redis"))
                    .imageUrl("https://images.unsplash.com/photo-1611974789855-9c2a0a7236a3?w=800&q=80")
                    .accentColor("#64D2FF")
                    .featured(false)
                    .sortOrder(5)
                    .build(),
                Project.builder()
                    .title("Ghost Protocol")
                    .shortDescription("Zero-knowledge identity verification at scale")
                    .description("A cryptographic identity infrastructure that allows organizations to verify users without collecting personal data. Ghost Protocol has processed 8M+ verifications with a false positive rate of 0.0003%.")
                    .category("Security")
                    .client("Cipher Labs")
                    .year("2023")
                    .tags(List.of("ZK Proofs", "Rust", "Cryptography", "WebAssembly"))
                    .imageUrl("https://images.unsplash.com/photo-1526374965328-7f61d4dc18c5?w=800&q=80")
                    .accentColor("#BF5AF2")
                    .featured(false)
                    .sortOrder(6)
                    .build()
            ));
            log.info("Project seeding complete.");
        }
    }

    public List<Project> getAllProjects() {
        return projectRepository.findAllByOrderBySortOrderAsc();
    }

    public List<Project> getFeaturedProjects() {
        return projectRepository.findByFeaturedTrueOrderBySortOrderAsc();
    }

    public List<Project> getProjectsByCategory(String category) {
        return projectRepository.findByCategoryOrderBySortOrderAsc(category);
    }

    public Project getProjectById(String id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found with id: " + id));
    }
}
