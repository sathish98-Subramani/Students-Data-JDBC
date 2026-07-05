package com.jdbc.main;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import com.jdbc.dto.StudentDTO;
import com.jdbc.exception.DuplicateStudentException;
import com.jdbc.exception.StudentNotFoundException;
import com.jdbc.service.StudentService;
import com.jdbc.service.impl.StudentServiceImpl;
import com.jdbc.util.InputUtil;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentService service = new StudentServiceImpl();

        int choice;

        do {

            System.out.println("\n===== Student Enrollment & Course Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Fetch Student By ID");
            System.out.println("3. Update Course Details");
            System.out.println("4. Delete Student");
            System.out.println("5. Fetch All Students");
            System.out.println("6. Fetch Student By Email And Enrollment Date");
            System.out.println("7. Exit");
            System.out.print("Enter Your Choice : ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    try {

                        StudentDTO student = InputUtil.getStudentDetails();
                        service.addStudent(student);

                    } catch (DuplicateStudentException e) {

                        System.out.println(e.getMessage());

                    }

                    break;

                case 2:

                    try {

                        int id = InputUtil.getStudentId();
                        StudentDTO student = service.getStudentById(id);
                        System.out.println(student);

                    } catch (StudentNotFoundException e) {

                        System.out.println(e.getMessage());

                    }

                    break;

                case 3:

                    try {

                        int id = InputUtil.getStudentId();

                        StudentDTO student = new StudentDTO();

                        InputUtil.updateCourse(student);

                        service.updateCourseDetails(
                                id,
                                student.getCourseId(),
                                student.getCourseName(),
                                student.getCourseType().name(),
                                student.getGrade().name());

                    } catch (StudentNotFoundException e) {

                        System.out.println(e.getMessage());

                    }

                    break;

                case 4:

                    try {

                        int id = InputUtil.getStudentId();
                        service.deleteStudent(id);

                    } catch (StudentNotFoundException e) {

                        System.out.println(e.getMessage());

                    }

                    break;

                case 5:

                    List<StudentDTO> students = service.getAllStudents();

                    for (StudentDTO student : students) {

                        System.out.println(student);

                    }

                    break;

                case 6:

                    try {

                        String email = InputUtil.getEmail();
                        LocalDate date = InputUtil.getEnrollmentDate();

                        StudentDTO student = service.getStudentByEmailAndEnrollmentDate(email, date);

                        System.out.println(student);

                    } catch (StudentNotFoundException e) {

                        System.out.println(e.getMessage());

                    }

                    break;

                case 7:

                    System.out.println("Exiting...");
                    break;

                default:

                    System.out.println("Invalid Choice.");

            }

        } while (choice != 7);

        sc.close();

    }

}