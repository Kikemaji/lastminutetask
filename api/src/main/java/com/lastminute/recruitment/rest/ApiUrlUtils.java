package com.lastminute.recruitment.rest;

public class ApiUrlUtils {

    private ApiUrlUtils(){}
    public static String sanitize(String link) {
        if (link != null && link.startsWith("\"") && link.endsWith("\"")) {
            link = link.substring(1, link.length() - 1);
        }
        return link;
    }
}
