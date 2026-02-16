package com.example.todoapp.service;


import com.example.todoapp.dto.requestdto;
import com.example.todoapp.dto.responsedto;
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
    public responsedto addTask(requestdto dto){
        todomodel task = new todomodel();
        task.setTask(dto.getTask());
        todomodel saved = repository.save(task);

        return new responsedto(saved.getId(), saved.getTask(), saved.isDone());
    }

    //read
    public List<responsedto> getAllTask(){
        return repository.findAll()
                .stream()
                .map(s-> new responsedto(
                        s.getId(),
                        s.getTask(),
                        s.isDone()
                )).toList();
    }

    public responsedto updateStatus(String id, boolean done){
        todomodel task = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        task.setDone(done);
        todomodel updated = repository.save(task);

        return new responsedto(
                updated.getId(),
                updated.getTask(),
                updated.isDone()
        );
    }

//    public todomodel updateStatus(String id, boolean done){
//        todomodel task = repository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Task not found"));
//
//        task.setDone(done);
//        return repository.save(task);
//    }

    public void delete(String id){
        repository.deleteById(id);
    }
}
