package com.student.studentmanagement.repository;

import com.student.studentmanagement.model.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepository {

    private final List<Student> students = new ArrayList<>();

    public Student addStudent(Student student) {
        students.add(student);
        return student;
    }

    public List<Student> getAllStudents() {
        return students;
    }

    public Student updateStudent(Long id, Student updatedStudent) {

        for (int i = 0; i < students.size(); i++) {

            if (students.get(i).getId().equals(id)) {

                students.set(i, updatedStudent);
                return updatedStudent;
            }
        }

        return null;
    }

    public void deleteStudent(Long id) {

        students.removeIf(student ->
                student.getId().equals(id));
    }
}