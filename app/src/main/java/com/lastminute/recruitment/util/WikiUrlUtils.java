package com.lastminute.recruitment.util;
public class WikiUrlUtils {

    private WikiUrlUtils(){}
    /**
     * Extracts the last path segment from a full wiki URL.
     * Example: "http://wikiscrapper.test/site1" -> "site1"
     */
    public static String extractPageName(String url) {
        if (url == null || url.isBlank()) {
            return "";
        }

        int lastSlash = url.lastIndexOf('/');
        if (lastSlash == -1 || lastSlash == url.length() - 1) {
            return url.trim(); // return as-is if format isn't standard
        }

        return url.substring(lastSlash + 1).trim();
    }
}

