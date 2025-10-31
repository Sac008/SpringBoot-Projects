package com.example.demo.models;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.annotation.Collation;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "questions")
public class Question {

    @Id
    private String id;

    @NotBlank(message= "Title is required")
    @Size(min= 10 , max= 100, message="Title length must be in between 10 and 100 characters")
    private String title;

    @NotBlank(message= "Content is required")
    @Size(min=10 , max= 1000 , message= "Length of this content should be in bw 10 to 1000")
    private String content;

    private String authorId;

    private Integer views;

    @CreatedDate
    private LocalDateTime createdAt;

    @LastModifiedDate
    private LocalDateTime updatedAt;

    List<String> answers = new ArrayList<>();

    @NotBlank(message= "creatorId is mandatory")
    private String creatorId;
}
