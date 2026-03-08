package com.example.studentmgmt.repository;

import com.example.studentmgmt.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Repository is used to give access to talk with dataBase without writing a query (or it gives the needed methods)
@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
}
