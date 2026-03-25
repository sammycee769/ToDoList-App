package com.sammy.todolist.dtos.requests;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UpdateToDoRequest {
    private String userId;
    private String id;
    @Size(max = 500, message = "Body cannot exceed 500 characters")
    private String body;
    @NotBlank(message = "Title is required")
    private String title;
}
