package com.example.demo.services;

import com.example.demo.dtos.CountDislikes;
import com.example.demo.dtos.CountLikes;
import com.example.demo.dtos.LikeRequestDto;
import com.example.demo.dtos.LikeResponseDto;
import com.example.demo.mapper.LikeMapper;
import com.example.demo.models.Like;
import com.example.demo.repositories.LikeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class LikeService implements ILikeService{

    private final LikeRepository likeRepository;
    @Override
    public Mono<LikeResponseDto> createLike(LikeRequestDto likeRequestDto) {
        return this.likeRepository.findLikeByTargetIdAndTargetType(likeRequestDto.getTargetId(), likeRequestDto.getTargetType())
                .map(LikeMapper::toLikeResponse)
                .switchIfEmpty(
                        Mono.defer(() -> {
                            Like like = Like.builder()
                                    .targetId(likeRequestDto.getTargetId())
                                    .targetType(likeRequestDto.getTargetType())
                                    .isLiked(likeRequestDto.isLiked())
                                    .build();
                            return this.likeRepository.save(like)
                                    .map(LikeMapper::toLikeResponse)
                                    .doOnError(error -> System.out.println("Could not like this entity something went wrong"))
                                    .doOnSuccess(response -> System.out.println("Like created successfully"));
                        })
                );
    }

    @Override
    public Mono<CountLikes> countLikesByTargetIdAndTargetType(String targetId, String targetType) {
        return this.likeRepository.countByTargetIdAndTargetTypeAndIsLikedTrue(targetId , targetType)
                .doOnError(error -> System.out.println("Could not count likes by targetId " + targetId + " and targetType " + targetType))
                .map(response -> {
                    return CountLikes.builder().targetType(targetType).likeCount(response).build();
                })
                .doOnSuccess(response -> System.out.println("Count likes by targetId " + targetId + " and " + targetType));
    }

    @Override
    public Mono<CountDislikes> countDislikesByTargetIdAndTargetType(String targetId, String targetType) {
        return this.likeRepository.countByTargetIdAndTargetTypeAndIsLikedFalse(targetId , targetType)
                .doOnError(error -> System.out.println("Could not count dislikes by targetId" + targetId + " and targetType " + targetType))
                .map(response -> {
                    return CountDislikes.builder().targetType(targetType).dislikeCount(response).build();
                })
                .doOnSuccess(response -> System.out.println("Count dislikes by targetId " + targetId + " and " + targetType));
    }

    @Override
    public Mono<LikeResponseDto> toggleLike(String targetId, String targetType) {
        return this.likeRepository.findLikeByTargetIdAndTargetType(targetId , targetType)
                .switchIfEmpty(Mono.error(new RuntimeException("Could not find target")))
                .flatMap(response -> {
                    response.setLiked(!response.isLiked());
                    return likeRepository.save(response);
                }).map(LikeMapper::toLikeResponse)
                .doOnError(error -> System.out.println("Something went wrong"))
                .doOnSuccess(response -> System.out.println("Target toggled successfully"));
    }
}
