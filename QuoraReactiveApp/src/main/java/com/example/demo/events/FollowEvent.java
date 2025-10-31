package com.example.demo.events;

import com.example.demo.enums.FollowEnums;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class FollowEvent {

    private String userId;

    private String targetId;

    private FollowEnums targetType;

    private LocalDateTime timestamp;

}
