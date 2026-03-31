package com.sammy.todolist.controllers;

import com.sammy.todolist.dtos.requests.CreateToDoRequest;
import com.sammy.todolist.dtos.responses.ApiResponse;
import com.sammy.todolist.dtos.responses.GetAllToDoListsResponse;
import com.sammy.todolist.exceptions.UserNotFoundException;
import com.sammy.todolist.services.ToDoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/todos")
public class ToDoController {

    @Autowired
    private ToDoService toDoService;

    @PostMapping("/create")
    public ResponseEntity<ApiResponse> createTodo(@Valid @RequestBody CreateToDoRequest createToDoRequest){
        try{
            return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse(true,"ToDo Created Successfully",toDoService.createTodo(createToDoRequest)));
        }catch (UserNotFoundException exception){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse(false,exception.getMessage(),null));
        }
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<ApiResponse> getAllToDoLists(@PathVariable String userId){
        try {
            List<GetAllToDoListsResponse> toDoListsResponse = toDoService.getAllToDoLists(userId);
            return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse(true,"ToDos Retrieved Successfully",toDoListsResponse));
        }catch (UserNotFoundException exception){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse(false,exception.getMessage(),null));
        }
    }

    public ResponseEntity<ApiResponse> getToDoById

}
