package com.contactBook.service;

import com.contactBook.dto.ContactDTO;
import com.contactBook.exception.ResourceNotFoundException;
import com.contactBook.model.Contact;
import com.contactBook.repository.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactService {

    @Autowired
    private ContactRepository repo;

    public List<Contact> getAllContacts() {
        return repo.findAll();
    }

    public Contact createContact(ContactDTO dto) {
        Contact contact = convertToEntity(dto);
        return repo.save(contact);
    }

    public Contact getContactById(Integer id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contact not found with id " + id));
    }

    public Contact updateContact(Integer id, ContactDTO dto) {
        Contact existing = getContactById(id);
        updateEntity(existing, dto);
        return repo.save(existing);
    }

    public void deleteContact(Integer id) {
        Contact existing = getContactById(id);
        repo.delete(existing);
    }

    private Contact convertToEntity(ContactDTO dto) {
        Contact c = new Contact();
        c.setName(dto.getName());
        c.setEmail(dto.getEmail());
        c.setPhone(dto.getPhone());
        c.setAddress(dto.getAddress());
        return c;
    }

    private void updateEntity(Contact existing, ContactDTO dto) {
        existing.setName(dto.getName());
        existing.setEmail(dto.getEmail());
        existing.setPhone(dto.getPhone());
        existing.setAddress(dto.getAddress());
    }
}