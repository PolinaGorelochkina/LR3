package ru.edu.library.service;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class BookForm {
    @NotBlank(message = "Введите название книги.")
    @Size(max = 200, message = "Название не должно быть длиннее 200 символов.")
    private String title;

    @Min(value = 0, message = "Год не может быть меньше 0.")
    @Max(value = 2100, message = "Год не может быть больше 2100.")
    private Integer publishedYear;

    @NotNull(message = "Выберите автора.")
    private Long authorId;

    public BookForm() {
    }

    public BookForm(String title, Integer publishedYear, Long authorId) {
        this.title = title;
        this.publishedYear = publishedYear;
        this.authorId = authorId;
    }

    public String getTitle() { return title; }
    public Integer getPublishedYear() { return publishedYear; }
    public Long getAuthorId() { return authorId; }
    public void setTitle(String title) { this.title = title; }
    public void setPublishedYear(Integer publishedYear) { this.publishedYear = publishedYear; }
    public void setAuthorId(Long authorId) { this.authorId = authorId; }
}
