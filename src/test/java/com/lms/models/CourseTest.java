package com.lms.models;

import org.junit.*;
import static org.junit.Assert.*;

public class CourseTest {
    private Course course;

    @Before
    public void setUp() {
        course = new Course("CS101", "Programming Basics", "Introduction to programming", 3);
    }

    @Test
    public void testConstructor_ValidData_CreatesCourse() {
        assertEquals("CS101", course.getCourseId());
        assertEquals("Programming Basics", course.getCourseName());
        assertEquals("Introduction to programming", course.getDescription());
        assertEquals(3, course.getCredits());
    }

    @Test
    public void testGetDisplayInfo_ReturnsFormattedString() {
        String displayInfo = course.getDisplayInfo();
        assertTrue(displayInfo.contains("CS101"));
        assertTrue(displayInfo.contains("Programming Basics"));
        assertTrue(displayInfo.contains("3"));
    }

    @Test
    public void testSetters_UpdateValues() {
        course.setCourseName("Advanced Programming");
        course.setDescription("Advanced programming concepts");
        course.setCredits(4);

        assertEquals("Advanced Programming", course.getCourseName());
        assertEquals("Advanced programming concepts", course.getDescription());
        assertEquals(4, course.getCredits());
    }

    @Test
    public void testEquals_SameId_ReturnsTrue() {
        Course anotherCourse = new Course("CS101", "Different Name", "Different description", 4);
        assertTrue(course.equals(anotherCourse));
    }

    @Test
    public void testEquals_DifferentId_ReturnsFalse() {
        Course anotherCourse = new Course("CS102", "Programming Basics", "Introduction to programming", 3);
        assertFalse(course.equals(anotherCourse));
    }
}