package com.example.demo.controllers;

import com.example.demo.dtos.CountDislikes;
import com.example.demo.dtos.CountLikes;
import com.example.demo.dtos.LikeRequestDto;
import com.example.demo.dtos.LikeResponseDto;
import com.example.demo.services.LikeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/like")
@RequiredArgsConstructor
public class LikeController {

    private final LikeService likeService;

    @PostMapping
    public Mono<LikeResponseDto> addLike(@RequestBody LikeRequestDto likeRequestDto) {
        return this.likeService.createLike(likeRequestDto)
                .doOnError(error -> System.out.println(error.getMessage()))
                .doOnSuccess(response -> System.out.println("Like for " + likeRequestDto.getTargetType() + " added"));
    }

    @GetMapping("/liked")
    public Mono<CountLikes> getLiked(@RequestParam("targetId") String targetId , @RequestParam("targetType") String targetType) {
        return this.likeService.countLikesByTargetIdAndTargetType(targetId, targetType)
                .doOnError(error -> System.out.println(error.getMessage()))
                .doOnSuccess(count -> System.out.println("Like for " + targetId + " with count " + count));
    }

    @GetMapping("/disliked")
    public Mono<CountDislikes> getDisliked(@RequestParam("targetId") String targetId , @RequestParam("targetType") String targetType) {
        return this.likeService.countDislikesByTargetIdAndTargetType(targetId, targetType)
                .doOnError(error -> System.out.println(error.getMessage()))
                .doOnSuccess(count -> System.out.println("Like for " + targetId + " with count " + count));
    }

    @PutMapping
    public Mono<LikeResponseDto> updateLike(@RequestParam("targetId") String targetId, @RequestParam("targetType") String targetType) {
        return this.likeService.toggleLike(targetId, targetType)
                .doOnError(error -> System.out.println(error.getMessage()))
                .doOnSuccess(response -> System.out.println("Like for " + targetId + " with count " + response));
    }
}
