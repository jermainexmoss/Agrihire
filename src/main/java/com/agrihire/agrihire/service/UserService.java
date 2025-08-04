package com.agrihire.agrihire.service;

import com.agrihire.agrihire.dao.UserDAO;
import com.agrihire.agrihire.model.User;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import java.util.List;

@Stateless
public class UserService {
    @Inject
    private UserDAO userDAO;

    public void register(User user) {
        userDAO.create(user);
    }

    public User login(String username, String password) {
        User user = userDAO.findByUsername(username);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }

    public User findById(Integer id) {
        return userDAO.findById(id);
    }

    public List<User> findAll() {
        return userDAO.findAll();
    }
} 