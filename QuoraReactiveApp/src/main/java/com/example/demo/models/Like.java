package com.example.demo.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document(collection = "likes")
public class Like {

    @Id
    private String id;

    private String targetId; // Question_Id , Answer_Id , Comments_Id

    private String targetType; // Question , Answer , Comments

    private boolean isLiked; // true for liked , false for disliked

    @CreatedDate
    private LocalDateTime createdAt;

}
