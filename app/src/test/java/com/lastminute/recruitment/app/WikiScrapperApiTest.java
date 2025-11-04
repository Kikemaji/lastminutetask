package com.lastminute.recruitment.app;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ActiveProfiles("html")
@SpringBootTest
@AutoConfigureMockMvc
class WikiScrapperApiTest {

    @Autowired
    MockMvc mockMvc;

    @Test
    void shouldReturn404WhenPageNotFound() throws Exception {
        mockMvc.perform(post("/wiki/scrap")
                        .content("\"http://invalid.page\"")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldReturn200WhenPageIsScrappedSuccessfully() throws Exception {
        mockMvc.perform(post("/wiki/scrap")
                        .content("\"http://wikiscrapper.test/site1\"")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Finished scrapping -> \"http://wikiscrapper.test/site1\"")));
    }
}