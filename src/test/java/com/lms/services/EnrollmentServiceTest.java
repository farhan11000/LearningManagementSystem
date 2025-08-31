package com.lms.services;

import com.lms.models.*;
import com.lms.exceptions.*;
import org.junit.*;
import static org.junit.Assert.*;
import java.util.List;

public class EnrollmentServiceTest {
    private EnrollmentService enrollmentService;
    private UserService userService;
    private CourseService courseService;
    private Student testStudent;
    private Course testCourse;

    @Before
    public void setUp() throws Exception {
        enrollmentService = new EnrollmentService();
        userService = new UserService();
        courseService = new CourseService();
        
        testStudent = new Student("STU001", "Alice Johnson", "alice@email.com", "Computer Science");
        testCourse = new Course("CS101", "Programming Basics", "Introduction to programming", 3);
        
        userService.addUser(testStudent);
        courseService.addCourse(testCourse);
    }

    @Test
    public void testEnrollStudent_ValidData_Success() throws Exception {
        enrollmentService.enrollStudent("STU001", "CS101");
        
        List<Enrollment> enrollments = enrollmentService.getStudentEnrollments("STU001");
        assertEquals(1, enrollments.size());
        assertEquals("CS101", enrollments.get(0).getCourseId());
    }

    @Test(expected = UserNotFoundException.class)
    public void testEnrollStudent_NonExistentStudent_ThrowsException() throws Exception {
        enrollmentService.enrollStudent("NONEXISTENT", "CS101");
    }

    @Test(expected = CourseNotFoundException.class)
    public void testEnrollStudent_NonExistentCourse_ThrowsException() throws Exception {
        enrollmentService.enrollStudent("STU001", "NONEXISTENT");
    }

    @Test(expected = DuplicateUserException.class)
    public void testEnrollStudent_AlreadyEnrolled_ThrowsException() throws Exception {
        enrollmentService.enrollStudent("STU001", "CS101");
        enrollmentService.enrollStudent("STU001", "CS101"); // Should throw exception
    }

    @Test
    public void testGetStudentEnrollments_ExistingStudent_ReturnsEnrollments() throws Exception {
        enrollmentService.enrollStudent("STU001", "CS101");
        
        List<Enrollment> enrollments = enrollmentService.getStudentEnrollments("STU001");
        assertFalse(enrollments.isEmpty());
        assertEquals("STU001", enrollments.get(0).getStudentId());
    }

    @Test
    public void testUnenrollStudent_EnrolledStudent_Success() throws Exception {
        enrollmentService.enrollStudent("STU001", "CS101");
        enrollmentService.unenrollStudent("STU001", "CS101");
        
        List<Enrollment> enrollments = enrollmentService.getStudentEnrollments("STU001");
        assertTrue(enrollments.isEmpty());
    }

    @Test(expected = InvalidInputException.class)
    public void testUnenrollStudent_NotEnrolled_ThrowsException() throws Exception {
        enrollmentService.unenrollStudent("STU001", "CS101");
    }
}