package com.learning.Todo.services;

import com.learning.Todo.entity.Status;
import com.learning.Todo.entity.ToDo;

import java.util.Date;

public interface TodoWriteServiceInterface {

    boolean updatestatus(Status status,Integer id);

    boolean createtodo(ToDo toDo);

    boolean deletetodo(Integer id);


    boolean updatetask(Integer id, String description, Date dueDate, String title);
}
