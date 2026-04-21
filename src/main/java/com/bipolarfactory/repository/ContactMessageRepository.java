package com.bipolarfactory.repository;

import com.bipolarfactory.model.ContactMessage;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContactMessageRepository extends MongoRepository<ContactMessage, String> {
    List<ContactMessage> findByStatusOrderByCreatedAtDesc(String status);
    List<ContactMessage> findAllByOrderByCreatedAtDesc();
    long countByStatus(String status);
}
