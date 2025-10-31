package com.example.demo.mapper;

import com.example.demo.dtos.LikeResponseDto;
import com.example.demo.models.Like;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class LikeMapper {
    public static LikeResponseDto toLikeResponse(Like like) {
        return LikeResponseDto.builder()
                .isLiked(like.isLiked())
                .targetId(like.getTargetId())
                .targetType(like.getTargetType())
                .createdOn(like.getCreatedAt())
                .build();
    }
}

