package com.abhinav.portfolio.controller;

import com.abhinav.portfolio.entity.ContactMessage;
import com.abhinav.portfolio.service.ContactMessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ContactMessageController {

    private final ContactMessageService contactMessageService;

    // Public
    @PostMapping("/contact")
    public ResponseEntity<ContactMessage> sendMessage(@RequestBody ContactMessage message) {
        return ResponseEntity.ok(contactMessageService.saveMessage(message));
    }

    // Admin
    @GetMapping("/admin/messages")
    public ResponseEntity<List<ContactMessage>> getMessages() {
        return ResponseEntity.ok(contactMessageService.getAllMessages());
    }

    @PutMapping("/admin/messages/{id}/read")
    public ResponseEntity<ContactMessage> markAsRead(@PathVariable UUID id) {
        return ResponseEntity.ok(contactMessageService.markAsRead(id));
    }

    @DeleteMapping("/admin/messages/{id}")
    public ResponseEntity<Void> deleteMessage(@PathVariable UUID id) {
        contactMessageService.deleteMessage(id);
        return ResponseEntity.noContent().build();
    }
}
