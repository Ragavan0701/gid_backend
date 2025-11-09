package com.learning.Todo.DTO;

import lombok.Data;

@Data
public class SignupUserDTO {
    private String username;
    private String password;

    public String getPassword() {
        return password;
    }

    public String getUsername() {
        return username;
    }
}
