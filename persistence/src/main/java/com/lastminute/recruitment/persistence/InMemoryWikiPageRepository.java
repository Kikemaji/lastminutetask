package com.lastminute.recruitment.persistence;

import com.lastminute.recruitment.domain.WikiPage;
import com.lastminute.recruitment.domain.WikiPageRepository;

public class InMemoryWikiPageRepository implements WikiPageRepository {
    public void save(WikiPage wikiPage) {
        System.out.println("Saving wiki page with title ["+ wikiPage.getTitle() + "]");
    }
}
