package com.example.Junit.Testing.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
public class Student {

    @Id
    private int id;
    private String name;
    private String dept;

    public Student(int id , String name , String dept) {
        this.id = id;
        this.name = name;
        this.dept = dept;
    }
    public Student(){
        System.out.println("Student Created");
    }
}
