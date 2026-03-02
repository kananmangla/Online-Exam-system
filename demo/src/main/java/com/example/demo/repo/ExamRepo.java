package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.model.Exam;

public interface ExamRepo extends JpaRepository<Exam,Integer> {
    
}
