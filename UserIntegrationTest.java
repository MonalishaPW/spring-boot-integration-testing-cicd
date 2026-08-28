package com.yuvatech.cicd;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.yuvatech.cicd.dto.UserDTO;
import com.yuvatech.cicd.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@Transactional
public class UserIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        userRepository.deleteAll();
    }

    @Test
    @DisplayName("Integration Test: Should successfully register a new user and persist to database")
    void testCreateUserIntegration() throws Exception {
        UserDTO dto = UserDTO.builder()
                .name("Monalisha")
                .email("monalisha@example.com")
                .role("ADMIN")
                .build();

        mockMvc.perform(post("/api/v1/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.name").value("Monalisha"))
                .andExpect(jsonPath("$.email").value("monalisha@example.com"));

        assertThat(userRepository.findByEmail("monalisha@example.com")).isPresent();
    }

    @Test
    @DisplayName("Integration Test: Should return 400 Bad Request when validation fails")
    void testCreateUserValidationError() throws Exception {
        UserDTO invalidDto = UserDTO.builder().name("").email("invalid-email").build();

        mockMvc.perform(post("/api/v1/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(invalidDto)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.name").exists())
                .andExpect(jsonPath("$.email").exists());
    }

    @Test
    @DisplayName("Integration Test: Should return 409 Conflict when duplicate email is registered")
    void testDuplicateEmailConflict() throws Exception {
        UserDTO dto = UserDTO.builder().name("User 1").email("duplicate@example.com").role("USER").build();

        // 1st request succeeds
        mockMvc.perform(post("/api/v1/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated());

        // 2nd request with same email must fail with Conflict (409)
        mockMvc.perform(post("/api/v1/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.error").value("Conflict / Bad Request"));
    }
}
