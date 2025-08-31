package com.lms.services;

import com.lms.dao.UserDAO;
import com.lms.models.User;
import com.lms.exceptions.*;
import com.lms.utils.ValidationUtils;
import java.util.List;

public class UserService {
    private UserDAO userDAO;

    public UserService() {
        this.userDAO = new UserDAO();
    }

    public void addUser(User user) throws DuplicateUserException, InvalidInputException {
        validateUserInput(user);
        userDAO.create(user);
    }

    public User getUser(String userId) throws UserNotFoundException, InvalidInputException {
        if (!ValidationUtils.isValidId(userId)) {
            throw new InvalidInputException("Invalid user ID format");
        }
        return userDAO.read(userId);
    }

    public List<User> getAllUsers() {
        return userDAO.readAll();
    }

    public void updateUser(String userId, String name, String email) 
           throws UserNotFoundException, InvalidInputException {
        if (!ValidationUtils.isValidId(userId)) {
            throw new InvalidInputException("Invalid user ID format");
        }
        if (!ValidationUtils.isValidName(name)) {
            throw new InvalidInputException("Invalid name format");
        }
        if (!ValidationUtils.isValidEmail(email)) {
            throw new InvalidInputException("Invalid email format");
        }
        userDAO.update(userId, name, email);
    }

    public void deleteUser(String userId) throws UserNotFoundException, InvalidInputException {
        if (!ValidationUtils.isValidId(userId)) {
            throw new InvalidInputException("Invalid user ID format");
        }
        userDAO.delete(userId);
    }

    public boolean userExists(String userId) {
        return userDAO.exists(userId);
    }

    private void validateUserInput(User user) throws InvalidInputException {
        if (!ValidationUtils.isValidId(user.getUserId())) {
            throw new InvalidInputException("Invalid user ID format");
        }
        if (!ValidationUtils.isValidName(user.getName())) {
            throw new InvalidInputException("Invalid name format");
        }
        if (!ValidationUtils.isValidEmail(user.getEmail())) {
            throw new InvalidInputException("Invalid email format");
        }
    }
}