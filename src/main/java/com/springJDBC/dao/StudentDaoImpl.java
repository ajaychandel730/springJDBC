package com.springJDBC.dao;

import com.springJDBC.entites.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import java.util.List;

@Configuration("studentDao")
public class StudentDaoImpl implements  StudentDao{
    @Autowired
   private JdbcTemplate jdbcTemplate;

    @Override
    public int insert(Student student) {
        String query = "insert into student(name,address) values(?,?)";
        int result = jdbcTemplate.update(query, student.getName(),student.getAddress());
        return result;
    }

    @Override
    public int update(Student student) {
        String query = "update student set name = ?, address = ? where id = ?";
        int result  = jdbcTemplate.update(query, student.getName(), student.getAddress(), student.getId());
        return result;
    }

    @Override
    public Student getStudentById(int id) {
        RowMapper<Student> rowMapper = new StudentRowMapperImpl();
        String query = "SELECT * FROM Student WHERE id = ?";
        Student result = jdbcTemplate.queryForObject(query, rowMapper, id);
        return result;
    }

    @Override
    public List<Student> getAllStudent() {
        String query = "SELECT * FROM Student";
        RowMapper<Student> rowMapper = new StudentRowMapperImpl();
        return jdbcTemplate.query(query, rowMapper);
    }

    public JdbcTemplate getJdbcTemplate() {
        return jdbcTemplate;
    }

    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
}
