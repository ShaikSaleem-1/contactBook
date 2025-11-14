package com.contactBook.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ContactDTO {

    @NotBlank(message = "Name is required")
    private String name;

    @Email(message = "Invalid email format")
    private String email;

    @Size(max = 15, message = "Phone must be at most 15 characters")
    private String phone;

    @Size(max = 255, message = "Address is too long")
    private String address;
}