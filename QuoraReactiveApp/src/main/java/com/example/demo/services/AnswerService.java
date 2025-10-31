package com.example.demo.services;

import com.example.demo.dtos.AnswerRequestDto;
import com.example.demo.dtos.AnswerResponseDto;
import com.example.demo.dtos.UpdateAnswerDto;
import com.example.demo.models.Answer;
import com.example.demo.repositories.AnswerRepository;
import com.example.demo.repositories.QuestionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import com.example.demo.mapper.AnswerMapper;

@Service
@RequiredArgsConstructor
public class AnswerService implements IAnswerService {

    private final QuestionRepository questionRepository;

    private final AnswerRepository answerRepository;

    @Override
    public Mono<AnswerResponseDto> createAnswer(AnswerRequestDto answerRequestDto) {
        Answer answer = Answer.builder()
                .content(answerRequestDto.getContent())
                .questionId(answerRequestDto.getQuestionId())
                .build();

        return this.questionRepository.findById(answerRequestDto.getQuestionId())
                .switchIfEmpty(Mono.error(new RuntimeException("Question not found")))
                .flatMap(question ->
                    this.answerRepository.save(answer)
                            .flatMap(savedAnswer -> {
                                question.getAnswers().add(answer.getId());
                                return questionRepository.save(question)
                                        .thenReturn(answer);
                        })
            ).map(AnswerMapper::toAnswerDto)
                .doOnSuccess(response -> System.out.println("Answer saved successfully: " + response))
                .doOnError(error -> System.err.println("Error: " + error.getMessage()));
    }

    @Override
    public Mono<AnswerResponseDto> getAnswerById(String id) {
        return this.answerRepository.findById(id).map(AnswerMapper::toAnswerDto)
                .doOnSuccess(response -> System.out.println("answer retrieved successfully" + response))
                .doOnError(error -> System.out.println(error.getMessage()));
    }

    @Override
    public Flux<AnswerResponseDto> getAnswersByQuestionId(String questionId) {
        return this.answerRepository.findAnswerByQuestionId(questionId)
                .map(AnswerMapper::toAnswerDto)
                .doOnError(error -> System.out.println("Could not find something went wrong"))
                .doOnComplete(() -> System.out.println("Returning all answers of questionId: " + questionId));
    }

    @Override
    public Mono<AnswerResponseDto> updateAnswer(String id, UpdateAnswerDto updateAnswerDto) {
        return answerRepository.findById(id)
                .switchIfEmpty(Mono.error(new RuntimeException("Answer not found")))
                .flatMap(answer -> {
                    if (updateAnswerDto.getContent() != null && !updateAnswerDto.getContent().isEmpty()) {
                        answer.setContent(updateAnswerDto.getContent());
                    }

                    return answerRepository.save(answer)
                            .map(AnswerMapper::toAnswerDto);
                });
    }

    @Override
    public Mono<AnswerResponseDto> deleteAnswer(String id) {
        return this.answerRepository.findById(id)
                .switchIfEmpty(Mono.error(new RuntimeException("Something went wrong")))
                .flatMap(answer -> {
                   return this.questionRepository.findById(answer.getQuestionId())
                            .switchIfEmpty(Mono.error(new RuntimeException("Question not found")))
                            .flatMap(question -> {
                                question.getAnswers().remove(answer.getId());
                                return questionRepository.save(question)
                                        .then(this.answerRepository.deleteById(answer.getId()))
                                        .thenReturn(answer);
                            });
                }).map(AnswerMapper::toAnswerDto)
                .doOnError(error -> System.err.println("Error: " + error.getMessage()))
                .doOnSuccess(response -> System.out.println("Answer deleted successfully: " + response));
    }
}
