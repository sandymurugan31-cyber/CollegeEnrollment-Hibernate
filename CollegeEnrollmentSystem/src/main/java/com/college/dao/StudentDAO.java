package com.college.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.college.entity.Student;
import com.college.util.HibernateUtility;

public class StudentDAO {

    // Save Student
    public void saveStudent(Student student) {

        Transaction transaction = null;

        try (Session session = HibernateUtility.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            session.persist(student);

            transaction.commit();

            System.out.println("Student Added Successfully.");

        } catch (Exception e) {

            if (transaction != null)
                transaction.rollback();

            e.printStackTrace();
        }
    }

    // View Student
    public Student getStudentById(int id) {

        try (Session session = HibernateUtility.getSessionFactory().openSession()) {

            return session.get(Student.class, id);

        }
    }

    // Update Student
    public void updateStudent(Student student) {

        Transaction transaction = null;

        try (Session session = HibernateUtility.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            session.merge(student);

            transaction.commit();

            System.out.println("Student Updated Successfully.");

        } catch (Exception e) {

            if (transaction != null)
                transaction.rollback();

            e.printStackTrace();
        }
    }

    // Delete Student
    public void deleteStudent(int id) {

        Transaction transaction = null;

        try (Session session = HibernateUtility.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            Student student = session.get(Student.class, id);

            if (student != null) {

                session.remove(student);

                System.out.println("Student Deleted Successfully.");

            } else {

                System.out.println("Student Not Found.");

            }

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null)
                transaction.rollback();

            e.printStackTrace();
        }
    }

    // View All Students
    public List<Student> getAllStudents() {

        try (Session session = HibernateUtility.getSessionFactory().openSession()) {

            return session.createQuery("from Student", Student.class).list();

        }

    }

}