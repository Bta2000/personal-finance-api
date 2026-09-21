package com.codewithbita.personalfinanceapi.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "users", schema = "personal_finance")
public class UserEntity {
    // شخص

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    // شناسه کاربر

    @NotBlank
    @Column(name = "first_name", nullable = false)
    private String firstName;
    // نام شخص

    @NotBlank
    @Column(name = "last_name", nullable = false)
    private String lastName;
    // فامیلی شخص

    @NotBlank
    @Email
    @Column(name = "email", nullable = false)
    private String email;
    // ایمیل کاربر

    @Column(name = "phone_number")
    private String phoneNumber;
    // شماره تماس کاربر

    @NotBlank
    @Column(name = "password", nullable = false)
    private String password;
    // پسورد کاربر
}