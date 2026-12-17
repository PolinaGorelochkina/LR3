package ru.edu.library.api;

import tools.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@JacksonXmlRootElement(localName = "book")
public class BookRequest {
    @NotBlank(message = "Название книги обязательно.")
    @Size(max = 200, message = "Название не должно быть длиннее 200 символов.")
    private String title;

    @Min(value = 0, message = "Год не может быть меньше 0.")
    @Max(value = 2100, message = "Год не может быть больше 2100.")
    private Integer publishedYear;

    @NotNull(message = "Укажите идентификатор автора.")
    private Long authorId;

    public BookRequest() { }
    public String getTitle() { return title; }
    public Integer getPublishedYear() { return publishedYear; }
    public Long getAuthorId() { return authorId; }
    public void setTitle(String title) { this.title = title; }
    public void setPublishedYear(Integer publishedYear) { this.publishedYear = publishedYear; }
    public void setAuthorId(Long authorId) { this.authorId = authorId; }
}
