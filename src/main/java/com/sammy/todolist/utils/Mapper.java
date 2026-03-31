package com.sammy.todolist.utils;

import com.sammy.todolist.data.models.ToDo;
import com.sammy.todolist.data.models.User;
import com.sammy.todolist.dtos.requests.*;
import com.sammy.todolist.dtos.responses.GetAllToDoListsResponse;

import java.time.LocalDateTime;

public class Mapper {
    public static ToDo map(CreateToDoRequest createToDoRequest, User validatedUser){
        ToDo toDo = new ToDo();
        toDo.setId(validatedUser.getId());
        toDo.setBody(createToDoRequest.getBody());
        toDo.setTitle(createToDoRequest.getTitle());
        return toDo;
    }
    public static void map(UpdateToDoRequest request, ToDo existingToDo) {
        existingToDo.setTitle(request.getTitle());
        existingToDo.setBody(request.getBody());
        existingToDo.setUpdatedAt(LocalDateTime.now());
    }
    public static void map(DeleteToDoRequest request, ToDo existingToDo) {
        existingToDo.setUpdatedAt(LocalDateTime.now());
    }

    public static void map(ToggleCompletedRequest request, ToDo existingToDo) {
        existingToDo.setCompleted(!existingToDo.isCompleted());
        existingToDo.setUpdatedAt(LocalDateTime.now());
    }

    public static User map(RegisterUserRequest request) {
        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPhoneNumber(request.getPhoneNumber());
        user.setPassword(request.getPassword());
        user.setCreatedAt(LocalDateTime.now());
        return user;
    }

    public static void map(UpdateUserRequest request, User existingUser) {
        existingUser.setUsername(request.getUsername());
        existingUser.setEmail(request.getEmail());
        existingUser.setPhoneNumber(request.getPhoneNumber());
        existingUser.setUpdatedAt(LocalDateTime.now());
    }

    public static GetAllToDoListsResponse map(ToDo toDo) {
        GetAllToDoListsResponse response = new GetAllToDoListsResponse();
        response.setId(toDo.getId());
        response.setTitle(toDo.getTitle());
        response.setBody(toDo.getBody());
        response.setCompleted(toDo.isCompleted());
        response.setCreatedAt(toDo.getCreatedAt());
        return response;
    }
}
