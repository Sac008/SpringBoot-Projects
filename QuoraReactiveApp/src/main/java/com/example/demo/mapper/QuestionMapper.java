package com.example.demo.mapper;

import com.example.demo.dtos.QuestionFeedDto;
import com.example.demo.dtos.QuestionResponseDto;
import com.example.demo.models.Question;

public class QuestionMapper {

    public static QuestionResponseDto toQuestionResponseDto(Question question) {
        return QuestionResponseDto.builder()
                .id(question.getId())
                .title(question.getTitle())
                .content(question.getContent())
                .createdAt(question.getCreatedAt())
                .build();
    }

    public static QuestionFeedDto toQuestionFeedDto(Question question) {
        return QuestionFeedDto.builder()
                .id(question.getId())
                .title(question.getTitle())
                .content(question.getContent())
                .createdAt(question.getCreatedAt())
                .build();
    }
}
