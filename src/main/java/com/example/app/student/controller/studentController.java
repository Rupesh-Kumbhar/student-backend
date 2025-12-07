package com.example.app.student.controller;

import com.example.app.student.model.StudentModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.app.student.service.studentService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/students")
public class studentController {

    @Autowired
    private studentService studentServ;

    @GetMapping("/")
    public String home() {
        return "Welcome to Student App!";
    }
    @GetMapping("/all")
    public List<StudentModel> getAllStudents(){
        return studentServ.getAllStudents();
    }

    @GetMapping("/{id}")
    public Optional<StudentModel> getStudentById(@PathVariable Long id){
        return studentServ.getStudentById(id);
    }

    @DeleteMapping("/deleteStudent/{id}")
    public ResponseEntity<Void> deleteStudentById(@PathVariable Long id){
        try{
            studentServ.deleteStudentById(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e){
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/addStudent")
    public ResponseEntity<StudentModel> addStudent(@RequestBody StudentModel stdModel){
        StudentModel savedStd = studentServ.addStudent(stdModel);
        return ResponseEntity.ok(savedStd);
    }
}
