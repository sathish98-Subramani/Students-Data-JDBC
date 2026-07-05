package com.jdbc.service.impl;

import java.time.LocalDate;
import java.util.List;

import com.jdbc.dto.StudentDTO;
import com.jdbc.exception.DuplicateStudentException;
import com.jdbc.exception.StudentNotFoundException;
import com.jdbc.repository.StudentRepository;
import com.jdbc.repository.impl.StudentRepositoryImpl;
import com.jdbc.service.StudentService;

public class StudentServiceImpl implements StudentService {

    StudentRepository repository = new StudentRepositoryImpl();

    @Override
    public void addStudent(StudentDTO student) throws DuplicateStudentException {
        repository.addStudent(student);
    }

    @Override
    public StudentDTO getStudentById(int id) throws StudentNotFoundException {
        return repository.getStudentById(id);
    }

    @Override
    public void updateCourseDetails(int id, int courseId, String courseName, String courseType, String grade)
            throws StudentNotFoundException {
        repository.updateCourseDetails(id, courseId, courseName, courseType, grade);
    }

    @Override
    public void deleteStudent(int id) throws StudentNotFoundException {
        repository.deleteStudent(id);
    }

    @Override
    public List<StudentDTO> getAllStudents() {
        return repository.getAllStudents();
    }

    @Override
    public StudentDTO getStudentByEmailAndEnrollmentDate(String emailId, LocalDate enrollmentDate)
            throws StudentNotFoundException {
        return repository.getStudentByEmailAndEnrollmentDate(emailId, enrollmentDate);
    }
}