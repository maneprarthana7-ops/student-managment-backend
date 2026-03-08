package com.example.StudentMangmentBackendLogic.service;

import com.example.StudentMangmentBackendLogic.Repository.StudentRepository;
import com.example.StudentMangmentBackendLogic.dto.StudentDto;
import com.example.StudentMangmentBackendLogic.exception.StudentNotFoundException;
import com.example.StudentMangmentBackendLogic.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public StudentDto saveStudent(StudentDto studentDto) {
        Student student = new Student();
        student.setName(studentDto.getName());
        student.setAge(studentDto.getAge());
        student.setEmail(studentDto.getEmail());

        Student savedStudent = studentRepository.save(student);

        return new StudentDto(
                savedStudent.getName(),
                savedStudent.getAge(),
                savedStudent.getEmail()
        );
    }

    public void deleteStudent(int id) {
        studentRepository.deleteById(id);
    }

    public Page<StudentDto> getAllStudents(Pageable pageable) {
        Page<Student> students = studentRepository.findAll(pageable);

        return students.map(student ->
                new StudentDto(
                        student.getName(),
                        student.getAge(),
                        student.getEmail()
                )
        );
    }

    public StudentDto getStudentById(int id) {

        Student student = studentRepository.findById(id).orElseThrow(() -> new StudentNotFoundException("Student Not Found with id " + id));

        return new StudentDto(
            student.getName(),
            student.getAge(),
            student.getEmail()
        );
    }

    public StudentDto updateStudent(Integer id, StudentDto updatedStudent) {

        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found with id " + id));

        existingStudent.setName(updatedStudent.getName());
        existingStudent.setAge(updatedStudent.getAge());
        existingStudent.setEmail(updatedStudent.getEmail());

        Student student =  studentRepository.save(existingStudent);

        return new StudentDto(
                student.getName(),
                student.getAge(),
                student.getEmail()
        );
    }
}