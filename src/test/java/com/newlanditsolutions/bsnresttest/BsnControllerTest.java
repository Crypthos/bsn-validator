package com.newlanditsolutions.bsnresttest;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import com.newlanditsolutions.bsnresttest.models.BsnRequest;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import tools.jackson.databind.ObjectMapper;


@SpringBootTest
@AutoConfigureMockMvc
class BsnValidationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testValidBsnEndpoint() throws Exception  {
        BsnRequest request = new BsnRequest("111111110");

        mockMvc.perform(post("/api/bsn/validate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.bsn").value("111111110"))
                .andExpect(jsonPath("$.valid").value(true));

    }

    @Test
    void testInvalidBsnEndpoint() {
        BsnRequest request = new BsnRequest("123456782");
    }

    @Test
    void testNullBsnEndpoint() {
        BsnRequest request = new BsnRequest(null);
    }

    @Test
    void testBlankBsnEndpoint() {
        BsnRequest request = new BsnRequest("         ");
    }

    @Test
    void testShortBsnEndpoint() {
        BsnRequest request = new BsnRequest("12345678");
    }
}
