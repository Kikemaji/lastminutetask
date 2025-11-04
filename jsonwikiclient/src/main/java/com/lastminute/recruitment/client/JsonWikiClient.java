package com.lastminute.recruitment.client;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.lastminute.recruitment.domain.WikiClient;
import com.lastminute.recruitment.domain.WikiPage;
import com.lastminute.recruitment.domain.error.WikiPageNotFound;
import com.lastminute.recruitment.domain.error.WikiScrapperException;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class JsonWikiClient implements WikiClient {
    // this should have a method that returns a Json representation of a Wikipedia page
    private final ObjectMapper objectMapper = new ObjectMapper();
    @Override
    public WikiPage getPage(String pageName) {
        InputStream is = getClass().getResourceAsStream("/wikiscrapper/" + pageName + ".json");

        if (is == null) {
            throw new WikiPageNotFound();
        }

        try (is) {
            String jsonContent = new String(is.readAllBytes(), StandardCharsets.UTF_8);
            WikiPageDTO dto = objectMapper.readValue(jsonContent, WikiPageDTO.class);
            //Improvement: add a WikiPageMapper (fromDTO)
            return new WikiPage(dto.getTitle(),dto.getContent(),dto.getSelfLink(),dto.getLinks());
        } catch (IOException e) {
            throw new WikiScrapperException("Failed to read JSON page: " + pageName, e);
        }
    }

}
