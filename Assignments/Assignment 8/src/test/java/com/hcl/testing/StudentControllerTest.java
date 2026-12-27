package com.hcl.testing;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testGetStudentGradeEndpoint() throws Exception {

        mockMvc.perform(get("/api/students/1/grade"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.grade")
                        .value("DISTINCTION"));
    }

    @Test
    void testStudentNotFoundEndpoint() throws Exception {

        mockMvc.perform(get("/api/students/99/grade"))
                .andExpect(status().isNotFound());
    }
}