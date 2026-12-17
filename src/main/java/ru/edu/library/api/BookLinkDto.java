package ru.edu.library.api;

import tools.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import tools.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

@JacksonXmlRootElement(localName = "book")
public class BookLinkDto {
    @JacksonXmlProperty(isAttribute = true)
    private String href;
    private String title;
    public BookLinkDto() { }
    public BookLinkDto(String href, String title) { this.href = href; this.title = title; }
    public String getHref() { return href; }
    public String getTitle() { return title; }
}
