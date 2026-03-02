package com.example.demo.controller;

import com.example.demo.service.ExamService;
import com.example.demo.model.Response;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import com.example.demo.model.ExamWrapper;

@RestController
@RequestMapping("/exam")
public class ExamController {
    @Autowired
    ExamService examService;

    @PostMapping("/create")
    public ResponseEntity<String> createExam(@RequestParam String category,@RequestParam int numQ,@RequestParam String title){
        return examService.createExam(category,numQ,title);

    }

    @GetMapping("/get/{id}")
    public ResponseEntity<List<ExamWrapper>> getExamQuestions(@PathVariable Integer id){
        return examService.getExamQuestions(id);
    }

      @PostMapping("/submit/{id}")
    public ResponseEntity<Integer> submitExam(@PathVariable Integer id, @RequestBody List<Response> response){
        return examService.calculateResult(id,response);
        
    }
}
