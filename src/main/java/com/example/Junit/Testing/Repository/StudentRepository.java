package com.example.Junit.Testing.Repository;

import com.example.Junit.Testing.Model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student,Integer> {
     List<Student> findStudentsByDept(String dept);
}
