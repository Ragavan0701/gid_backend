package com.learning.Todo.services;

import com.learning.Todo.repository.UserRepository;

public interface UserServiceInterface {

    boolean alreadyexist(String username);
    void creatUser(String username , String password);

    boolean validateUser(String username, String password);
}
