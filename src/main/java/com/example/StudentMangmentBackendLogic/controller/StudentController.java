package com.example.StudentMangmentBackendLogic.controller;

import com.example.StudentMangmentBackendLogic.dto.StudentDto;
import com.example.StudentMangmentBackendLogic.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.data.domain.*;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService ss;

    public StudentController(StudentService ss) {
        this.ss = ss;
    }

    @PostMapping
    public StudentDto createStudent(@Valid @RequestBody StudentDto s) {
        return ss.saveStudent(s);
    }

    @PutMapping("/{id}")
    public StudentDto updateStudentC(@PathVariable int id,
                                     @Valid @RequestBody StudentDto s) {
        return ss.updateStudent(id, s);
    }

    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable int id) {
        ss.deleteStudent(id);
    }

    @GetMapping("/{id}")
    public StudentDto getStudentById(@PathVariable int id) {
        return ss.getStudentById(id);
    }

    @GetMapping
    public Page<StudentDto> getAllStudent(
            @PageableDefault(size = 5, sort = "id") Pageable pageable) {
        return ss.getAllStudents(pageable);
    }
}
