package com.lastminute.recruitment;

import com.lastminute.recruitment.client.HtmlWikiClient;
import com.lastminute.recruitment.client.JsonWikiClient;
import com.lastminute.recruitment.domain.PageNameExtractor;
import com.lastminute.recruitment.domain.WikiClient;
import com.lastminute.recruitment.domain.WikiScrapper;
import com.lastminute.recruitment.persistence.InMemoryWikiPageRepository;
import com.lastminute.recruitment.util.WikiPageNameExtractor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
public class WikiScrapperConfiguration {

    @Bean
    @Profile("json")
    public WikiClient jsonWikiReader() {
        return new JsonWikiClient();
    }

    @Bean
    @Profile("html")
    public WikiClient htmlWikiReader() {
        return new HtmlWikiClient();
    }

    @Bean
    public PageNameExtractor pageNameExtractor() {
        return new WikiPageNameExtractor();
    }

    @Bean
    public InMemoryWikiPageRepository wikiPageRepository() {
        return new InMemoryWikiPageRepository();
    }

    @Bean
    public WikiScrapper wikiScrapper(WikiClient wikiClient, InMemoryWikiPageRepository wikiRepository, PageNameExtractor pageNameExtractor) {
        return new WikiScrapper(wikiClient, wikiRepository, pageNameExtractor);
    }
}
