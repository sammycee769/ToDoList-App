package com.sammy.todolist.services;

import com.sammy.todolist.data.models.ToDo;
import com.sammy.todolist.data.models.User;
import com.sammy.todolist.data.repositories.ToDoListRepo;
import com.sammy.todolist.data.repositories.UserRepo;
import com.sammy.todolist.dtos.requests.*;
import com.sammy.todolist.exceptions.ToDoNotFoundException;
import com.sammy.todolist.exceptions.UnauthorizedException;
import com.sammy.todolist.exceptions.UserNotFoundException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class ToDoServiceTest {

    @Autowired
    private ToDoService toDoService;

    @Autowired
    private ToDoListRepo toDoListRepo;

    @Autowired
    private UserRepo userRepo;

    private User user;
    private ToDo toDo;
    private CreateToDoRequest createToDoRequest;
    private GetToDoByIdRequest getToDoByIdRequest;
    private UpdateToDoRequest updateToDoRequest;
    private DeleteToDoRequest deleteToDoRequest;
    private ToggleCompletedRequest toggleCompletedRequest;

    @BeforeEach
    void setUp() {
        user = new User();
        user.setUsername("Sammy");
        user.setEmail("sammy@gmail.com");
        user.setPhoneNumber("+2348012345678");
        user = userRepo.save(user);

        toDo = new ToDo();
        toDo.setTitle("Buy groceries");
        toDo.setBody("Get milk and eggs");
        toDo.setUserId(user.getId());
        toDo = toDoListRepo.save(toDo);

        createToDoRequest = new CreateToDoRequest();
        createToDoRequest.setUserId(user.getId());
        createToDoRequest.setTitle("New Task");
        createToDoRequest.setBody("Task details");

        getToDoByIdRequest = new GetToDoByIdRequest();
        getToDoByIdRequest.setUserId(user.getId());
        getToDoByIdRequest.setId(toDo.getId());

        updateToDoRequest = new UpdateToDoRequest();
        updateToDoRequest.setUserId(user.getId());
        updateToDoRequest.setId(toDo.getId());
        updateToDoRequest.setTitle("Updated Task");
        updateToDoRequest.setBody("Updated body");

        deleteToDoRequest = new DeleteToDoRequest();
        deleteToDoRequest.setUserId(user.getId());
        deleteToDoRequest.setId(toDo.getId());

        toggleCompletedRequest = new ToggleCompletedRequest();
        toggleCompletedRequest.setUserId(user.getId());
        toggleCompletedRequest.setId(toDo.getId());
    }

    @AfterEach
    void tearDown() {
        toDoListRepo.deleteAll();
        userRepo.deleteAll();
    }

    @Test
    void createTodo_Success() {
        String response = toDoService.createTodo(createToDoRequest);
        assertTrue(response.contains("created successfully"));
    }

    @Test
    void createTodo_UserNotFound_ThrowsException() {
        createToDoRequest.setUserId("nonexistentId");
        assertThrows(UserNotFoundException.class, () ->
                toDoService.createTodo(createToDoRequest));
    }

//    @Test
//    void getAllToDoLists_Success() {
//        List<ToDo> todos = toDoService.getAllToDoLists(user.getId());
//        assertNotNull(todos);
//        assertFalse(todos.isEmpty());
//        assertEquals(1, todos.size());
//    }

    @Test
    void getAllToDoLists_UserNotFound_ThrowsException() {
        assertThrows(UserNotFoundException.class, () ->
                toDoService.getAllToDoLists("nonexistentId"));
    }

    @Test
    void getToDoById_Success() {
        ToDo foundToDo = toDoService.getToDoById(getToDoByIdRequest);
        assertNotNull(foundToDo);
        assertEquals(toDo.getId(), foundToDo.getId());
        assertEquals(toDo.getTitle(), foundToDo.getTitle());
    }

    @Test
    void getToDoById_ToDoNotFound_ThrowsException() {
        getToDoByIdRequest.setId("nonexistentId");
        assertThrows(ToDoNotFoundException.class, () ->
                toDoService.getToDoById(getToDoByIdRequest));
    }

    @Test
    void getToDoById_UnauthorizedUser_ThrowsException() {
        User anotherUser = new User();
        anotherUser.setUsername("John");
        anotherUser.setEmail("john@gmail.com");
        anotherUser.setPhoneNumber("+2348012345679");
        anotherUser = userRepo.save(anotherUser);

        getToDoByIdRequest.setUserId(anotherUser.getId());
        final User finalAnotherUser = anotherUser;
        assertThrows(UnauthorizedException.class, () ->
                toDoService.getToDoById(getToDoByIdRequest));
    }

    @Test
    void updateToDo_Success() {
        String response = toDoService.updateToDo(updateToDoRequest);
        assertTrue(response.contains("updated successfully"));

        GetToDoByIdRequest verify = new GetToDoByIdRequest();
        verify.setUserId(user.getId());
        verify.setId(toDo.getId());
        ToDo updatedToDo = toDoService.getToDoById(verify);
        assertEquals("Updated Task", updatedToDo.getTitle());
        assertEquals("Updated body", updatedToDo.getBody());
    }

    @Test
    void updateToDo_UserNotFound_ThrowsException() {
        updateToDoRequest.setUserId("nonexistentId");
        assertThrows(UserNotFoundException.class, () ->
                toDoService.updateToDo(updateToDoRequest));
    }

    @Test
    void deleteToDo_Success() {
        String response = toDoService.deleteToDo(deleteToDoRequest);
        assertTrue(response.contains("deleted successfully"));
        assertThrows(ToDoNotFoundException.class, () ->
                toDoService.getToDoById(getToDoByIdRequest));
    }

    @Test
    void deleteToDo_UserNotFound_ThrowsException() {
        deleteToDoRequest.setUserId("nonexistentId");
        assertThrows(UserNotFoundException.class, () ->
                toDoService.deleteToDo(deleteToDoRequest));
    }

    @Test
    void toggleCompleted_Success() {
        String response = toDoService.toggleCompleted(toggleCompletedRequest);
        assertTrue(response.contains("toggled successfully"));

        GetToDoByIdRequest verify = new GetToDoByIdRequest();
        verify.setUserId(user.getId());
        verify.setId(toDo.getId());
        ToDo updatedToDo = toDoService.getToDoById(verify);
        assertTrue(updatedToDo.isCompleted());
    }

    @Test
    void toggleCompleted_UserNotFound_ThrowsException() {
        toggleCompletedRequest.setUserId("nonexistentId");
        assertThrows(UserNotFoundException.class, () ->
                toDoService.toggleCompleted(toggleCompletedRequest));
    }
}