package com.sammy.todolist.data.models;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "todos")
@Data
public class ToDo {
    @Id
    private String id;
    @NotBlank(message = "Title Cannot Be Blank")
    private String title;
    @Size(max = 500, message = "Body cannot exceed 500 characters")
    private String body;
    private boolean isCompleted = false;
    private String userId;
    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt;
}
