package com.learning.Todo.repository;

import com.learning.Todo.entity.Status;
import com.learning.Todo.entity.ToDo;
import com.learning.Todo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Repository
public interface ToDoRepository extends JpaRepository<ToDo, Integer> {


    List<ToDo> findByUserAndStatus(User user, Status status);


    @Query(value = "SELECT * FROM todo WHERE user_id = :userId ORDER BY duedate DESC", nativeQuery = true)
    List<ToDo> findAllByUserOrderByDueDateDesc(Integer userId);


    List<ToDo> findByUserAndTitleContainingIgnoreCase(User user, String keyword);


    List<ToDo> findAllByUser(User user);


    Optional<ToDo> findByUserAndId(User user, Integer id);

//    Optional<ToDo> findByUserAndId(Integer id, User user);
}
