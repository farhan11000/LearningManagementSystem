package com.lms.services;

import com.lms.dao.CourseDAO;
import com.lms.models.Course;
import com.lms.exceptions.*;
import com.lms.utils.ValidationUtils;
import java.util.List;

public class CourseService {
    private CourseDAO courseDAO;

    public CourseService() {
        this.courseDAO = new CourseDAO();
    }

    public void addCourse(Course course) throws DuplicateUserException, InvalidInputException {
        validateCourseInput(course);
        courseDAO.create(course);
    }

    public Course getCourse(String courseId) throws CourseNotFoundException, InvalidInputException {
        if (!ValidationUtils.isValidId(courseId)) {
            throw new InvalidInputException("Invalid course ID format");
        }
        return courseDAO.read(courseId);
    }

    public List<Course> getAllCourses() {
        return courseDAO.readAll();
    }

    public void updateCourse(String courseId, String name, String description, int credits) 
           throws CourseNotFoundException, InvalidInputException {
        if (!ValidationUtils.isValidId(courseId)) {
            throw new InvalidInputException("Invalid course ID format");
        }
        if (!ValidationUtils.isValidName(name)) {
            throw new InvalidInputException("Invalid course name format");
        }
        if (credits <= 0) {
            throw new InvalidInputException("Credits must be positive");
        }
        courseDAO.update(courseId, name, description, credits);
    }

    public void deleteCourse(String courseId) throws CourseNotFoundException, InvalidInputException {
        if (!ValidationUtils.isValidId(courseId)) {
            throw new InvalidInputException("Invalid course ID format");
        }
        courseDAO.delete(courseId);
    }

    public boolean courseExists(String courseId) {
        return courseDAO.exists(courseId);
    }

    private void validateCourseInput(Course course) throws InvalidInputException {
        if (!ValidationUtils.isValidId(course.getCourseId())) {
            throw new InvalidInputException("Invalid course ID format");
        }
        if (!ValidationUtils.isValidName(course.getCourseName())) {
            throw new InvalidInputException("Invalid course name format");
        }
        if (course.getCredits() <= 0) {
            throw new InvalidInputException("Credits must be positive");
        }
    }
}