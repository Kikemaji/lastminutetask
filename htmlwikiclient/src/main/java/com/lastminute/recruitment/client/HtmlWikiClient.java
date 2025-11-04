package com.lastminute.recruitment.client;

import com.lastminute.recruitment.domain.WikiClient;
import com.lastminute.recruitment.domain.WikiPage;
import com.lastminute.recruitment.domain.error.WikiPageNotFound;
import com.lastminute.recruitment.domain.error.WikiScrapperException;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class HtmlWikiClient implements WikiClient {
    // this should have a method that returns a Html representation of a Wikipedia page

    @Override
    public WikiPage getPage(String pageName) {
        InputStream is = getClass().getResourceAsStream("/wikiscrapper/" + pageName + ".html");

        if (is == null) {
            throw new WikiPageNotFound();
        }

        try (is) {
            String htmlContent = new String(is.readAllBytes(), StandardCharsets.UTF_8);
            Document doc = Jsoup.parse(htmlContent);

            Element meta = doc.selectFirst("meta[selfLink]");
            String selfLink = meta != null ? meta.attr("selfLink") : null;

            Element titleEl = doc.selectFirst("h1.title");
            String title = titleEl != null ? titleEl.text() : "";

            Element contentEl = doc.selectFirst("p.content");
            String content = contentEl != null ? contentEl.text() : "";

            List<String> links = new ArrayList<>();
            Elements linkElements = doc.select("ul.links li a");
            for (Element a : linkElements) {
                if (a != null) links.add(a.attr("href"));
            }

            return new WikiPage(title, content, selfLink, links);

        } catch (IOException e) {
            throw new WikiScrapperException("Failed to read HTML page: " + pageName, e);
        }
    }

}
