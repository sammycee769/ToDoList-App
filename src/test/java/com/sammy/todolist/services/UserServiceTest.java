package com.sammy.todolist.services;

import com.sammy.todolist.data.models.User;
import com.sammy.todolist.data.repositories.UserRepo;
import com.sammy.todolist.dtos.requests.RegisterUserRequest;
import com.sammy.todolist.dtos.requests.UpdateUserRequest;
import com.sammy.todolist.exceptions.UserAlreadyExistsException;
import com.sammy.todolist.exceptions.UserNotFoundException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class UserServiceTest {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepo userRepository;

    private RegisterUserRequest registerUserRequest;
    private UpdateUserRequest updateUserRequest;
    private User user;

    @BeforeEach
    void setUp() {
        registerUserRequest = new RegisterUserRequest();
        registerUserRequest.setUsername("Sammy");
        registerUserRequest.setEmail("sammy@gmail.com");
        registerUserRequest.setPhoneNumber("+2348012345678");
        registerUserRequest.setPassword("password123");

        updateUserRequest = new UpdateUserRequest();
        updateUserRequest.setUsername("SammyUpdated");
        updateUserRequest.setEmail("sammyupdated@gmail.com");
        updateUserRequest.setPhoneNumber("+2348012345679");

        user = new User();
        user.setUsername("Sammy");
        user.setEmail("sammy@gmail.com");
        user.setPhoneNumber("+2348012345678");
        user = userRepository.save(user);

        updateUserRequest.setId(user.getId());
    }

    @AfterEach
    void tearDown() {
        userRepository.deleteAll();
    }

    @Test
    void registerUser_Success() {
        RegisterUserRequest newUser = new RegisterUserRequest();
        newUser.setUsername("John");
        newUser.setEmail("john@gmail.com");
        newUser.setPhoneNumber("+2348012345670");
        newUser.setPassword("password123");

        String response = userService.registerUser(newUser);

        assertTrue(response.contains("registered successfully"));
    }

    @Test
    void registerUser_UserAlreadyExists_ThrowsException() {
        assertThrows(UserAlreadyExistsException.class, () ->
                userService.registerUser(registerUserRequest));
    }

    @Test
    void getUserById_Success() {
        User foundUser = userService.getUserById(user.getId());

        assertNotNull(foundUser);
        assertEquals(user.getId(), foundUser.getId());
        assertEquals(user.getUsername(), foundUser.getUsername());
    }

    @Test
    void getUserById_UserNotFound_ThrowsException() {
        assertThrows(UserNotFoundException.class, () ->
                userService.getUserById("nonexistentId"));
    }

    @Test
    void updateUser_Success() {
        String response = userService.updateUser(updateUserRequest);

        assertTrue(response.contains("updated successfully"));

        User updatedUser = userService.getUserById(user.getId());
        assertEquals("SammyUpdated", updatedUser.getUsername());
        assertEquals("sammyupdated@gmail.com", updatedUser.getEmail());
    }

    @Test
    void updateUser_UserNotFound_ThrowsException() {
        updateUserRequest.setId("nonexistentId");

        assertThrows(UserNotFoundException.class, () ->
                userService.updateUser(updateUserRequest));
    }

    @Test
    void deleteUser_Success() {
        String response = userService.deleteUser(user.getId());

        assertTrue(response.contains("deleted successfully"));
        assertThrows(UserNotFoundException.class, () ->
                userService.getUserById(user.getId()));
    }

    @Test
    void deleteUser_UserNotFound_ThrowsException() {
        assertThrows(UserNotFoundException.class, () ->
                userService.deleteUser("nonexistentId"));
    }
}