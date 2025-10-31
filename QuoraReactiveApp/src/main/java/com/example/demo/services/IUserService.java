package com.example.demo.services;

import com.example.demo.dtos.UserRequestDto;
import com.example.demo.models.Genre;
import com.example.demo.models.QuoraUser;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface IUserService {

    Mono<QuoraUser> createUser(UserRequestDto userRequestDto);

    Flux<QuoraUser> getAllUsers();

    Mono<QuoraUser> getUserById(String id);

    Mono<QuoraUser> findUserById(Long id);

    Mono<QuoraUser> followAnotherUser(String ownUserId , String anotherUserId);

    Mono<Genre> likeAnotherGenre(String ownUserId , String genreId);
}
