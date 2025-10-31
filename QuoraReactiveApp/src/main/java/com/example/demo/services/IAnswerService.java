package com.example.demo.services;

import com.example.demo.dtos.AnswerRequestDto;
import com.example.demo.dtos.AnswerResponseDto;
import com.example.demo.dtos.UpdateAnswerDto;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface IAnswerService {

    public Mono<AnswerResponseDto> createAnswer(AnswerRequestDto answerRequestDto);

    public Mono<AnswerResponseDto> getAnswerById(String id);

    public Flux<AnswerResponseDto> getAnswersByQuestionId(String questionId);

    public Mono<AnswerResponseDto> updateAnswer(String id, UpdateAnswerDto updateAnswerDto);

    public Mono<AnswerResponseDto> deleteAnswer(String id);

}
