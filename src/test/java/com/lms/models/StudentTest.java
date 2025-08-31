package com.lms.models;

import org.junit.*;
import static org.junit.Assert.*;

public class StudentTest {
    private Student student;

    @Before
    public void setUp() {
        student = new Student("STU001", "John Doe", "john@email.com", "Computer Science");
    }

    @Test
    public void testConstructor_ValidData_CreatesStudent() {
        assertEquals("STU001", student.getUserId());
        assertEquals("John Doe", student.getName());
        assertEquals("john@email.com", student.getEmail());
        assertEquals("Computer Science", student.getMajor());
    }

    @Test
    public void testGetUserType_ReturnsStudent() {
        assertEquals("Student", student.getUserType());
    }

    @Test
    public void testGetDisplayInfo_ReturnsFormattedString() {
        String displayInfo = student.getDisplayInfo();
        assertTrue(displayInfo.contains("STU001"));
        assertTrue(displayInfo.contains("John Doe"));
        assertTrue(displayInfo.contains("Computer Science"));
    }

    @Test
    public void testSetters_UpdateValues() {
        student.setName("Jane Doe");
        student.setEmail("jane@email.com");
        student.setMajor("Mathematics");

        assertEquals("Jane Doe", student.getName());
        assertEquals("jane@email.com", student.getEmail());
        assertEquals("Mathematics", student.getMajor());
    }

    @Test
    public void testEquals_SameId_ReturnsTrue() {
        Student anotherStudent = new Student("STU001", "Different Name", "different@email.com", "Physics");
        assertTrue(student.equals(anotherStudent));
    }

    @Test
    public void testEquals_DifferentId_ReturnsFalse() {
        Student anotherStudent = new Student("STU002", "John Doe", "john@email.com", "Computer Science");
        assertFalse(student.equals(anotherStudent));
    }
}