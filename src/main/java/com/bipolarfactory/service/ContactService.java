package com.bipolarfactory.service;

import com.bipolarfactory.dto.ContactRequest;
import com.bipolarfactory.model.ContactMessage;
import com.bipolarfactory.repository.ContactMessageRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ContactService {

    private final ContactMessageRepository contactMessageRepository;

    public ContactMessage submitContact(ContactRequest request) {
        log.info("Processing contact submission from: {}", request.getEmail());

        ContactMessage message = ContactMessage.builder()
                .name(request.getName())
                .email(request.getEmail())
                .company(request.getCompany())
                .service(request.getService())
                .message(request.getMessage())
                .status("NEW")
                .createdAt(LocalDateTime.now())
                .build();

        ContactMessage saved = contactMessageRepository.save(message);
        log.info("Contact submission saved with ID: {}", saved.getId());
        return saved;
    }

    public List<ContactMessage> getAllSubmissions() {
        return contactMessageRepository.findAllByOrderByCreatedAtDesc();
    }

    public List<ContactMessage> getNewSubmissions() {
        return contactMessageRepository.findByStatusOrderByCreatedAtDesc("NEW");
    }

    public long countNewSubmissions() {
        return contactMessageRepository.countByStatus("NEW");
    }
}
