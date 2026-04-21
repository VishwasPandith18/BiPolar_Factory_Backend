package com.bipolarfactory.controller;

import com.bipolarfactory.dto.ApiResponse;
import com.bipolarfactory.dto.ContactRequest;
import com.bipolarfactory.model.ContactMessage;
import com.bipolarfactory.service.ContactService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/contact")
@RequiredArgsConstructor
public class ContactController {

    private final ContactService contactService;

    @PostMapping("/submit")
    public ResponseEntity<ApiResponse<ContactMessage>> submitContact(
            @Valid @RequestBody ContactRequest request) {
        log.info("Received contact submission from: {}", request.getEmail());
        ContactMessage saved = contactService.submitContact(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Message received! We'll be in touch soon.", saved));
    }

    @GetMapping("/submissions")
    public ResponseEntity<ApiResponse<List<ContactMessage>>> getAllSubmissions() {
        List<ContactMessage> submissions = contactService.getAllSubmissions();
        return ResponseEntity.ok(
                ApiResponse.success("Fetched " + submissions.size() + " submissions", submissions));
    }

    @GetMapping("/submissions/new")
    public ResponseEntity<ApiResponse<List<ContactMessage>>> getNewSubmissions() {
        List<ContactMessage> submissions = contactService.getNewSubmissions();
        return ResponseEntity.ok(
                ApiResponse.success("Fetched new submissions", submissions));
    }

    @GetMapping("/submissions/count")
    public ResponseEntity<ApiResponse<Long>> countNewSubmissions() {
        long count = contactService.countNewSubmissions();
        return ResponseEntity.ok(
                ApiResponse.success("New submission count", count));
    }
}
