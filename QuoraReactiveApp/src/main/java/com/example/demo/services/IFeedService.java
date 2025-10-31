package com.example.demo.services;

import com.example.demo.dtos.QuestionFeedDto;
import reactor.core.publisher.Flux;

import java.util.List;

public interface IFeedService {

    void generateFeed(String userId , QuestionFeedDto questionFeed);

    Flux<QuestionFeedDto> getFeed(String userId , List<String> followingsIds , String cursor , int limit);
}
