package com.springJDBC.dao;

import com.springJDBC.entites.Student;

import java.util.List;

public interface StudentDao {
    public int insert(Student student);
    public int update(Student student);
    public Student getStudentById(int id);
    public List<Student> getAllStudent();
}
