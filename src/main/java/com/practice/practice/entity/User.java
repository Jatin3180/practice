package com.practice.practice.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name= "student")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id",unique = true,nullable = false,updatable = false)
    private Long id;
    @Column(name = "name")
    private String name;
    @Column(name="phone")
    private String phone;
    @NotBlank(message = "Email is required")
    @Email
    @Column(name ="email")
    private String email;
    @Column(name = "standard")
    private String standard;
    @Column(name = "description",columnDefinition = "TEXT")
    private String description;


}

//table -- db -- don't allowed spaces and uppercase letters
//columns -- use underscore -- student_name  , studentName X
//class --first letter upper
//method name and variable --- starting with small letter -- createStudent()