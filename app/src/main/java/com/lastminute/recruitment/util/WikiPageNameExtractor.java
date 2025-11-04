package com.lastminute.recruitment.util;

import com.lastminute.recruitment.domain.PageNameExtractor;

public class WikiPageNameExtractor implements PageNameExtractor {
    public String extractPageName(String rawUrl) {
        return WikiUrlUtils.extractPageName(rawUrl);
    }
}