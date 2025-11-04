package com.lastminute.recruitment.domain;

import com.lastminute.recruitment.domain.error.WikiPageNotFound;

public interface WikiClient {

    WikiPage getPage(String page) throws WikiPageNotFound;
}
