package com.example.demo.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuestionRequestDto {

    @NotBlank(message= "Title is required")
    @Size(min= 10 , max= 100, message="Title length must be in between 10 and 100 characters")
    private String title;

    @NotBlank(message= "Content is required")
    @Size(min=10 , max= 1000 , message= "Length of this content should be in bw 10 to 1000")
    private String content;

}
