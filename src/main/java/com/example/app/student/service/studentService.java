package com.example.app.student.service;

import com.example.app.student.model.StudentModel;
import com.example.app.student.studentRepository.studentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class studentService {

    @Autowired
    private studentRepository stdRepo;

    public List<StudentModel> getAllStudents(){
        return stdRepo.findAll();
    }

    public Optional<StudentModel> getStudentById(Long id){
        return stdRepo.findById(id);
    }

    public void deleteStudentById(Long id){
        if(!stdRepo.existsById(id)){
            throw new RuntimeException("Student not found with id" +id);
        }
        stdRepo.deleteById(id);
    }

    public StudentModel addStudent(StudentModel stdModel){
        return stdRepo.save(stdModel);
    }

}

