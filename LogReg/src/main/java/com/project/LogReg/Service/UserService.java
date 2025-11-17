package com.project.LogReg.Service;

import com.project.LogReg.Entity.User;
import com.project.LogReg.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public User register(User user) {
        if (repo.existsByEmail(user.getEmail())) {
            throw new IllegalArgumentException("Email already in use");
        }
        user.setPassword(encoder.encode(user.getPassword()));
        return repo.save(user);
    }

    public boolean login(String email, String password) {
        Optional<User> userOpt = repo.findByEmail(email);
        if (userOpt.isEmpty()) return false;

        User user = userOpt.get();
        return encoder.matches(password, user.getPassword());
    }
}
