package com.vos.college_integration;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import java.net.URI;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(ApiFailure.class)
    public ProblemDetail handle(ApiFailure e) {
        return problem(e.status, e.code, e.getMessage());
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ProblemDetail invalid(Exception e) {
        return problem(400, "VALIDATION_FAILED", "Invalid ID");
    }

    @ExceptionHandler(Exception.class)
    public ProblemDetail other(Exception e) {
        return problem(500, "INTERNAL_ERROR", "Unexpected error");
    }

    private ProblemDetail problem(int status, String code, String message) {
        var p = ProblemDetail.forStatusAndDetail(HttpStatusCode.valueOf(status), message);
        p.setTitle(code);
        p.setType(URI.create("urn:vos:error:" + code.toLowerCase()));
        p.setProperty("code", code);
        return p;
    }
}
