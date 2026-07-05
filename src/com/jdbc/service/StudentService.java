package com.jdbc.service;

import java.time.LocalDate;
import java.util.List;

import com.jdbc.dto.StudentDTO;
import com.jdbc.exception.DuplicateStudentException;
import com.jdbc.exception.StudentNotFoundException;

public interface StudentService {

    void addStudent(StudentDTO student) throws DuplicateStudentException;

    StudentDTO getStudentById(int id) throws StudentNotFoundException;

    void updateCourseDetails(int id, int courseId, String courseName, String courseType, String grade)
            throws StudentNotFoundException;

    void deleteStudent(int id) throws StudentNotFoundException;

    List<StudentDTO> getAllStudents();

    StudentDTO getStudentByEmailAndEnrollmentDate(String emailId, LocalDate enrollmentDate)
            throws StudentNotFoundException;
}