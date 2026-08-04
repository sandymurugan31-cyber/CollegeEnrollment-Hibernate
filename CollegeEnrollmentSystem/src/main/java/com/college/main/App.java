package com.college.main;

import java.util.List;
import java.util.Scanner;

import com.college.dao.StudentDAO;
import com.college.entity.Residence;
import com.college.entity.Student;
import com.college.util.HibernateUtility;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentDAO dao = new StudentDAO();

        int choice;

        do {

            System.out.println("\n===== College Enrollment System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Student");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. View All Students");
            System.out.println("6. Exit");
            System.out.print("Enter Choice : ");

            choice = sc.nextInt();

            switch (choice) {

            case 1:

                sc.nextLine();

                System.out.print("Enter Name : ");
                String name = sc.nextLine();

                System.out.print("Enter Email : ");
                String email = sc.nextLine();

                System.out.print("Enter Course : ");
                String course = sc.nextLine();

                System.out.print("Door No : ");
                String door = sc.nextLine();

                System.out.print("Street : ");
                String street = sc.nextLine();

                System.out.print("City : ");
                String city = sc.nextLine();

                System.out.print("Pincode : ");
                String pin = sc.nextLine();

                Residence residence = new Residence(door, street, city, pin);

                Student student = new Student(name, email, course, residence);

                dao.saveStudent(student);

                break;

            case 2:

                System.out.print("Enter Student ID : ");

                int id = sc.nextInt();

                Student s = dao.getStudentById(id);

                if (s != null)

                    System.out.println(s);

                else

                    System.out.println("Student Not Found.");

                break;

            case 3:

                System.out.print("Enter Student ID : ");

                int updateId = sc.nextInt();

                Student updateStudent = dao.getStudentById(updateId);

                if (updateStudent != null) {

                    sc.nextLine();

                    System.out.print("Enter New Name : ");
                    updateStudent.setName(sc.nextLine());

                    System.out.print("Enter New Email : ");
                    updateStudent.setEmail(sc.nextLine());

                    System.out.print("Enter New Course : ");
                    updateStudent.setCourse(sc.nextLine());

                    dao.updateStudent(updateStudent);

                } else {

                    System.out.println("Student Not Found.");

                }

                break;

            case 4:

                System.out.print("Enter Student ID : ");

                int deleteId = sc.nextInt();

                dao.deleteStudent(deleteId);

                break;

            case 5:

                List<Student> list = dao.getAllStudents();

                for (Student st : list) {

                    System.out.println(st);

                }

                break;

            case 6:

                System.out.println("Thank You!");

                HibernateUtility.closeSessionFactory();

                break;

            default:

                System.out.println("Invalid Choice");

            }

        } while (choice != 6);

        sc.close();

    }

}