package ru.edu.library.api;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.edu.library.data.Author;
import ru.edu.library.data.Book;
import ru.edu.library.service.BookService;

import java.util.List;

@RestController
@RequestMapping(value = "/api/authors", produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
public class AuthorApiController {
    private final BookService service;
    public AuthorApiController(BookService service) { this.service = service; }

    @GetMapping
    public AuthorsDto list() {
        List<AuthorDto> authors = service.findAllAuthors().stream().map(this::toDto).toList();
        return new AuthorsDto("/api/authors", authors);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuthorDto> get(@PathVariable Long id) {
        return service.findAuthorById(id)
                .map(author -> ResponseEntity.ok(toDetailDto(author, service.findBooksByAuthor(id).orElse(List.of()))))
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    private AuthorDto toDto(Author author) {
        return new AuthorDto("/api/authors/" + author.getId(), author.getName(),
                "/api/authors/" + author.getId() + "/books", null);
    }

    static AuthorDto toDetailDto(Author author, List<Book> books) {
        List<BookLinkDto> links = books.stream()
                .map(b -> new BookLinkDto("/api/books/" + b.getId(), b.getTitle())).toList();
        return new AuthorDto("/api/authors/" + author.getId(), author.getName(),
                "/api/authors/" + author.getId() + "/books", links);
    }
}
