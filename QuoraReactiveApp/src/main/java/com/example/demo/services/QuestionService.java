package com.example.demo.services;

import com.example.demo.dtos.QuestionFeedDto;
import com.example.demo.dtos.QuestionRequestDto;
import com.example.demo.dtos.QuestionResponseDto;
import com.example.demo.events.ViewCountEvent;
import com.example.demo.mapper.QuestionMapper;
import com.example.demo.models.Question;
import com.example.demo.producers.KafkaEventProducer;
import com.example.demo.repositories.QuestionRepository;
import com.example.demo.utils.CursorUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class QuestionService implements IQuestionService {

    private final QuestionRepository questionRepository;
    private final KafkaEventProducer kafkaEventProducer;
    private final IFeedService feedService;
//    private final IQuestionElasticIndexingService questionElasticIndexingService;
//    private final QuestionDocumentRepository questionDocumentRepository;

    @Override
    public Mono<QuestionResponseDto> createQuestion(String userId , QuestionRequestDto question) {
        Question newQuestion = Question.builder()
                            .title(question.getTitle())
                            .content(question.getContent())
                            .authorId(userId)
                            .build();
        return questionRepository.save(newQuestion)
                .map(savedQuestion -> {
//                    this.questionElasticIndexingService.createQuestionElasticIndex(savedQuestion);
                    QuestionFeedDto questionFeed = QuestionFeedDto.builder()
                            .id(savedQuestion.getId())
                            .title(savedQuestion.getTitle())
                            .content(savedQuestion.getContent())
                            .createdAt(savedQuestion.getCreatedAt())
                            .build();
                    this.feedService.generateFeed(userId , questionFeed);
                    return QuestionMapper.toQuestionResponseDto(newQuestion);
                })
                .doOnSuccess(response -> System.out.println("Question created successfully: " + response))
                .doOnError(error -> System.out.println("Error creating question: " + error.getMessage()));
    }

    public Flux<QuestionResponseDto> searchQuestions(String searchTerm , int page , int size){

        return this.questionRepository.findByTitleOrContentContainingIgnoreCase(searchTerm , PageRequest.of(page , size))
                .map(QuestionMapper::toQuestionResponseDto)
                .doOnError(error -> System.out.println("Error searching questions: " + error.getMessage()))
                .doOnComplete(() -> System.out.println("Questions searching completed"));
    }

    public Flux<QuestionResponseDto> getAllQuestions(String cursor , int size){
        Pageable pageable = PageRequest.of(0, size);
        if(!CursorUtils.isValidCursor(cursor)){
            return this.questionRepository.findTop10ByOrderByCreatedAtAsc().take(size)
                    .map(QuestionMapper::toQuestionResponseDto)
                    .doOnError(error -> System.out.println("Error searching questions: " + error.getMessage()))
                    .doOnComplete(() -> System.out.println("Questions searching completed"));
        }
        else {
            LocalDateTime cursorTimeStamp = CursorUtils.parseCursor(cursor);
            return this.questionRepository.findByCreatedAtGreaterThanOrderByCreatedAtAsc(cursorTimeStamp ,pageable)
                    .map(QuestionMapper::toQuestionResponseDto)
                    .doOnError(error -> System.out.println("Error searching questions: " + error.getMessage()))
                    .doOnComplete(() -> System.out.println("Questions searching completed"));
        }
    }

    @Override
    public Mono<QuestionResponseDto> getQuestionById(String id) {
        return this.questionRepository.findById(id)
                .map(QuestionMapper::toQuestionResponseDto)
                .doOnError(error -> System.out.println("Error searching questions: " + error.getMessage()))
                .doOnSuccess((response) -> {
                    System.out.println("Questions found: " + response);
                    ViewCountEvent viewCountEvent = ViewCountEvent.builder().targetId(id)
                                                     .targetType("question")
                                                     .timestamp(LocalDateTime.now())
                                                     .build();
                    kafkaEventProducer.publishViewCountEvent(viewCountEvent);
                }
            );
    }

//    @Override
//    public List<QuestionElasticDocument> searchQuestionsByElasticSearch(String query) {
//        return this.questionDocumentRepository.findByTitleContainingOrContentContaining(query , query);
//    }
}
