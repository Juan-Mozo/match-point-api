package com.juanimozo.match_point_api.controllers;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import com.juanimozo.match_point_api.TestDataUtil;
import com.juanimozo.match_point_api.domain.UserEntity;

import tools.jackson.databind.ObjectMapper;

@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@AutoConfigureMockMvc
public class UserControllerIntegrationTest {

    private MockMvc mockMvc;

    private ObjectMapper objectMapper;

    @Autowired
    public UserControllerIntegrationTest(MockMvc mockMvc) {
        this.mockMvc = mockMvc;
        this.objectMapper = new ObjectMapper();
    }

    @Test
    public void testThatCreatesUserSuccessfullyReturnsHttp201Created() throws Exception {
        UserEntity targetUser = TestDataUtil.createTestUser("target-user", "target.user@example.com", "hash-1");
        String userJson = objectMapper.writeValueAsString(targetUser);

        mockMvc.perform(
            MockMvcRequestBuilders
                .post("/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(userJson)
        ).andExpect(
            MockMvcResultMatchers.status().isCreated()
        );
    }

    @Test
    public void testThatCreatesUserSuccessfullyReturnsSavedUser() throws Exception {
        UserEntity targetUser = TestDataUtil.createTestUser("target-user", "target.user@example.com", "hash-1");
        String userJson = objectMapper.writeValueAsString(targetUser);

        mockMvc.perform(
            MockMvcRequestBuilders
                .post("/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(userJson)
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.id").isNumber()
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.username").isString()
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.email").isString()
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.passwordHash").isString()
        );
    }
    
}
