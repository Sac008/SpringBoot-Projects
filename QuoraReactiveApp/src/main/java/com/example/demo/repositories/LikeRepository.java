package com.example.demo.repositories;

import com.example.demo.dtos.CountLikes;
import com.example.demo.models.Like;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public interface LikeRepository extends ReactiveMongoRepository<Like, String> {

    Mono<Long> countByTargetIdAndTargetTypeAndIsLikedTrue(String targetId, String targetType);

    Mono<Long> countByTargetIdAndTargetTypeAndIsLikedFalse(String targetId, String targetType);

    Mono<Like> findLikeByTargetIdAndTargetType(String targetId, String targetType);
}
