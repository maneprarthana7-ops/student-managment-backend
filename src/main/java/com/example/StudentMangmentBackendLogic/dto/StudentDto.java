package com.example.StudentMangmentBackendLogic.dto;

import jakarta.validation.constraints.*;


public class StudentDto{

    @NotBlank(message = "Name cannot be empty")
    @Pattern(regexp = "^[A-Za-z ]+$", message = "Name must contain only letters")
    private String name;

    @Min(value = 1, message = "Age should be greater than 0")
    private Integer age;

    @Email(message = "Email should be vaild")
    @NotBlank(message = "Email cnnot be empty")
    private String email;

    public StudentDto(){

    }
    public StudentDto(String name, Integer age, String email) {
        this.name = name;
        this.age = age;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age){
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email){
        this.email = email;
    }
}

