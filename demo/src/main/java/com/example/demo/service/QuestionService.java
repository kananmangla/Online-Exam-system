package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.example.demo.model.Question;
import com.example.demo.repo.QuestionRepo;
import java.util.ArrayList;

@Service
public class QuestionService {

    @Autowired
    QuestionRepo questionRepo;

    public ResponseEntity<List<Question>> getAllQuestion() {
        List<Question> list = questionRepo.findAll();
        System.out.println("SIZE = " + list.size());
        return new ResponseEntity<>(list, HttpStatus.OK);
    }


    public ResponseEntity<List<Question>> getQuesByCategory(String category){
        try{
            return new ResponseEntity<>(questionRepo.findByCategory(category),HttpStatus.OK);
        }catch(Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);

    }

    public ResponseEntity<String> addQuestion(Question question){
        questionRepo.save(question);
        return new ResponseEntity<>("success",HttpStatus.OK);
    }


    public ResponseEntity<String> deleteQuestion(int id){
        questionRepo.deleteById(id);
        return new ResponseEntity<>("delete",HttpStatus.OK);
    }
}
