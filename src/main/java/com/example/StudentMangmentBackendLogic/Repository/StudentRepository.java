package com.example.StudentMangmentBackendLogic.Repository;

import com.example.StudentMangmentBackendLogic.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Integer> {

}
