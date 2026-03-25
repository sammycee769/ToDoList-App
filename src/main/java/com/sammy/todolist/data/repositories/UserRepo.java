package com.sammy.todolist.data.repositories;

import com.sammy.todolist.data.models.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends MongoRepository<User,String> {
   User findByEmail(String email);

    User findByPhoneNumber(String phoneNumber);
}
