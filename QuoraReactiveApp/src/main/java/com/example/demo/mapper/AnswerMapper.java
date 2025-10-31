package com.example.demo.mapper;

import com.example.demo.dtos.AnswerResponseDto;
import com.example.demo.dtos.QuestionResponseDto;
import com.example.demo.models.Answer;
import com.example.demo.models.Question;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class AnswerMapper {
    public static AnswerResponseDto toAnswerDto(Answer answer) {
        return AnswerResponseDto.builder()
                .id(answer.getId())
                .content(answer.getContent())
                .createdAt(answer.getCreatedAt())
                .build();
    }
}
