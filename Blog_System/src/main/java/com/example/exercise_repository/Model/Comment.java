package com.example.exercise_repository.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer commentId;

    @NotNull(message = "User id is required")
    @Positive(message = "User id should be more than 0")
    @Column(columnDefinition = "int not null")
    private Integer userId;

    @NotNull(message = "Post id is required")
    @Positive(message = "Post id should be more than 0")
    @Column(columnDefinition = "int not null")
    private Integer postId;

    @NotEmpty(message = "Content is required")
    @Size(min = 1, max = 100, message = "Content should be between 1 and 1000 characters")
    @Column(columnDefinition = "varchar(1000) not null")
    private String content;


    private LocalDate commentDate = LocalDate.now();
}
