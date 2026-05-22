package com.praveen.experiment.springexplore.api;

import com.praveen.experiment.springexplore.entity.Student;
import com.praveen.experiment.springexplore.repo.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentC {
    @Autowired
    StudentRepository studentR;

    @PostMapping("/save")
    public void insert(@RequestBody Student student){
        studentR.save(student);
    }

    @PostMapping("/saveMultiple")
    public void insert(@RequestBody List<Student> studentList){
        for (Student student :studentList){
            studentR.save(student);
        }
    }

    @GetMapping("/getAll")
    public List<Student> getAll(){
        return studentR.findAll();
    }

}
