package com.example.Springboot1;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.lang.ScopedValue;
import java.util.List;

@Repository
public interface StudentRepo extends JpaRepository<Student,Long> {
    List<Student> findAll();

    ScopedValue<Object> findById(Long id);

    Student save(Student student);

    void deleteById(Long id);
}
