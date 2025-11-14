package com.contactBook.controller;

import com.contactBook.dto.ContactDTO;
import com.contactBook.model.Contact;
import com.contactBook.service.ContactService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contacts")
public class ContactController {

    @Autowired
    private ContactService service;

    @GetMapping
    public List<Contact> getAll() {
        return service.getAllContacts();
    }

    @PostMapping
    public Contact addContact(@Valid @RequestBody ContactDTO dto) {
        return service.createContact(dto);
    }

    @GetMapping("/{id}")
    public Contact getContact(@PathVariable Integer id) {
        return service.getContactById(id);
    }

    @PutMapping("/{id}")
    public Contact updateContact(@PathVariable Integer id,
                                 @Valid @RequestBody ContactDTO dto) {
        return service.updateContact(id, dto);
    }

    @DeleteMapping("/{id}")
    public String deleteContact(@PathVariable Integer id) {
        service.deleteContact(id);
        return "Contact deleted successfully!";
    }
}