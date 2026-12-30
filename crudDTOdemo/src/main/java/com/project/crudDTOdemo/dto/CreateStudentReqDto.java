package com.project.crudDTOdemo.dto;

import jakarta.validation.constraints.*;

public class CreateStudentReqDto {
    @NotBlank(message = "Name can't be null/blank")
    @Size(min = 2, max = 50, message = "size must be 2 to 50 character long")
    private String name;

    @NotNull(message = "Age is Required")
    @Min(value = 18, message = "Student must be atleast 18 years old")
    private int age;

    @Email(message = "Invalid Email")
    private String email;

    @NotNull(message = "Roll no. is Required")
    private int rollNo;

    @NotBlank(message = "Subject is Required")
    private String subject;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }
}
