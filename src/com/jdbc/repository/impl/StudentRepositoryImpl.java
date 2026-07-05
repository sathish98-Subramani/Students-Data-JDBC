package com.jdbc.repository.impl;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.jdbc.connection.DBConnectionUtil;
import com.jdbc.dto.StudentDTO;
import com.jdbc.enums.CourseType;
import com.jdbc.enums.Gender;
import com.jdbc.enums.Grade;
import com.jdbc.exception.DuplicateStudentException;
import com.jdbc.exception.StudentNotFoundException;
import com.jdbc.repository.StudentRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class StudentRepositoryImpl implements StudentRepository {

    @Override
    public void addStudent(StudentDTO student) throws DuplicateStudentException {

        String check = "select * from student where id=?";

        String insert = "insert into student values(?,?,?,?,?,?,?,?,?,?,?,?,?)";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps1 = con.prepareStatement(check);
             PreparedStatement ps2 = con.prepareStatement(insert)) {

            ps1.setInt(1, student.getId());

            ResultSet rs = ps1.executeQuery();

            if (rs.next()) {
                throw new DuplicateStudentException("Student already exists.");
            }

            ps2.setInt(1, student.getId());
            ps2.setString(2, student.getFirstName());
            ps2.setString(3, student.getLastName());
            ps2.setString(4, student.getGender().name());
            ps2.setString(5, student.getCity());
            ps2.setString(6, student.getState());
            ps2.setString(7, student.getMobileNumber());
            ps2.setString(8, student.getEmailId());
            ps2.setInt(9, student.getCourseId());
            ps2.setString(10, student.getCourseName());
            ps2.setDate(11, Date.valueOf(student.getEnrollmentDate()));
            ps2.setString(12, student.getCourseType().name());
            ps2.setString(13, student.getGrade().name());

            int rows = ps2.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Added Successfully.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public StudentDTO getStudentById(int id) throws StudentNotFoundException {

        String sql = "select * from student where id=?";

        StudentDTO student = null;

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                student = new StudentDTO();

                student.setId(rs.getInt("id"));
                student.setFirstName(rs.getString("first_name"));
                student.setLastName(rs.getString("last_name"));
                student.setGender(Gender.valueOf(rs.getString("gender")));
                student.setCity(rs.getString("city"));
                student.setState(rs.getString("state"));
                student.setMobileNumber(rs.getString("mobile_number"));
                student.setEmailId(rs.getString("email_id"));
                student.setCourseId(rs.getInt("course_id"));
                student.setCourseName(rs.getString("course_name"));
                student.setEnrollmentDate(rs.getDate("enrollment_date").toLocalDate());
                student.setCourseType(CourseType.valueOf(rs.getString("course_type")));
                student.setGrade(Grade.valueOf(rs.getString("grade")));

            } else {

                throw new StudentNotFoundException("Student not found.");

            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return student;
    }
    @Override
    public void updateCourseDetails(int id, int courseId, String courseName, String courseType, String grade)
            throws StudentNotFoundException {

        String sql = "update student set course_id=?, course_name=?, course_type=?, grade=? where id=?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, courseId);
            ps.setString(2, courseName);
            ps.setString(3, courseType);
            ps.setString(4, grade);
            ps.setInt(5, id);

            int rows = ps.executeUpdate();

            if (rows == 0) {
                throw new StudentNotFoundException("Student not found.");
            }

            System.out.println("Course details updated successfully.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteStudent(int id) throws StudentNotFoundException {

        String sql = "delete from student where id=?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows == 0) {
                throw new StudentNotFoundException("Student not found.");
            }

            System.out.println("Student deleted successfully.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<StudentDTO> getAllStudents() {

        List<StudentDTO> list = new ArrayList<>();

        String sql = "select * from student";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                StudentDTO student = new StudentDTO();

                student.setId(rs.getInt("id"));
                student.setFirstName(rs.getString("first_name"));
                student.setLastName(rs.getString("last_name"));
                student.setGender(Gender.valueOf(rs.getString("gender")));
                student.setCity(rs.getString("city"));
                student.setState(rs.getString("state"));
                student.setMobileNumber(rs.getString("mobile_number"));
                student.setEmailId(rs.getString("email_id"));
                student.setCourseId(rs.getInt("course_id"));
                student.setCourseName(rs.getString("course_name"));
                student.setEnrollmentDate(rs.getDate("enrollment_date").toLocalDate());
                student.setCourseType(CourseType.valueOf(rs.getString("course_type")));
                student.setGrade(Grade.valueOf(rs.getString("grade")));

                list.add(student);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public StudentDTO getStudentByEmailAndEnrollmentDate(String emailId, LocalDate enrollmentDate)
            throws StudentNotFoundException {

        String sql = "select * from student where email_id=? and enrollment_date=?";

        StudentDTO student = null;

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, emailId);
            ps.setDate(2, Date.valueOf(enrollmentDate));

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                student = new StudentDTO();

                student.setId(rs.getInt("id"));
                student.setFirstName(rs.getString("first_name"));
                student.setLastName(rs.getString("last_name"));
                student.setGender(Gender.valueOf(rs.getString("gender")));
                student.setCity(rs.getString("city"));
                student.setState(rs.getString("state"));
                student.setMobileNumber(rs.getString("mobile_number"));
                student.setEmailId(rs.getString("email_id"));
                student.setCourseId(rs.getInt("course_id"));
                student.setCourseName(rs.getString("course_name"));
                student.setEnrollmentDate(rs.getDate("enrollment_date").toLocalDate());
                student.setCourseType(CourseType.valueOf(rs.getString("course_type")));
                student.setGrade(Grade.valueOf(rs.getString("grade")));

            } else {
                throw new StudentNotFoundException("Student not found.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return student;
    }
}