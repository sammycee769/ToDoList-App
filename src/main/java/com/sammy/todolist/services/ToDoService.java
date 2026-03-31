package com.sammy.todolist.services;

import com.sammy.todolist.data.models.User;
import com.sammy.todolist.data.models.ToDo;
import com.sammy.todolist.data.repositories.ToDoListRepo;
import com.sammy.todolist.data.repositories.UserRepo;
import com.sammy.todolist.dtos.requests.*;
import com.sammy.todolist.dtos.responses.GetAllToDoListsResponse;
import com.sammy.todolist.exceptions.ToDoNotFoundException;
import com.sammy.todolist.exceptions.UnauthorizedException;
import com.sammy.todolist.exceptions.UserNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import static com.sammy.todolist.utils.Mapper.map;

@Service
public class ToDoService {
    @Autowired
    private ToDoListRepo toDoListRepo;
    @Autowired
    private UserRepo userRepo;

    public String createTodo(CreateToDoRequest createToDoRequest) {
        User validatedUser = validateUserExists(createToDoRequest.getUserId());
        ToDo toDo = map(createToDoRequest,validatedUser);
        toDoListRepo.save(toDo);
        return toDo.getTitle() + " created successfully";
    }

    public List<GetAllToDoListsResponse> getAllToDoLists(String userId) {
        validateUserExists(userId);
        List<ToDo> toDos = toDoListRepo.findAllByUserId(userId);
        List<GetAllToDoListsResponse> toDoResponses = new ArrayList<>();
        for (ToDo toDo : toDos) {
            toDoResponses.add(map(toDo));
        }
        return toDoResponses;
    }

    public ToDo getToDoById(GetToDoByIdRequest getToDoByIdRequest) {
        validateUserExists(getToDoByIdRequest.getUserId());
        ToDo toDo = toDoListRepo.findById(getToDoByIdRequest.getId())
                .orElseThrow(()-> new ToDoNotFoundException("Todo Not found "));
        authorizedUserCheck(getToDoByIdRequest.getUserId(), toDo);
        return toDo;
    }

    public String updateToDo(UpdateToDoRequest updateToDoRequest) {
        validateUserExists(updateToDoRequest.getUserId());

        GetToDoByIdRequest getToDoByIdRequest = new GetToDoByIdRequest();
        getToDoByIdRequest.setUserId(updateToDoRequest.getUserId());
        getToDoByIdRequest.setId(updateToDoRequest.getId());

        ToDo existingToDo = getToDoById(getToDoByIdRequest);
        map(updateToDoRequest, existingToDo);
        toDoListRepo.save(existingToDo);
        return existingToDo.getTitle() + " updated successfully";
    }

    public String deleteToDo(DeleteToDoRequest deleteToDoRequest) {
        validateUserExists(deleteToDoRequest.getUserId());
        GetToDoByIdRequest getToDoByIdRequest = new GetToDoByIdRequest();
        getToDoByIdRequest.setUserId(deleteToDoRequest.getUserId());
        getToDoByIdRequest.setId(deleteToDoRequest.getId());

        ToDo existingToDo = getToDoById(getToDoByIdRequest);
        toDoListRepo.delete(existingToDo);
        return existingToDo.getTitle() + " deleted successfully";
    }

    public String toggleCompleted(ToggleCompletedRequest toggleCompletedRequest) {
        validateUserExists(toggleCompletedRequest.getUserId());
        GetToDoByIdRequest getToDoByIdRequest = new GetToDoByIdRequest();
        getToDoByIdRequest.setUserId(toggleCompletedRequest.getUserId());
        getToDoByIdRequest.setId(toggleCompletedRequest.getId());

        ToDo existingToDo = getToDoById(getToDoByIdRequest);
        map(toggleCompletedRequest, existingToDo);
        toDoListRepo.save(existingToDo);
        return existingToDo.getTitle() + " toggled successfully";
    }

    private static void authorizedUserCheck(String userId, ToDo toDo) {
        if (!toDo.getUserId().equals(userId)) {
            throw new UnauthorizedException("You don't have access to this todo");
        }
    }

    private User validateUserExists(String userId) {
        return userRepo.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found"));
    }

}
