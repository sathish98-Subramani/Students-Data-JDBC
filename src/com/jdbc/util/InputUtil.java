package com.jdbc.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

import com.jdbc.dto.StudentDTO;
import com.jdbc.enums.CourseType;
import com.jdbc.enums.Gender;
import com.jdbc.enums.Grade;

public class InputUtil {

    static Scanner sc = new Scanner(System.in);

    public static StudentDTO getStudentDetails() {

        StudentDTO student = new StudentDTO();

        System.out.print("Enter Student ID : ");
        student.setId(sc.nextInt());
        sc.nextLine();

        System.out.print("Enter First Name : ");
        student.setFirstName(sc.nextLine());

        System.out.print("Enter Last Name : ");
        student.setLastName(sc.nextLine());

        System.out.print("Enter Gender (M/F) : ");
        student.setGender(Gender.valueOf(sc.nextLine().toUpperCase()));

        System.out.print("Enter City : ");
        student.setCity(sc.nextLine());

        System.out.print("Enter State : ");
        student.setState(sc.nextLine());

        System.out.print("Enter Mobile Number : ");
        student.setMobileNumber(sc.nextLine());

        System.out.print("Enter Email ID : ");
        student.setEmailId(sc.nextLine());

        System.out.print("Enter Course ID : ");
        student.setCourseId(sc.nextInt());
        sc.nextLine();

        System.out.print("Enter Course Name : ");
        student.setCourseName(sc.nextLine());

        System.out.print("Enter Enrollment Date (dd-MM-yyyy) : ");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        student.setEnrollmentDate(LocalDate.parse(sc.nextLine(), formatter));

        System.out.print("Enter Course Type (ONLINE/OFFLINE) : ");
        student.setCourseType(CourseType.valueOf(sc.nextLine().toUpperCase()));

        System.out.print("Enter Grade (A/B/C/D/E/F) : ");
        student.setGrade(Grade.valueOf(sc.nextLine().toUpperCase()));

        return student;
    }

    public static int getStudentId() {
        System.out.print("Enter Student ID : ");
        return sc.nextInt();
    }

    public static String getEmail() {
        sc.nextLine();
        System.out.print("Enter Email ID : ");
        return sc.nextLine();
    }

    public static LocalDate getEnrollmentDate() {
        System.out.print("Enter Enrollment Date (dd-MM-yyyy) : ");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        return LocalDate.parse(sc.nextLine(), formatter);
    }

    public static void updateCourse(StudentDTO student) {

        System.out.print("Enter New Course ID : ");
        student.setCourseId(sc.nextInt());
        sc.nextLine();

        System.out.print("Enter New Course Name : ");
        student.setCourseName(sc.nextLine());

        System.out.print("Enter New Course Type (ONLINE/OFFLINE) : ");
        student.setCourseType(CourseType.valueOf(sc.nextLine().toUpperCase()));

        System.out.print("Enter New Grade (A/B/C/D/E/F) : ");
        student.setGrade(Grade.valueOf(sc.nextLine().toUpperCase()));
    }
}