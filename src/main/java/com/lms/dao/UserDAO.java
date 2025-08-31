package com.lms.dao;

import com.lms.models.User;
import com.lms.exceptions.*;
import java.util.*;

public class UserDAO {
    private Map<String, User> users;

    public UserDAO() {
        this.users = new HashMap<>();
    }

    public void create(User user) throws DuplicateUserException {
        if (users.containsKey(user.getUserId())) {
            throw new DuplicateUserException("User with ID " + user.getUserId() + " already exists");
        }
        users.put(user.getUserId(), user);
    }

    public User read(String userId) throws UserNotFoundException {
        User user = users.get(userId);
        if (user == null) {
            throw new UserNotFoundException("User with ID " + userId + " not found");
        }
        return user;
    }

    public List<User> readAll() {
        return new ArrayList<>(users.values());
    }

    public void update(String userId, String name, String email) throws UserNotFoundException {
        User user = read(userId);
        user.setName(name);
        user.setEmail(email);
    }

    public void delete(String userId) throws UserNotFoundException {
        if (!users.containsKey(userId)) {
            throw new UserNotFoundException("User with ID " + userId + " not found");
        }
        users.remove(userId);
    }

    public boolean exists(String userId) {
        return users.containsKey(userId);
    }
}