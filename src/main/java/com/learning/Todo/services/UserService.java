package com.learning.Todo.services;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.learning.Todo.entity.User;
import com.learning.Todo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService implements UserServiceInterface{
    @Autowired
    UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;


    @Override
    public boolean alreadyexist(String username) {
        return userRepository.existsByUsername(username);
    }

    @Override
    public void creatUser(String username, String password) {
        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        userRepository.save(user);
    }

    @Override
    public boolean validateUser(String username, String password) {
        User user = userRepository.findByUsername(username).orElse(null);
        if (user == null) return false;
        return passwordEncoder.matches(password, user.getPassword());
    }
}
