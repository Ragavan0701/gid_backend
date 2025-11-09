package com.learning.Todo.controller;

import com.learning.Todo.DTO.StatusUpdateRequest;
import com.learning.Todo.DTO.TaskUpdate;
import com.learning.Todo.entity.Status;
import com.learning.Todo.entity.ToDo;
import com.learning.Todo.services.TodoWriteServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@CrossOrigin(origins = {"http://localhost:3000","https://gid-frontend-d18ozn4xy-ragavan0701s-projects.vercel.app"})
@RestController
@RequestMapping("/api/todo")
public class Todowritecontroller {

    @Autowired
    private TodoWriteServiceInterface todoWriteServiceInterface;


    @PostMapping
    public ResponseEntity<String> createTodo(@Validated @RequestBody ToDo todo){

        System.out.println(todo.toString());
        try {
            boolean success = todoWriteServiceInterface.createtodo(todo);
            if (success) {
                return ResponseEntity.status(HttpStatus.CREATED).body("Created Successfully");
            } else {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                        .body("Failed to create a new ToDo");
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error: " + e.getMessage());
        }
    }

    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteByTitle(@RequestParam("id") Integer id){
        System.out.println("contoller " +id);
        try{
            boolean deleted = todoWriteServiceInterface.deletetodo(id);
            if (deleted) {
                return ResponseEntity.ok("Deleted Successfully");
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Todo not found for given title");
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed: " + e.getMessage());
        }
    }


    @PutMapping("/status")
    public ResponseEntity<String> updateStatus(@RequestBody StatusUpdateRequest requestBody) {
       // System.out.println(requestBody.toString());
        try {
            Integer id = requestBody.getId();
            String statusStr = requestBody.getStatus();

            if (statusStr == null || statusStr.isBlank()) {
                return ResponseEntity.badRequest().body("Missing status value");
            }

            // Normalize incoming string to enum constant format (e.g. "In Progress" -> IN_PROGRESS)
            String normalized = statusStr.trim().replaceAll("\\s+", "_");
            Status status;
            try {
                status = Status.valueOf(normalized);
            } catch (IllegalArgumentException ex) {
                return ResponseEntity.badRequest().body("Invalid status value: " + statusStr);
            }

            boolean updated = todoWriteServiceInterface.updatestatus(status, id);
            if (updated) {
                return ResponseEntity.ok("Updated Successfully");
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Todo not found for given title");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed: " + e.getMessage());
        }
    }

    @PutMapping("/update")
    public ResponseEntity<String> updateTask(@RequestBody TaskUpdate request){
        try {
                Integer id = request.getId();
                String title = request.getTitle();
                String description = request.getDescription();
                Date due_date = request.getDue_date();
                if(todoWriteServiceInterface.updatetask(id,description,due_date,title)){
                    return ResponseEntity.ok("Updated Successfully");
                }
                return ResponseEntity.badRequest().body("Failed check the parameters");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to update "+e.getMessage());
        }
    }

}
