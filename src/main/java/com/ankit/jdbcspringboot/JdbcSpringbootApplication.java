package com.ankit.jdbcspringboot;

import com.ankit.jdbcspringboot.model.Student;
import com.ankit.jdbcspringboot.service.StudentService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;

@SpringBootApplication
public class JdbcSpringbootApplication {

    public static void main(String[] args) {
        ApplicationContext ctx = SpringApplication.run(JdbcSpringbootApplication.class, args);

        Student s = ctx.getBean(Student.class);
        s.setRollNo(1101);
        s.setName("Ankit");
        s.setMarks(234);

        StudentService svc = ctx.getBean(StudentService.class);
        svc.addStudent(s);

        List<Student> students = svc.getStudents();
        for (Student student: students){
            System.out.println(student.getName());
        }

    }

}
