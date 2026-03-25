package com.sammy.todolist.dtos.requests;

import lombok.Data;

@Data
public class CreateToDoRequest {
    private String title;
    private String body;
    private String userId;
}
