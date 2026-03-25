package com.sammy.todolist.data.repositories;

import com.sammy.todolist.data.models.ToDo;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ToDoListRepo extends MongoRepository<ToDo, String> {
    List<ToDo> findAllByUserId(String userId);
}
