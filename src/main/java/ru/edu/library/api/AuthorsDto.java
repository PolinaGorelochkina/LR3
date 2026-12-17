package ru.edu.library.api;

import tools.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import tools.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import tools.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

import java.util.List;

@JacksonXmlRootElement(localName = "authors")
public class AuthorsDto {
    @JacksonXmlProperty(isAttribute = true)
    private String href;
    @JacksonXmlElementWrapper(useWrapping = false)
    @JacksonXmlProperty(localName = "author")
    private List<AuthorDto> authors;
    public AuthorsDto() { }
    public AuthorsDto(String href, List<AuthorDto> authors) { this.href = href; this.authors = authors; }
    public String getHref() { return href; }
    public List<AuthorDto> getAuthors() { return authors; }
}
