package com.example.demo.consumers.followstrategy;

import co.elastic.clients.elasticsearch.security.User;
import com.example.demo.events.FollowEvent;
import com.example.demo.models.QuoraUser;
import com.example.demo.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
@Service
public class FollowUserHandler implements FollowHandler {

    private final UserRepository userRepository;

    @Override
    public void handleFollow(FollowEvent followEvent) {
        this.userRepository.findById(followEvent.getUserId())
                .switchIfEmpty(Mono.error(new RuntimeException("User not found")))
                .flatMap(user -> {
                      return this.userRepository.findById(followEvent.getTargetId())
                                    .switchIfEmpty(Mono.error(new RuntimeException("Target User not found")))
                                    .flatMap((response) -> {
                                        user.getUserFollowings().add(followEvent.getTargetId());
                                        response.getUserFollowers().add(followEvent.getUserId());
                                        return userRepository.save(user)
                                                .flatMap(savedUser -> userRepository.save(response));
                                    });
                }).subscribe((updatedUser -> System.out.println("User got a new follower with ID: " + followEvent.getTargetId())));
    }
}
