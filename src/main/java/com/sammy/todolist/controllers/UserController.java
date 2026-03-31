package com.sammy.todolist.controllers;

import com.sammy.todolist.dtos.requests.DeleteToDoRequest;
import com.sammy.todolist.dtos.requests.RegisterUserRequest;
import com.sammy.todolist.dtos.requests.UpdateUserRequest;
import com.sammy.todolist.dtos.responses.ApiResponse;
import com.sammy.todolist.exceptions.UserAlreadyExistsException;
import com.sammy.todolist.exceptions.UserNotFoundException;
import com.sammy.todolist.services.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/register-user")
    public ResponseEntity<ApiResponse> registerUser(@Valid @RequestBody RegisterUserRequest registerUserRequest){
        try{
            return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse(true,"User registered successfully",userService.registerUser(registerUserRequest)));
        }catch (UserAlreadyExistsException exception){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(false,exception.getMessage(),null));
        }
    }

    @PutMapping("/update-user")
    public ResponseEntity<ApiResponse> updateUser(@Valid @RequestBody UpdateUserRequest updateUserRequest){
        try {
            return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse(true,"User updated successfully",userService.updateUser(updateUserRequest)));
        }catch (UserNotFoundException | UserAlreadyExistsException exception){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(false,exception.getMessage(),null));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteUser( @PathVariable String id){
        try{
            return ResponseEntity.status(HttpStatus.OK).body((new ApiResponse(true,"User deleted successfully",userService.deleteUser(id))));
        }catch (UserNotFoundException exception){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse(false,exception.getMessage(),null));
        }
    }


}
