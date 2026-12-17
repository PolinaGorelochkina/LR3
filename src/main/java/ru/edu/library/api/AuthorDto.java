package ru.edu.library.api;

import tools.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import tools.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import tools.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

import java.util.ArrayList;
import java.util.List;

@JacksonXmlRootElement(localName = "author")
public class AuthorDto {
    @JacksonXmlProperty(isAttribute = true)
    private String href;
    private String name;
    @JacksonXmlProperty(isAttribute = true)
    private String booksHref;
    @JacksonXmlElementWrapper(localName = "books")
    @JacksonXmlProperty(localName = "book")
    private List<BookLinkDto> books;

    public AuthorDto() { }
    public AuthorDto(String href, String name, String booksHref, List<BookLinkDto> books) {
        this.href = href; this.name = name; this.booksHref = booksHref;
        this.books = books == null ? null : new ArrayList<>(books);
    }
    public String getHref() { return href; }
    public String getName() { return name; }
    public String getBooksHref() { return booksHref; }
    public List<BookLinkDto> getBooks() { return books; }
}

