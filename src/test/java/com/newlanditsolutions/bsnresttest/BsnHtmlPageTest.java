package com.newlanditsolutions.bsnresttest;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class BsnHtmlPageTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void htmlPageLoadsWithPayload() throws Exception {
        mockMvc.perform(get("/index.html"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("src=\"js/bsn-validator.js\"")))
                .andExpect(content().string(containsString("href=\"css/bsn-validator.css\"")));
    }

    @Test
    void htmlPageContainsBsnFormValidation() throws Exception {
        mockMvc.perform(get("/index.html"))
                .andExpect(content().string(containsString("<form")))
                .andExpect(content().string(containsString("id=\"bsnInput\"")))
                .andExpect(content().string(containsString("id=\"validateButton\"")))
                .andExpect(content().string(containsString("id=\"resultMessage\"")));
    }

}
