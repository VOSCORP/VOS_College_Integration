package com.vos.college_integration;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/api/v2/students")
public class StudentControllerV2 {

    private final StudentService service;

    public StudentControllerV2(StudentService service) {
        this.service = service;
    }

    @Operation(summary = "Get student", deprecated = false)
    @GetMapping("/{id}")
    public ResponseEntity<StudentMapper.V2> get(@PathVariable long id) {
        return ResponseEntity.ok().body(StudentMapper.v2(service.get(id)));
    }
}
