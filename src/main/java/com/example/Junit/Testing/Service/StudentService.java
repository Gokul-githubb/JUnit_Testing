package com.example.Junit.Testing.Service;

import com.example.Junit.Testing.Model.Student;
import com.example.Junit.Testing.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    StudentRepository StdRepo;

    public List<Student> getStudent() {
        return StdRepo.findAll();
    }

    public Student getStudentBy(int id) {
        return StdRepo.findById(id).orElse(null);
    }

    public Student addStudent(Student student) {
        boolean validation=validateStudentName(student.getName());
        if(validation) {
            Student addedStudent = StdRepo.save(student);
            return addedStudent;
        }else{
            throw new RuntimeException("Invalid Student Name");
        }
    }

    public void updateStudent(Student student) {
        StdRepo.save(student);
    }

    public void deleteStudentById(int id) {
        StdRepo.deleteById(id);
    }

    public void deleteAllStudents() {
        StdRepo.deleteAll();
    }

    public List<Student> getStudentsByDept(String dept) {
        return StdRepo.findStudentsByDept(dept);
    }

    private boolean validateStudentName(String name){
        return name!=null && !name.isEmpty();
    }
}
// Ctrl+ shift +T =  Redirects to Respective test source file