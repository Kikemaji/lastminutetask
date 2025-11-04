package com.lastminute.recruitment.client;

import java.util.List;

public class WikiPageDTO {
    private String title;
    private String content;
    private String selfLink;
    private List<String> links;

    public WikiPageDTO() {}

    // Getters
    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public String getSelfLink() {
        return selfLink;
    }

    public List<String> getLinks() {
        return links;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setSelfLink(String selfLink) {
        this.selfLink = selfLink;
    }

    public void setLinks(List<String> links) {
        this.links = links;
    }
}