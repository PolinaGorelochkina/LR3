package ru.edu.library.api;

import tools.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import tools.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import tools.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

import java.util.List;

@JacksonXmlRootElement(localName = "books")
public class BooksDto {
    @JacksonXmlProperty(isAttribute = true)
    private String href;
    @JacksonXmlElementWrapper(useWrapping = false)
    @JacksonXmlProperty(localName = "book")
    private List<BookDto> books;
    public BooksDto() { }
    public BooksDto(String href, List<BookDto> books) { this.href = href; this.books = books; }
    public String getHref() { return href; }
    public List<BookDto> getBooks() { return books; }
}
