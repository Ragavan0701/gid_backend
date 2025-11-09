package com.learning.Todo.controller;
import org.springframework.security.core.context.SecurityContextHolder;
import com.learning.Todo.entity.Status;
import com.learning.Todo.entity.ToDo;
import com.learning.Todo.services.TodoReadServcieInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.util.List;

@CrossOrigin(origins = {"http://localhost:3000","https://gid-frontend-d18ozn4xy-ragavan0701s-projects.vercel.app"})
@RestController
@RequestMapping("/api/todo")
public class TodoController {

    @Autowired
    private TodoReadServcieInterface todoReadServcieInterface;

    @GetMapping("/api/test-auth")
    public ResponseEntity<String> testAuth() {
        String user = SecurityContextHolder.getContext().getAuthentication() != null ?
                SecurityContextHolder.getContext().getAuthentication().getName() : "No Auth";
        System.out.println("Current user: " + user);
        return ResponseEntity.ok("User: " + user);
    }

    @GetMapping
    public ResponseEntity<List<ToDo>> getAllToDo() {
        System.out.println("Controller layer: inside of get all todo");
        try {
            List<ToDo> todos = todoReadServcieInterface.getAlltodos();
            return ResponseEntity.ok(todos);
        } catch (RuntimeException ex) {
            ex.printStackTrace();
            if (ex.getMessage().contains("User not authenticated")) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
            } else if (ex.getMessage().contains("User not found")) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
            }
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }


    @GetMapping("status/{status}")
    public ResponseEntity<?> getByStatus(@PathVariable("status") String statusStr){
        try {
            String normalized = statusStr.trim().replaceAll("\\s+", "_").toUpperCase();
            Status status;
            try {
                status = Status.valueOf(normalized);
            } catch (IllegalArgumentException ex) {
                return ResponseEntity.badRequest().body("Invalid status: " + statusStr);
            }

            List<ToDo> todos = todoReadServcieInterface.findByStatus(status);
            return ResponseEntity.ok(todos);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed: " + e.getMessage());
        }
    }


    @GetMapping("/search")
    public ResponseEntity<List<ToDo>> getByTitle(@RequestParam("q") String query){
        try {
            List<ToDo> byTitle = todoReadServcieInterface.findByTitle(query);
            return ResponseEntity.ok(byTitle);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }


    @GetMapping("find_by_date/{date}")
    public ResponseEntity<?> findByCreatedAt(@PathVariable("date") String dateString){
        try {
            List<ToDo> list = todoReadServcieInterface.findByCreatedat(dateString);
            return ResponseEntity.ok(list);
        } catch (ParseException e) {
            return ResponseEntity.badRequest().body("Invalid date format: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed: " + e.getMessage());
        }
    }
}
