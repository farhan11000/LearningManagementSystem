package com.lms.dao;

import com.lms.models.Enrollment;
import java.util.*;
import java.util.stream.Collectors;

public class EnrollmentDAO {
    private Map<String, Enrollment> enrollments;
    private int enrollmentCounter;

    public EnrollmentDAO() {
        this.enrollments = new HashMap<>();
        this.enrollmentCounter = 1;
    }

    public void create(Enrollment enrollment) {
        enrollments.put(enrollment.getEnrollmentId(), enrollment);
    }

    public Enrollment read(String enrollmentId) {
        return enrollments.get(enrollmentId);
    }

    public List<Enrollment> readAll() {
        return new ArrayList<>(enrollments.values());
    }

    public List<Enrollment> findByStudentId(String studentId) {
        return enrollments.values().stream()
                .filter(e -> e.getStudentId().equals(studentId))
                .collect(Collectors.toList());
    }

    public List<Enrollment> findByCourseId(String courseId) {
        return enrollments.values().stream()
                .filter(e -> e.getCourseId().equals(courseId))
                .collect(Collectors.toList());
    }

    public void delete(String enrollmentId) {
        enrollments.remove(enrollmentId);
    }

    public void deleteByStudentAndCourse(String studentId, String courseId) {
        enrollments.entrySet().removeIf(entry -> {
            Enrollment e = entry.getValue();
            return e.getStudentId().equals(studentId) && e.getCourseId().equals(courseId);
        });
    }

    public String generateEnrollmentId() {
        return "ENR" + String.format("%04d", enrollmentCounter++);
    }

    public boolean existsByStudentAndCourse(String studentId, String courseId) {
        return enrollments.values().stream()
                .anyMatch(e -> e.getStudentId().equals(studentId) && 
                              e.getCourseId().equals(courseId));
    }
}