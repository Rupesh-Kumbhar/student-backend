package com.example.app.student.studentRepository;

import com.example.app.student.model.StudentModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface studentRepository extends JpaRepository<StudentModel, Long> {
    //StudentModel findById(Long id);

    //void deleteById(Long id);
}


