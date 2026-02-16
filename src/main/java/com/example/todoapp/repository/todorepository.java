package com.example.todoapp.repository;

import com.example.todoapp.model.todomodel;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface todorepository extends MongoRepository<todomodel, String> {
}
