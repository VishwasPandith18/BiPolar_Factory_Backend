package com.bipolarfactory.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "projects")
public class Project {

    @Id
    private String id;

    private String title;
    private String description;
    private String shortDescription;
    private String category;
    private String client;
    private String year;
    private List<String> tags;
    private String imageUrl;
    private String accentColor;
    private boolean featured;
    private int sortOrder;
}
