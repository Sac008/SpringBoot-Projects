package com.example.demo.services;

import com.example.demo.dtos.CountLikes;
import com.example.demo.dtos.CountDislikes;
import com.example.demo.dtos.LikeRequestDto;
import com.example.demo.dtos.LikeResponseDto;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public interface ILikeService {

    Mono<LikeResponseDto> createLike(LikeRequestDto likeRequestDto);

    Mono<CountLikes> countLikesByTargetIdAndTargetType(String targetId , String targetType);

    Mono<CountDislikes> countDislikesByTargetIdAndTargetType(String targetId , String targetType);

    Mono<LikeResponseDto> toggleLike(String targetId , String targetType);

}
