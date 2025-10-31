package com.example.demo.repositories;

import com.example.demo.models.Genre;
import com.example.demo.models.Like;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

public interface GenreRepository extends ReactiveMongoRepository<Genre, String> {
}
