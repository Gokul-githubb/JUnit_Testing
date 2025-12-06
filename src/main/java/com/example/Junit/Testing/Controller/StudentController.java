package com.example.Junit.Testing.Controller;

import com.example.Junit.Testing.Model.Student;
import com.example.Junit.Testing.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    StudentService stdservice;

    @GetMapping("/check")
    public String print(){
        return "Hello";
    }

    @GetMapping("student/list")
    public List<Student> getStudent(){
        return stdservice.getStudent();
    }

    @GetMapping("student/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable("id") int id){
        Student student=stdservice.getStudentBy(id);
        if(student==null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        else{
            return new ResponseEntity<>(student,HttpStatus.OK);
        }
    }

    @PostMapping("student/add")
    public ResponseEntity<String> addStudent(@RequestBody Student student){
        stdservice.addStudent(student);
        return new ResponseEntity<>("Record added", HttpStatus.CREATED);
    }

    @PutMapping("student/update")
    public ResponseEntity<String> updateStudent(@RequestBody Student student){
        stdservice.updateStudent(student);
        return new ResponseEntity<>("Record Updated",HttpStatus.OK);
    }

    @DeleteMapping("student/{id}")
    public String deleteStudentById(@PathVariable("id") int id){
        stdservice.deleteStudentById(id);
        return "Record Deleted";
    }

    @DeleteMapping("student/clear")
    public String deleteAllStudents(){
        stdservice.deleteAllStudents();
        return "Deleted all records";
    }

    @GetMapping("student/dept/{dept}")
    public List<Student> getStudentsByDept(@PathVariable("dept") String dept){
        return stdservice.getStudentsByDept(dept);
    }




}
