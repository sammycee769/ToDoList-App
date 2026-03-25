package com.sammy.todolist.dtos.requests;

import lombok.Data;

@Data
public class ToggleCompletedRequest {
    private String userId;
    private String id;
}
