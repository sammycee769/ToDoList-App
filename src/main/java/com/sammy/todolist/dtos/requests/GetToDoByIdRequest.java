package com.sammy.todolist.dtos.requests;

import lombok.Data;

@Data
public class GetToDoByIdRequest {
    private String userId;
    private String id;
}
