package com.learning.Todo.services;

import com.learning.Todo.entity.Status;
import com.learning.Todo.entity.ToDo;
import com.learning.Todo.entity.User;
import com.learning.Todo.repository.ToDoRepository;
import com.learning.Todo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.util.List;

@Service
public class TodoReadService implements TodoReadServcieInterface {

    @Autowired
    private ToDoRepository toDoRepository;

    @Autowired
    private UserRepository userRepository;

    private User getCurrentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        System.out.println("Extracted from SecurityContext: " + username);
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("❌ User not found in DB: " + username));
    }



    @Override
    public List<ToDo> getAlltodos() {
        System.out.println("Service layer: getAlltodos() called");
        User user = getCurrentUser();
        System.out.println("Service layer: Current user: " + user.getUsername());
//        Long  userId = userRepository.findByUsername(user.getUsername()).map(User::getId)
//                .orElseThrow(() -> new RuntimeException("User not found"));;
        List<ToDo> todos = toDoRepository.findAllByUser(user);
        System.out.println("Service layer: Found todos: " + todos.size());
        return todos;
    }

    @Override
    public List<ToDo> findByStatus(Status status) {
        User user = getCurrentUser();
        return toDoRepository.findByUserAndStatus(user, status);
    }

    @Override
    public List<ToDo> findByCreatedat(String date) throws ParseException {
        return List.of();
    }

    @Override
    public List<ToDo> findByTitle(String keyword) {
        User user = getCurrentUser();
        return toDoRepository.findByUserAndTitleContainingIgnoreCase(user, keyword);
    }
}
