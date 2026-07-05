package com.jdbc.dto;

import java.time.LocalDate;

import com.jdbc.enums.CourseType;
import com.jdbc.enums.Gender;
import com.jdbc.enums.Grade;

public class StudentDTO {

    private int id;
    private String firstName;
    private String lastName;
    private Gender gender;
    private String city;
    private String state;
    private String mobileNumber;
    private String emailId;
    private int courseId;
    private String courseName;
    private LocalDate enrollmentDate;
    private CourseType courseType;
    private Grade grade;

    public StudentDTO() {

    }

    public StudentDTO(int sid, String fName, String lName, Gender gen,
                      String cty, String st, String mobile,
                      String email, int cid, String cName,
                      LocalDate enrollDate, CourseType cType,
                      Grade grd) {

        id = sid;
        firstName = fName;
        lastName = lName;
        gender = gen;
        city = cty;
        state = st;
        mobileNumber = mobile;
        emailId = email;
        courseId = cid;
        courseName = cName;
        enrollmentDate = enrollDate;
        courseType = cType;
        grade = grd;
    }

    public int getId() {
        return id;
    }

    public void setId(int sid) {
        id = sid;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String fName) {
        firstName = fName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lName) {
        lastName = lName;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gen) {
        gender = gen;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String cty) {
        city = cty;
    }

    public String getState() {
        return state;
    }

    public void setState(String st) {
        state = st;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobile) {
        mobileNumber = mobile;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String email) {
        emailId = email;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int cid) {
        courseId = cid;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String cName) {
        courseName = cName;
    }

    public LocalDate getEnrollmentDate() {
        return enrollmentDate;
    }

    public void setEnrollmentDate(LocalDate enrollDate) {
        enrollmentDate = enrollDate;
    }

    public CourseType getCourseType() {
        return courseType;
    }

    public void setCourseType(CourseType cType) {
        courseType = cType;
    }

    public Grade getGrade() {
        return grade;
    }

    public void setGrade(Grade grd) {
        grade = grd;
    }

    @Override
    public String toString() {
        return "StudentDTO [id=" + id + ", firstName=" + firstName + ", lastName=" + lastName + ", gender=" + gender + ", city=" + city + ", state=" + state + ", mobileNumber=" + mobileNumber + ", emailId=" + emailId + ", courseId=" + courseId + ", courseName=" + courseName + ", enrollmentDate=" + enrollmentDate + ", courseType=" + courseType + ", grade=" + grade + "]";
    }
}