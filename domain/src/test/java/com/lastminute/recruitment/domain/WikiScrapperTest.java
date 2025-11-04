package com.lastminute.recruitment.domain;

import com.lastminute.recruitment.domain.error.WikiPageNotFound;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class WikiScrapperTest {

    private WikiClient wikiClient;
    private WikiPageRepository wikiRepository;
    private PageNameExtractor pageNameExtractor;

    private WikiScrapper wikiScrapper;

    @BeforeEach
    void setUp() {
        wikiClient = mock(WikiClient.class);
        wikiRepository = mock(WikiPageRepository.class);
        pageNameExtractor = mock(PageNameExtractor.class);

        wikiScrapper = new WikiScrapper(wikiClient, wikiRepository, pageNameExtractor);
    }

    @Test
    void shouldScrapSinglePage() {
        // given
        String startUrl = "http://wikiscrapper.test/site1";
        String pageName = "site1";
        WikiPage page = new WikiPage(pageName, "Sample content", startUrl, List.of());

        when(pageNameExtractor.extractPageName(startUrl)).thenReturn(pageName);
        when(wikiClient.getPage(pageName)).thenReturn(page);

        // when
        wikiScrapper.read(startUrl);

        // then
        verify(wikiClient).getPage(pageName);
        verify(wikiRepository).save(page);
    }

    @Test
    void shouldScrapLinkedPagesWithoutRepeating() { // 1 -> 2 -> 1
        // given
        String link1 = "http://wikiscrapper.test/page1";
        String link2 = "http://wikiscrapper.test/page2";
        String name1 = "page1";
        String name2 = "page2";

        WikiPage page1 = new WikiPage(name1, "Content 1", link1, List.of(link2));
        WikiPage page2 = new WikiPage(name2, "Content 2", link2, List.of(link1)); // loop

        when(pageNameExtractor.extractPageName(link1)).thenReturn(name1);
        when(pageNameExtractor.extractPageName(link2)).thenReturn(name2);
        when(wikiClient.getPage(name1)).thenReturn(page1);
        when(wikiClient.getPage(name2)).thenReturn(page2);

        // when
        wikiScrapper.read(link1);

        // then
        verify(wikiRepository, times(1)).save(page1);
        verify(wikiRepository, times(1)).save(page2);

        verify(wikiClient, times(1)).getPage(name1);
        verify(wikiClient, times(1)).getPage(name2);
    }

    @Test
    void shouldHandleNullLinksGracefully() {
        // given
        String startUrl = "http://wikiscrapper.test/site1";
        String name = "page1";
        WikiPage page = new WikiPage(name, "Some content", startUrl, null);

        when(pageNameExtractor.extractPageName(startUrl)).thenReturn(name);
        when(wikiClient.getPage(name)).thenReturn(page);

        // when
        wikiScrapper.read(startUrl);

        // then
        verify(wikiClient).getPage(name);
        verify(wikiRepository).save(page);
        verifyNoMoreInteractions(wikiClient, wikiRepository);
    }

    @Test
    void shouldThrowWikiPageNotFoundWhenPageDoesNotExist() {
        String startUrl = "http://wikiscrapper.test/missing";
        when(pageNameExtractor.extractPageName(startUrl)).thenReturn("missing");
        when(wikiClient.getPage("missing")).thenThrow(new WikiPageNotFound());

        assertThrows(WikiPageNotFound.class, () -> wikiScrapper.read(startUrl));

        verifyNoInteractions(wikiRepository);
    }

}

