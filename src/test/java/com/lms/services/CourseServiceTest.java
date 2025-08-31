package com.lms.services;

import com.lms.models.Course;
import com.lms.exceptions.*;
import org.junit.*;
import static org.junit.Assert.*;
import java.util.List;

public class CourseServiceTest {
    private CourseService courseService;
    private Course testCourse;

    @Before
    public void setUp() {
        courseService = new CourseService();
        testCourse = new Course("CS101", "Introduction to Programming", "Basic programming concepts", 3);
    }

    @Test
    public void testAddCourse_ValidCourse_Success() throws Exception {
        courseService.addCourse(testCourse);
        assertTrue(courseService.courseExists("CS101"));
    }

    @Test(expected = DuplicateUserException.class)
    public void testAddCourse_DuplicateId_ThrowsException() throws Exception {
        courseService.addCourse(testCourse);
        courseService.addCourse(testCourse); // Should throw exception
    }

    @Test(expected = InvalidInputException.class)
    public void testAddCourse_InvalidCredits_ThrowsException() throws Exception {
        Course invalidCourse = new Course("CS102", "Advanced Programming", "Advanced concepts", -1);
        courseService.addCourse(invalidCourse);
    }

    @Test
    public void testGetCourse_ExistingCourse_ReturnsCourse() throws Exception {
        courseService.addCourse(testCourse);
        Course retrievedCourse = courseService.getCourse("CS101");
        assertEquals("Introduction to Programming", retrievedCourse.getCourseName());
    }

    @Test(expected = CourseNotFoundException.class)
    public void testGetCourse_NonExistentCourse_ThrowsException() throws Exception {
        courseService.getCourse("NONEXISTENT");
    }

    @Test
    public void testGetAllCourses_MultipleCourses_ReturnsAll() throws Exception {
        courseService.addCourse(testCourse);
        Course course2 = new Course("CS102", "Data Structures", "Data structures and algorithms", 4);
        courseService.addCourse(course2);
        
        List<Course> courses = courseService.getAllCourses();
        assertEquals(2, courses.size());
    }

    @Test
    public void testUpdateCourse_ValidData_Success() throws Exception {
        courseService.addCourse(testCourse);
        courseService.updateCourse("CS101", "Updated Programming", "Updated description", 4);
        
        Course updatedCourse = courseService.getCourse("CS101");
        assertEquals("Updated Programming", updatedCourse.getCourseName());
        assertEquals(4, updatedCourse.getCredits());
    }

    @Test
    public void testDeleteCourse_ExistingCourse_Success() throws Exception {
        courseService.addCourse(testCourse);
        assertTrue(courseService.courseExists("CS101"));
        
        courseService.deleteCourse("CS101");
        assertFalse(courseService.courseExists("CS101"));
    }
}