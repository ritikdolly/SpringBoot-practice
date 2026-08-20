package com.example.demo.repository;

import com.example.demo.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepo extends JpaRepository<Student, Integer> { @Override
    Optional<Student> findById(Integer integer);

    @Query("SELECT s FROM Student s WHERE s.name = :name")
    Optional<Student> findByName(@Param("name") String name);

    List<Student> findAll();
}
