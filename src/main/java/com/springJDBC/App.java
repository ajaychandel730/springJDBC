package com.springJDBC;

import com.springJDBC.dao.StudentDao;
import com.springJDBC.entites.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.List;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context = new AnnotationConfigApplicationContext(JdbcConfig.class);
        StudentDao studentDao = context.getBean("studentDao", StudentDao.class);
        Student st = new Student(1, "dyno", "street-88399");
        List<Student> result = studentDao.getAllStudent();
        System.out.println(result.get(0).getName());
    }
}
