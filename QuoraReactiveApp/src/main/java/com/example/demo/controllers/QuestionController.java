package com.example.demo.controllers;

import com.example.demo.dtos.QuestionRequestDto;
import com.example.demo.dtos.QuestionResponseDto;
import com.example.demo.models.QuestionElasticDocument;
import com.example.demo.services.IQuestionElasticIndexingService;
import com.example.demo.services.IQuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequestMapping("/api/questions")
@RequiredArgsConstructor
public class QuestionController {

    private final IQuestionService questionService;


    @PostMapping("/{userId}")
    public Mono<QuestionResponseDto> createQuestion(@PathVariable String userId , @RequestBody QuestionRequestDto questionRequestDto) {
        return questionService.createQuestion(userId , questionRequestDto)
                .doOnSuccess(response -> System.out.println("Question created successfully in controller: " + response))
                .doOnError(error -> System.out.println("Error creating question in controller: " + error.getMessage()));
    }

    @GetMapping("/{id}")
    public Mono<QuestionResponseDto> getQuestionById(@PathVariable String id) {
        return this.questionService.getQuestionById(id)
                .doOnError(error -> System.out.println("Question not found in controller: " + error.getMessage()))
                .doOnSuccess(response -> System.out.println("Question get successfully in controller: " + response));
    }

    @GetMapping("")
    public Flux<QuestionResponseDto> getAllQuestions(@RequestParam(required = false) String cursor,
                                                     @RequestParam(defaultValue = "10") int size) {
        return this.questionService.getAllQuestions(cursor, size)
                .doOnError(error -> System.out.println("Error getting questions in controller: " + error.getMessage()))
                .doOnComplete(() -> System.out.println("Questions retrieved successfully in controller: " + cursor));
    }

    @DeleteMapping("/{id}")
    public Mono<Void> deleteQuestionById(@PathVariable Long id) {
        throw new UnsupportedOperationException("not implemented yet");
    }

    @GetMapping("/search")
    public Flux<QuestionResponseDto> searchQuestion(@RequestParam String query,
                                                    @RequestParam(defaultValue = "0") int page,
                                                    @RequestParam(defaultValue = "10") int size) {
        return this.questionService.searchQuestions(query, page, size);
    }

    @GetMapping("/tag/{tag}")
    public Flux<QuestionResponseDto> searchQuestionByTag(@PathVariable String tag,
                                                         @RequestParam(defaultValue = "0") int page_num,
                                                         @RequestParam(defaultValue = "10") int size) {
        throw new UnsupportedOperationException("not implemented yet");
    }

//    @GetMapping("/elasticsearch")
//    public List<QuestionElasticDocument> searchQuestionsByElasticSearch(@RequestParam String query) {
//        return questionService.searchQuestionsByElasticSearch(query);
//    }
}
