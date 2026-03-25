package com.sammy.todolist.services;

import com.sammy.todolist.data.models.User;
import com.sammy.todolist.data.repositories.UserRepo;
import com.sammy.todolist.dtos.requests.RegisterUserRequest;
import com.sammy.todolist.dtos.requests.UpdateUserRequest;
import com.sammy.todolist.exceptions.UserAlreadyExistsException;
import com.sammy.todolist.exceptions.UserNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import static com.sammy.todolist.utils.Mapper.map;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepository;

    public String registerUser(RegisterUserRequest registerUserRequest) {
        validateUserDoesNotExist(registerUserRequest.getEmail());
        User user = map(registerUserRequest);
        userRepository.save(user);
        return user.getUsername() + " registered successfully";
    }

    public User getUserById(String id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found"));
    }

    public String updateUser(UpdateUserRequest updateUserRequest) {
        User existingUser = getUserById(updateUserRequest.getId());
        validateUniqueness(updateUserRequest, existingUser);
        map(updateUserRequest, existingUser);
        userRepository.save(existingUser);
        return existingUser.getUsername() + " updated successfully";
    }

    public String deleteUser(String id) {
        User existingUser = getUserById(id);
        userRepository.delete(existingUser);
        return existingUser.getUsername() + " deleted successfully";
    }

    private void validateUniqueness(UpdateUserRequest updateUserRequest, User existingUser) {
        if (!existingUser.getEmail().equals(updateUserRequest.getEmail())) {
            validateUserDoesNotExist(updateUserRequest.getEmail());
        }
    }

    private void validateUserDoesNotExist(String email) {
        User existingUser = userRepository.findByEmail(email);
        if (existingUser != null) {
            throw new UserAlreadyExistsException("User with this email already exists");
        }
    }
}
