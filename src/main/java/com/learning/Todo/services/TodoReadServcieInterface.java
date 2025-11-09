package com.learning.Todo.services;

import com.learning.Todo.entity.Status;
import com.learning.Todo.entity.ToDo;
import org.springframework.http.ResponseEntity;

import java.text.ParseException;
import java.util.Date;
import java.util.List;

public interface TodoReadServcieInterface {
    List<ToDo> getAlltodos();


    List<ToDo> findByStatus(Status status);

    List<ToDo> findByCreatedat(String date) throws ParseException;

    List<ToDo> findByTitle(String string);

    //List<ToDo> findBycreatedAt(String date) throws ParseException;
}
