package com.lms.dao;

import com.lms.models.Course;
import com.lms.exceptions.*;
import java.util.*;

public class CourseDAO {
    private Map<String, Course> courses;

    public CourseDAO() {
        this.courses = new HashMap<>();
    }

    public void create(Course course) throws DuplicateUserException {
        if (courses.containsKey(course.getCourseId())) {
            throw new DuplicateUserException("Course with ID " + course.getCourseId() + " already exists");
        }
        courses.put(course.getCourseId(), course);
    }

    public Course read(String courseId) throws CourseNotFoundException {
        Course course = courses.get(courseId);
        if (course == null) {
            throw new CourseNotFoundException("Course with ID " + courseId + " not found");
        }
        return course;
    }

    public List<Course> readAll() {
        return new ArrayList<>(courses.values());
    }

    public void update(String courseId, String name, String description, int credits) 
           throws CourseNotFoundException {
        Course course = read(courseId);
        course.setCourseName(name);
        course.setDescription(description);
        course.setCredits(credits);
    }

    public void delete(String courseId) throws CourseNotFoundException {
        if (!courses.containsKey(courseId)) {
            throw new CourseNotFoundException("Course with ID " + courseId + " not found");
        }
        courses.remove(courseId);
    }

    public boolean exists(String courseId) {
        return courses.containsKey(courseId);
    }
}