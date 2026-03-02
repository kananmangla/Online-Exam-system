package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demo.model.Exam;
import com.example.demo.model.ExamWrapper;
import com.example.demo.model.Question;
import com.example.demo.model.Response;
import com.example.demo.repo.ExamRepo;
import com.example.demo.repo.QuestionRepo;


@Service
public class ExamService{
    @Autowired
    ExamRepo examRepo;
    @Autowired
    QuestionRepo questionRepo;

    public ResponseEntity<String> createExam(String category,int numQ,String title){
        List<Question> question=questionRepo.getRandomQuesByCategory(category,numQ);
        Exam exam = new Exam();
        exam.setTitle(title);
        exam.setQuestions(question);
        examRepo.save(exam);
        return new ResponseEntity<>("Success",HttpStatus.OK);
    }


    public ResponseEntity<List<ExamWrapper>> getExamQuestions(Integer id){
        Optional<Exam> exam = examRepo.findById(id);
        List<Question> questionFromDB=exam.get().getQuestions();
        List<ExamWrapper> questionFromUser= new ArrayList<>();
        for(Question q:questionFromDB){
            ExamWrapper ew= new ExamWrapper(q.getId(), q.getQuestionTitle(), q.getOption1(), q.getOption2(), q.getOption3(), q.getOption4());
            questionFromUser.add(ew);
        }
        return new ResponseEntity<>(questionFromUser,HttpStatus.OK);

    }

    public ResponseEntity<Integer>calculateResult(Integer  id, List<Response> responses){
        Exam exam= examRepo.findById(id).get();
        List<Question> questions=exam.getQuestions();
        int right=0;
        int i=0;
        for(Response response:responses){
            if(response.getSelectedAnswer().equals(questions.get(i).getRightAnswer())){
                right++;
            }
            i++;
        }
        return new ResponseEntity<>(right,HttpStatus.OK);
    }
}