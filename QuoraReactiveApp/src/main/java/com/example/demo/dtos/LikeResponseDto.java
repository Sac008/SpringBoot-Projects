package com.example.demo.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LikeResponseDto {


    private String targetId;

    private String targetType;

    private Boolean isLiked;

    private LocalDateTime createdOn;
}
