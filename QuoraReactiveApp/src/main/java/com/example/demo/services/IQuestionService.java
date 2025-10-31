package com.example.demo.services;

import com.example.demo.dtos.QuestionRequestDto;
import com.example.demo.dtos.QuestionResponseDto;
import com.example.demo.models.Question;
import com.example.demo.models.QuestionElasticDocument;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

public interface IQuestionService {

    public Mono<QuestionResponseDto> createQuestion(String userId , QuestionRequestDto question);

    public Flux<QuestionResponseDto> searchQuestions(String term , int offset , int limit);

    public Flux<QuestionResponseDto> getAllQuestions(String cursor , int size);

    public Mono<QuestionResponseDto> getQuestionById(String id);

//    public List<QuestionElasticDocument> searchQuestionsByElasticSearch(String query);
}
