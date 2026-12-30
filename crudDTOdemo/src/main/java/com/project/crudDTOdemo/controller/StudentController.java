package com.project.crudDTOdemo.controller;

import com.project.crudDTOdemo.dto.CreateStudentReqDto;
import com.project.crudDTOdemo.dto.CreateStudentRespDto;
import com.project.crudDTOdemo.dto.UpdateStudentReqDto;
import com.project.crudDTOdemo.dto.UpdateStudentRespDto;
import com.project.crudDTOdemo.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
public class StudentController {
    private StudentService studentService ;

    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<CreateStudentRespDto> createStudent(
            @Valid @RequestBody CreateStudentReqDto studentReqDto){

        CreateStudentRespDto createdStudent = studentService.createStudent(studentReqDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(createdStudent);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CreateStudentRespDto> getStudent(@PathVariable Long id) {
        CreateStudentRespDto studentResp = studentService.getStudent(id);

        return ResponseEntity.ok(studentResp);
    }

    @GetMapping
    public ResponseEntity<List<CreateStudentRespDto>> getAllStudent() {
        List<CreateStudentRespDto> studentList = studentService.getAllStudent();

        return ResponseEntity.ok(studentList);
    }

    @PutMapping
    public ResponseEntity<UpdateStudentRespDto> updateStudent(@RequestParam Long id,
                                                              @RequestBody UpdateStudentReqDto studentReq) {
        UpdateStudentRespDto studentResp =
                studentService.updateStudent(id, studentReq);

        return ResponseEntity.ok(studentResp);
    }

    @DeleteMapping
    public ResponseEntity<String> deleteStudent(@RequestParam Long id) {
        studentService.deleteStudent(id);

        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/delete-soft")
    public ResponseEntity<String> deleteStudentSoftly(@RequestParam Long id) {
        studentService.deleteStudentSoftly(id);

        return ResponseEntity.noContent().build();
    }


}
