package com.lastminute.recruitment.domain;


import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

public class WikiScrapper {

    private final WikiClient wikiClient;
    private final WikiPageRepository wikiRepository;

    private final PageNameExtractor pageNameExtractor;

    public WikiScrapper(WikiClient wikiClient, WikiPageRepository wikiRepository, PageNameExtractor pageNameExtractor) {
        this.wikiClient = wikiClient;
        this.wikiRepository = wikiRepository;
        this.pageNameExtractor = pageNameExtractor;
    }

    public void read(String link) {
        // Improvement: Could add a crawler for the single responsibility principle
        // Example: wikiCrawler.crawl(link).forEach(wikiRepository::save);
        String startPageName = pageNameExtractor.extractPageName(link);

        Queue<String> pendingToVisit = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        pendingToVisit.add(startPageName);

        while(!pendingToVisit.isEmpty()){
            String currentPageName = pendingToVisit.poll();

            if(visited.contains(currentPageName)){
                continue;
            }

            visited.add(currentPageName);

            WikiPage page = wikiClient.getPage(currentPageName);

            wikiRepository.save(page);

            if (page.getLinks() != null){
                for(String nextLink : page.getLinks()){
                    String nextPageName = pageNameExtractor.extractPageName(nextLink);
                    if(!visited.contains(nextPageName)){
                        pendingToVisit.add(nextPageName);
                    }
                }
            }
        }
    }
}
