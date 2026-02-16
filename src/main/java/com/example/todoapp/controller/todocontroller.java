package com.example.todoapp.controller;

import com.example.todoapp.model.todomodel;
import com.example.todoapp.repository.todorepository;
import com.example.todoapp.service.todoservice;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("*")
public class todocontroller {
    private final todoservice service;


    public todocontroller(todoservice service) {
        this.service = service;

    }

    @PostMapping("/add-task")
    public todomodel addtask(@RequestBody todomodel task){
        return service.addTask(task);
    }

    //read

    @GetMapping("/get")
    public List<todomodel> getAllTask(){
        return service.getAllTask();
    }

    @PatchMapping("/update/{id}")
    public todomodel update(@PathVariable String id,@RequestBody boolean done){
       return service.updateStatus(id,done);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable String id){
        service.delete(id);
    }


}
