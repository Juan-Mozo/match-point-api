package com.juanimozo.match_point_api.controllers;

import java.time.Instant;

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
import com.juanimozo.match_point_api.domain.MatchEntity;
import com.juanimozo.match_point_api.domain.UserEntity;

import tools.jackson.databind.ObjectMapper;

@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@AutoConfigureMockMvc
public class MatchControllerIntegrationTest {

    private MockMvc mockMvc;

    private ObjectMapper objectMapper;

    @Autowired
    public MatchControllerIntegrationTest(MockMvc mockMvc) {
        this.mockMvc = mockMvc;
        this.objectMapper = new ObjectMapper();
    }

    @Test
    public void testThatCreatesMatchSuccessfullyReturnsHttp201Created() throws Exception {
        UserEntity targetUser = TestDataUtil.createTestUser("target-user", "target.user@example.com", "hash-1");
        MatchEntity firstMatch = TestDataUtil.createTestMatch(targetUser, Instant.parse("2023-06-03T10:00:00Z"), 1800, 1);
        String userJson = objectMapper.writeValueAsString(targetUser);
        String matchJson = objectMapper.writeValueAsString(firstMatch);
    }
    
}
