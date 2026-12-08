package com.vos.college_integration;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/api/v1/students")
public class StudentControllerV1 {

    private final StudentService service;

    public StudentControllerV1(StudentService service) {
        this.service = service;
    }

    @Operation(summary = "Get student", deprecated = true)
    @GetMapping("/{id}")
    public ResponseEntity<StudentMapper.V1> get(@PathVariable long id) {
        return ResponseEntity.ok()
                .header("Deprecation", "@1796601600")
                .header("Sunset", "Mon, 07 Jun 2027 00:00:00 GMT")
                .header("Link", "</api/v2/students/" + id + ">; rel=\"successor-version\"")
                .body(StudentMapper.v1(service.get(id)));
    }
}
