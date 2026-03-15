package com.example.demo.service;

import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repo;


    public List<Student> getAllStudents(){
        List<Student> res = repo.findAll();
        System.out.println("studentss+++++++"+res);
        return repo.findAll();
    }

    public  void deleteById(Integer id){
         repo.deleteById(id);
    }
}
