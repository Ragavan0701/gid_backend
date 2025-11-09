package com.learning.Todo.DTO;

public class StatusUpdateRequest {
    private Integer id;
    private String status;

    // getters & setters

    public void setStatus(String status) {
        this.status = status;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getStatus() {
        return status;
    }

    public Integer getId() {
        return id;
    }
}
