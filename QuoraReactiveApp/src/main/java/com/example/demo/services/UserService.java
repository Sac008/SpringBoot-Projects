package com.example.demo.services;

import com.example.demo.dtos.UserRequestDto;
import com.example.demo.enums.FollowEnums;
import com.example.demo.events.FollowEvent;
import com.example.demo.models.Genre;
import com.example.demo.models.QuoraUser;
import com.example.demo.producers.KafkaEventProducer;
import com.example.demo.repositories.GenreRepository;
import com.example.demo.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class UserService implements IUserService {

    private final KafkaEventProducer kafkaEventProducer;

    private final UserRepository userRepository;

    private final GenreRepository genreRepository;

    @Override
    public Mono<QuoraUser> createUser(UserRequestDto userRequestDto) {
        QuoraUser quoraUser = QuoraUser.builder()
                .name(userRequestDto.getName())
                .build();

        return this.userRepository.save(quoraUser)
                .doOnSuccess(response -> System.out.println("user created successfully: " + response))
                .doOnError(throwable -> System.out.println("user created failed: " + throwable.getMessage()));
    }

    @Override
    public Flux<QuoraUser> getAllUsers() {
        return null;
    }

    @Override
    public Mono<QuoraUser> findUserById(Long id) {
        return null;
    }

    @Override
    public Mono<QuoraUser> followAnotherUser(String ownUserId , String anotherUserId) {
        FollowEvent followEvent = FollowEvent.builder()
                .userId(ownUserId)
                .targetId(anotherUserId)
                .targetType(FollowEnums.USER)
                .build();

        return Mono.fromFuture(kafkaEventProducer.publishFollowing(followEvent))
                .flatMap(result -> {
                    // Kafka send succeeded
                    return this.userRepository.findById(anotherUserId);
                })
                .onErrorResume(err -> {
                    // Kafka send failed
                    return Mono.error(new RuntimeException(err.getMessage()));
            });
    }

    @Override
    public Mono<Genre> likeAnotherGenre(String ownUserId , String genreId) {
        FollowEvent followEvent = FollowEvent.builder()
                .userId(ownUserId)
                .targetId(genreId)
                .targetType(FollowEnums.GENRE)
                .build();

        return Mono.fromFuture(kafkaEventProducer.publishFollowing(followEvent))
                .flatMap(result -> {
                    // Kafka send succeeded
                    return this.genreRepository.findById(genreId);
                })
                .onErrorResume(err -> {
                    // Kafka send failed
                    return Mono.error(new RuntimeException(err.getMessage()));
            });
    }

    @Override
    public Mono<QuoraUser> getUserById(String id) {
        return this.userRepository.findById(id);
    }
}
