package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Question;
import java.util.List;


@Repository
public interface QuestionRepo extends JpaRepository<Question,Integer>{
    List<Question> findByCategory(String category);

    @Query(value = "SELECT * FROM question q WHERE q.category = ?1 ORDER BY RAND()", nativeQuery = true)
    List<Question> getRandomQuesByCategory(String category, Integer id);
}
