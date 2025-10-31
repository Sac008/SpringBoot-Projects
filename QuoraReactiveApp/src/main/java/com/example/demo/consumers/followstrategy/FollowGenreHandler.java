package com.example.demo.consumers.followstrategy;

import com.example.demo.events.FollowEvent;
import com.example.demo.models.Genre;
import com.example.demo.models.QuoraUser;
import com.example.demo.repositories.GenreRepository;
import com.example.demo.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
@Service
public class FollowGenreHandler implements FollowHandler {

    private final GenreRepository genreRepository;
    private final UserRepository userRepository;

    @Override
    public void handleFollow(FollowEvent followEvent) {
          this.genreRepository.findById(followEvent.getTargetId())
                .switchIfEmpty(Mono.error(new RuntimeException("No Genre found")))
                .flatMap((genre) -> {
                    return this.userRepository.findById(followEvent.getUserId())
                            .switchIfEmpty(Mono.error(new RuntimeException("No User found")))
                            .flatMap((user) -> {
                                user.getFollowsGenres().add(followEvent.getTargetId());
                                return userRepository.save(user).thenReturn(genre);
                            });
                }).subscribe((updatedUser) -> System.out.println("User liked a new genre with id: " + followEvent.getTargetId()));
    }
}
