package com.contactBook.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.contactBook.model.Contact;

public interface ContactRepository extends JpaRepository<Contact, Integer> {

}