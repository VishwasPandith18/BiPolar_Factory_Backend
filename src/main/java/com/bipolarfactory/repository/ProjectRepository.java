package com.bipolarfactory.repository;

import com.bipolarfactory.model.Project;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectRepository extends MongoRepository<Project, String> {
    List<Project> findByFeaturedTrueOrderBySortOrderAsc();
    List<Project> findByCategoryOrderBySortOrderAsc(String category);
    List<Project> findAllByOrderBySortOrderAsc();
}
