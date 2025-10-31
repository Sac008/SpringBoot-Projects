package com.example.demo.dtos;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Repository;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LikeRequestDto {

    @NotBlank(message = "targetId cannot be blank")
    private String targetId;

    @NotBlank(message = "targetType cannot be blank")
    private String targetType;

    @NotBlank(message = "is Liked cannot be blank")
    private boolean isLiked;
}
