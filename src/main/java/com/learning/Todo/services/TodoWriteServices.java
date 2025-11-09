package com.learning.Todo.services;

import com.learning.Todo.entity.Status;
import com.learning.Todo.entity.ToDo;
import com.learning.Todo.entity.User;
import com.learning.Todo.repository.ToDoRepository;
import com.learning.Todo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Optional;

@Service
public class TodoWriteServices implements TodoWriteServiceInterface {

    @Autowired
    private ToDoRepository toDoRepository;

    @Autowired
    private UserRepository userRepository;


    private User getCurrentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found: " + username));
    }

    @Override
    public boolean updatestatus(Status status, Integer id) {
        User user = getCurrentUser();
        Optional<ToDo> todoOpt = toDoRepository.findByUserAndId(user, id);

        if (todoOpt.isPresent()) {
            ToDo todo = todoOpt.get();
            todo.setStatus(status);
            toDoRepository.save(todo);
            return true;
        }
        return false;
    }

    @Override
    public boolean createtodo(ToDo toDo) {
        User user = getCurrentUser();
        toDo.setUser(user);
        ToDo saved = toDoRepository.save(toDo);
        return saved != null;
    }

    @Override
    public boolean deletetodo(Integer id) {
        User user = getCurrentUser();
        Optional<ToDo> todoOpt = toDoRepository.findByUserAndId(user, id);

        if (todoOpt.isPresent()) {
            toDoRepository.delete(todoOpt.get());
            return true;
        }
        return false;
    }

    @Override
    public boolean updatetask(Integer id, String description, Date dueDate, String title) {
        User user = getCurrentUser();
        Optional<ToDo> todolst = toDoRepository.findByUserAndId(user,id);
        if(todolst.isPresent()){
            ToDo todo = todolst.get();
            todo.setTitle(title);
            todo.setDescription(description);
            todo.setDue_date(dueDate);
            toDoRepository.save(todo);
            return true;
        }
        return false;
    }
}
