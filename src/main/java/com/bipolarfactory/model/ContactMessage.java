package com.bipolarfactory.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "contact_submissions")
public class ContactMessage {

    @Id
    private String id;

    private String name;
    private String email;
    private String company;
    private String service;
    private String message;

    @Builder.Default
    private String status = "NEW";

    @CreatedDate
    private LocalDateTime createdAt;
}
