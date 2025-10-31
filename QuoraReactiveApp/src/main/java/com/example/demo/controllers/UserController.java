package com.example.demo.controllers;

import com.example.demo.dtos.UserRequestDto;
import com.example.demo.models.QuoraUser;
import com.example.demo.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    @PostMapping("")
    public Mono<QuoraUser> createUser(@RequestBody UserRequestDto userRequestDto) {
        return this.userService.createUser(userRequestDto);
    }

    @PostMapping("/follow")
    public Mono<QuoraUser> followUser(@RequestParam String myId , @RequestParam String followerId) {
        return this.userService.followAnotherUser(myId, followerId);
    }

    @GetMapping("/{id}")
    public Mono<QuoraUser> getUser(@PathVariable String id) {
        return this.userService.getUserById(id);
    }


//    @GetMapping
//    public Mono<QuoraUser> getAllUsers() {
//
//    }


}
