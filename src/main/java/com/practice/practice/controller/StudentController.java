package com.practice.practice.controller;

import com.practice.practice.payload.StudentPayload;
import com.practice.practice.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/api/students")
@RequiredArgsConstructor

public class StudentController {
    private final StudentService studentService;
    @PostMapping
    public ResponseEntity<?> createStudent(@Validated @RequestBody StudentPayload payload){
        return ResponseEntity.ok(studentService.createStudent(payload));
    }
//    @GetMapping
//    public ResponseEntity<?> getAllStudent(){
//        return ResponseEntity.ok(studentService.getAllStudents())
//    }
@GetMapping
public ResponseEntity<?> getAllStudents() {
    return ResponseEntity.ok(studentService.list());
}

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id){
        return ResponseEntity.ok(studentService.getById(id));

    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable Long id){
        studentService.deleteStudent(id);
        return ResponseEntity.ok().build();

    }
    @PutMapping("/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable Long id, @Validated @RequestBody StudentPayload payload) {
        return ResponseEntity.ok(studentService.updateStudent(id, payload));
    }
}
