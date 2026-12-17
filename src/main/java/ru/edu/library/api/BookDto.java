package ru.edu.library.api;

import tools.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import tools.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

@JacksonXmlRootElement(localName = "book")
public class BookDto {
    @JacksonXmlProperty(isAttribute = true)
    private String href;
    private Long id;
    private String title;
    private Integer publishedYear;
    private AuthorDto author;
    public BookDto() { }
    public BookDto(String href, String title, Integer publishedYear, AuthorDto author) {
        this.href = href;
        this.id = href == null ? null : Long.valueOf(href.substring(href.lastIndexOf('/') + 1));
        this.title = title; this.publishedYear = publishedYear; this.author = author;
    }
    public String getHref() { return href; }
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public Integer getPublishedYear() { return publishedYear; }
    public AuthorDto getAuthor() { return author; }
}
