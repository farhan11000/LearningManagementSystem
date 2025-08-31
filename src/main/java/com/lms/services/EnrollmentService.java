package com.lms.services;

import com.lms.dao.*;
import com.lms.models.*;
import com.lms.exceptions.*;
import com.lms.utils.ValidationUtils;
import java.util.List;

public class EnrollmentService {
    private EnrollmentDAO enrollmentDAO;
    private UserService userService;
    private CourseService courseService;

    public EnrollmentService() {
        this.enrollmentDAO = new EnrollmentDAO();
        this.userService = new UserService();
        this.courseService = new CourseService();
    }

    public void enrollStudent(String studentId, String courseId) 
           throws UserNotFoundException, CourseNotFoundException, InvalidInputException, DuplicateUserException {
        validateEnrollmentInput(studentId, courseId);
        
        // Check if student exists and is actually a student
        User user = userService.getUser(studentId);
        if (!(user instanceof Student)) {
            throw new InvalidInputException("User is not a student");
        }
        
        // Check if course exists
        courseService.getCourse(courseId);
        
        // Check if already enrolled
        if (enrollmentDAO.existsByStudentAndCourse(studentId, courseId)) {
            throw new DuplicateUserException("Student is already enrolled in this course");
        }

        String enrollmentId = enrollmentDAO.generateEnrollmentId();
        Enrollment enrollment = new Enrollment(enrollmentId, studentId, courseId);
        enrollmentDAO.create(enrollment);
    }

    public List<Enrollment> getStudentEnrollments(String studentId) 
           throws UserNotFoundException, InvalidInputException {
        if (!ValidationUtils.isValidId(studentId)) {
            throw new InvalidInputException("Invalid student ID format");
        }
        
        // Verify student exists
        userService.getUser(studentId);
        
        return enrollmentDAO.findByStudentId(studentId);
    }

    public List<Enrollment> getCourseEnrollments(String courseId) 
           throws CourseNotFoundException, InvalidInputException {
        if (!ValidationUtils.isValidId(courseId)) {
            throw new InvalidInputException("Invalid course ID format");
        }
        
        // Verify course exists
        courseService.getCourse(courseId);
        
        return enrollmentDAO.findByCourseId(courseId);
    }

    public void unenrollStudent(String studentId, String courseId) 
           throws UserNotFoundException, CourseNotFoundException, InvalidInputException {
        validateEnrollmentInput(studentId, courseId);
        
        // Verify student and course exist
        userService.getUser(studentId);
        courseService.getCourse(courseId);
        
        if (!enrollmentDAO.existsByStudentAndCourse(studentId, courseId)) {
            throw new InvalidInputException("Student is not enrolled in this course");
        }

        enrollmentDAO.deleteByStudentAndCourse(studentId, courseId);
    }

    private void validateEnrollmentInput(String studentId, String courseId) throws InvalidInputException {
        if (!ValidationUtils.isValidId(studentId)) {
            throw new InvalidInputException("Invalid student ID format");
        }
        if (!ValidationUtils.isValidId(courseId)) {
            throw new InvalidInputException("Invalid course ID format");
        }
    }
}