package com.sammy.todolist.dtos.requests;

import lombok.Data;

@Data
public class DeleteToDoRequest {
    private String userId;
    private String id;
}
