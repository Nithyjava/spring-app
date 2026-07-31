package com.example.demo.controller;

import com.example.demo.ApiResponse;
import com.example.demo.models.ToDo;
import com.example.demo.models.User;
import com.example.demo.service.ToDoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1")
public class FirstController {

     @Autowired
     private ToDoService toDoService;

    @GetMapping("/me")
    ResponseEntity<?> getHelloWorld(@AuthenticationPrincipal User currentUser){
        if (currentUser == null) {
            ApiResponse response = new ApiResponse( false, "Unauthorized",
                    HttpStatus.UNAUTHORIZED.value()
            );
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);

        }
       return ResponseEntity.status(HttpStatus.OK).body(Map.of("authUser",currentUser));
    }

    @PostMapping("/hh")
    String testing(){
        return "Hello Nithy";
    }

    @PostMapping("/create")
    ResponseEntity<ToDo> createToDo(@RequestBody ToDo data) {
        try {
            System.out.println("Test");
            return new ResponseEntity<>(toDoService.create(data), HttpStatus.CREATED);
        } catch (Exception e) {
            System.out.println(e);
            throw new RuntimeException(e);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<ToDo> getToDoById(@PathVariable int id) {
        return new ResponseEntity<>(toDoService.getToDos(id), HttpStatus.OK);
    }
}
