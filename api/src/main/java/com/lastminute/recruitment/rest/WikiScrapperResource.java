package com.lastminute.recruitment.rest;

import com.lastminute.recruitment.domain.WikiScrapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/wiki")
@RestController
public class WikiScrapperResource {

    private WikiScrapper wikiScrapper;

    public WikiScrapperResource(WikiScrapper wikiScrapper){
        this.wikiScrapper = wikiScrapper;
    }
    @PostMapping(value = "/scrap")
    public ResponseEntity<String> scrapWikipedia(@RequestBody String link) {
        String sanitizedLink = ApiUrlUtils.sanitize(link);
        wikiScrapper.read(sanitizedLink);
        return ResponseEntity.ok("Finished scrapping -> " + link);
    }
}
