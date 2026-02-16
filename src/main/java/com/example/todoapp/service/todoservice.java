package com.example.todoapp.service;


import com.example.todoapp.model.todomodel;
import com.example.todoapp.repository.todorepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class todoservice {
    private final todorepository repository;

    public todoservice(todorepository repository) {
        this.repository = repository;
    }

    //create
    public todomodel addTask(todomodel task){
        return repository.save(task);
    }

    //read
    public List<todomodel> getAllTask(){
        return repository.findAll();
    }

    public todomodel updateStatus(String id, boolean done){
        todomodel task = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        task.setDone(done);
        return repository.save(task);
    }

    public void delete(String id){
        repository.deleteById(id);
    }
}
