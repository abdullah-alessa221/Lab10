package com.example.exercise_repository.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer Id;


    @NotEmpty(message = "Username is required")
    @Size(min = 4, max = 30,message = "username should be between 4 and 30 characters")
    @Column(columnDefinition = "varchar(30) not null unique")
    private String userName;

    @NotEmpty(message = "password is required")
    @Size(min = 8, max = 100, message = "password should be between 8 and 100 characters")
    @Column(columnDefinition = "varchar(100) not null")
    private String password;

    @NotEmpty(message = "Email is required")
    @Email(message = "Email Must be valid email")
    @Size(min = 1, max = 50,message = "Email should be between 1 and 50 characters")
    @Column(columnDefinition = "varchar(50) not null unique")
    private String email;

    @NotNull(message = "Age is required")
    @Positive(message = "Age should be greater than 0")
    @Column(columnDefinition = "int not null")
    private Integer age;

    private LocalDate registration_date = LocalDate.now();
}
