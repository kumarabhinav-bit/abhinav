package com.abhinav.portfolio.service;

import com.abhinav.portfolio.entity.ContactMessage;
import com.abhinav.portfolio.repository.ContactMessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ContactMessageService {

    private final ContactMessageRepository contactMessageRepository;

    public ContactMessage saveMessage(ContactMessage message) {
        return contactMessageRepository.save(message);
    }

    public List<ContactMessage> getAllMessages() {
        return contactMessageRepository.findAll(Sort.by(Sort.Direction.DESC, "createdAt"));
    }

    public ContactMessage markAsRead(UUID id) {
        ContactMessage msg = contactMessageRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Message not found"));
        msg.setIsRead(true);
        return contactMessageRepository.save(msg);
    }

    public void deleteMessage(UUID id) {
        contactMessageRepository.deleteById(id);
    }
}
