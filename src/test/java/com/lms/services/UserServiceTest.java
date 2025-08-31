package com.lms.services;

import com.lms.models.*;
import com.lms.exceptions.*;
import org.junit.*;
import static org.junit.Assert.*;
import java.util.List;

public class UserServiceTest {
    private UserService userService;
    private Student testStudent;
    private Instructor testInstructor;

    @Before
    public void setUp() {
        userService = new UserService();
        testStudent = new Student("STU001", "John Doe", "john@email.com", "Computer Science");
        testInstructor = new Instructor("INS001", "Jane Smith", "jane@email.com", "IT");
    }

    @Test
    public void testAddUser_ValidStudent_Success() throws Exception {
        userService.addUser(testStudent);
        assertTrue(userService.userExists("STU001"));
    }

    @Test
    public void testAddUser_ValidInstructor_Success() throws Exception {
        userService.addUser(testInstructor);
        assertTrue(userService.userExists("INS001"));
    }

    @Test(expected = DuplicateUserException.class)
    public void testAddUser_DuplicateId_ThrowsException() throws Exception {
        userService.addUser(testStudent);
        userService.addUser(testStudent); // Should throw exception
    }

    @Test(expected = InvalidInputException.class)
    public void testAddUser_InvalidEmail_ThrowsException() throws Exception {
        Student invalidStudent = new Student("STU002", "Bob", "invalid-email", "Math");
        userService.addUser(invalidStudent);
    }

    @Test
    public void testGetUser_ExistingUser_ReturnsUser() throws Exception {
        userService.addUser(testStudent);
        User retrievedUser = userService.getUser("STU001");
        assertEquals("John Doe", retrievedUser.getName());
    }

    @Test(expected = UserNotFoundException.class)
    public void testGetUser_NonExistentUser_ThrowsException() throws Exception {
        userService.getUser("NONEXISTENT");
    }

    @Test
    public void testGetAllUsers_MultipleUsers_ReturnsAll() throws Exception {
        userService.addUser(testStudent);
        userService.addUser(testInstructor);
        
        List<User> users = userService.getAllUsers();
        assertEquals(2, users.size());
    }

    @Test
    public void testUpdateUser_ValidData_Success() throws Exception {
        userService.addUser(testStudent);
        userService.updateUser("STU001", "John Updated", "john.updated@email.com");
        
        User updatedUser = userService.getUser("STU001");
        assertEquals("John Updated", updatedUser.getName());
        assertEquals("john.updated@email.com", updatedUser.getEmail());
    }

    @Test
    public void testDeleteUser_ExistingUser_Success() throws Exception {
        userService.addUser(testStudent);
        assertTrue(userService.userExists("STU001"));
        
        userService.deleteUser("STU001");
        assertFalse(userService.userExists("STU001"));
    }

    @Test(expected = UserNotFoundException.class)
    public void testDeleteUser_NonExistentUser_ThrowsException() throws Exception {
        userService.deleteUser("NONEXISTENT");
    }
}