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
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer postId;

    @NotNull(message = "Category Id is required")
    @Positive(message = "Category id should be more than 0")
    @Column(columnDefinition = "int not null")
    private Integer categoryId;

    @NotEmpty(message = "title is required")
    @Size(min = 3, max = 100, message = "Title should be between 3 and 100 characters")
    @Column(columnDefinition = "varchar(100) not null")
    private String title;

    @NotEmpty(message = "Content is required!")
    @Size(min = 1, max = 1000, message = "Content should be between 1 and 1000 characters" )
    @Column(columnDefinition = "varchar(1000) not null")
    private String content;

    @NotNull(message = "User id is required")
    @Positive(message = "User I d should be more than 0")
    @Column(columnDefinition = "int not null")
    private Integer userid;


    private LocalDate publishDate = LocalDate.now();
}
