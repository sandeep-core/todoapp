package com.example.todoapp.controller;

import com.example.todoapp.dto.requestdto;
import com.example.todoapp.dto.responsedto;
import com.example.todoapp.model.todomodel;
import com.example.todoapp.repository.todorepository;
import com.example.todoapp.service.todoservice;
import jakarta.validation.Valid;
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
    public responsedto addtask(@Valid @RequestBody requestdto task){
        return service.addTask(task);
    }

    //read

    @GetMapping("/get")
    public List<responsedto> getAllTask(){
        return service.getAllTask();
    }

    @PatchMapping("/update/{id}")
    public responsedto update(@PathVariable String id,
                              @RequestBody requestdto dto) {
        return service.updateStatus(id, dto.isDone());
    }
//    public todomodel update(@PathVariable String id,@RequestBody boolean done){
//       return service.updateStatus(id,done);
//    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable String id){
        service.delete(id);
    }


}
