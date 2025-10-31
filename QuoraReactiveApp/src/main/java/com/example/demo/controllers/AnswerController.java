package com.example.demo.controllers;

import com.example.demo.dtos.AnswerRequestDto;
import com.example.demo.dtos.AnswerResponseDto;
import com.example.demo.dtos.UpdateAnswerDto;
import com.example.demo.services.AnswerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/answer")
@RequiredArgsConstructor
public class AnswerController {

    private final AnswerService answerService;

    @PostMapping
    public Mono<AnswerResponseDto> postNewAnswer(@RequestBody AnswerRequestDto answerRequestDto) {
        return this.answerService.createAnswer(answerRequestDto)
                .doOnError(error -> System.out.println(error.getMessage()))
                .doOnSuccess(answer -> System.out.println(answer.toString()));
    }

    @GetMapping("/{answerId}")
    public Mono<AnswerResponseDto> getAnswerById(@PathVariable String answerId) {
        return this.answerService.getAnswerById(answerId).doOnError(error -> System.out.println(error.getMessage()))
                .doOnSuccess(answer -> System.out.println(answer.toString()));
    }

    @PutMapping("/{answerId}")
    public Mono<AnswerResponseDto> putAnswerById(@PathVariable String answerId , @RequestBody UpdateAnswerDto updateAnswerDto) {
        return this.answerService.updateAnswer(answerId, updateAnswerDto)
                .doOnError(error -> System.out.println(error.getMessage()))
                .doOnSuccess(answer -> System.out.println("Answer updated successfully"));
    }

    @DeleteMapping("/{answerId}")
    public Mono<AnswerResponseDto> deleteAnswerById(@PathVariable String answerId) {
        return this.answerService.deleteAnswer(answerId).doOnError(error -> System.out.println(error.getMessage()))
                .doOnSuccess(answer -> System.out.println("Answer deleted successfully"));
    }

    @GetMapping("/questions/{questionId}")
    public Flux<AnswerResponseDto> getAnswersByQuestionId(@PathVariable String questionId) {
        return this.answerService.getAnswersByQuestionId(questionId)
                .doOnError(error -> System.out.println(error.getMessage()))
                .doOnComplete(() -> System.out.println("Returning all answers from controller"));
    }
}
