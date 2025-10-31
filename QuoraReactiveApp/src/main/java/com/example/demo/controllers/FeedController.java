package com.example.demo.controllers;

import com.example.demo.dtos.QuestionFeedDto;
import com.example.demo.repositories.UserRepository;
import com.example.demo.services.IFeedService;
import com.example.demo.services.IUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/feed")
public class FeedController {

    private final IFeedService feedService;
    private final UserRepository userRepository;

    @GetMapping("/{userId}")
    public Flux<QuestionFeedDto> getFeed(@PathVariable String userId , @RequestParam(required = false,
                                                                        defaultValue = "") String cursor , @RequestParam int limit) {

        return userRepository.findById(userId)
                .map(user -> new ArrayList<>(user.getUserFollowings())) // convert Set → List
                .flatMapMany(followingUserIds -> feedService.getFeed(userId, followingUserIds, cursor, limit)
                );
    }
}
