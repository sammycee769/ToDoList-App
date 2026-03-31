package com.sammy.todolist.dtos.responses;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class GetAllToDoListsResponse {
    private String id;
    private String title;
    private String body;
    private boolean completed;
    private LocalDateTime createdAt;
}
