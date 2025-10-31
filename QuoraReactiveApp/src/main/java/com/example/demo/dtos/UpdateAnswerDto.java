package com.example.demo.dtos;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;
import lombok.NonNull;

@Data
@Builder
public class UpdateAnswerDto {

    @NotBlank(message= "This field cannot be null if update in progress")
    private String content;
}
