package com.example.demo.models;

import org.springframework.data.annotation.Id;

public class Follow {

    @Id
    private String id;

    private String targetId;

    private String targetType; // Genre , User
}
