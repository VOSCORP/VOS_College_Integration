package com.vos.college_integration;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(StudentControllerV1.class)
class StudentV1ContractTest {

    @Autowired
    MockMvc mvc;

    @MockitoBean
    StudentService service;

    @Test
    void contract() throws Exception {
        when(service.get(1)).thenReturn(new Student(1, "Асан", "Алиев", "РПО-1-24К"));
        mvc.perform(get("/api/v1/students/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.studentName").value("Асан Алиев"))
                .andExpect(jsonPath("$.group").value("РПО-1-24К"))
                .andExpect(jsonPath("$.firstName").doesNotExist())
                .andExpect(header().exists("Deprecation"))
                .andExpect(header().exists("Sunset"))
                .andExpect(header().exists("Link"));
    }
}
