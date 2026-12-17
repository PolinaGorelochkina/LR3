package ru.edu.library.api;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import ru.edu.library.data.Author;
import ru.edu.library.data.Book;
import ru.edu.library.service.BookService;

import java.net.URI;

@RestController
@RequestMapping(value = "/api", produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
public class BookApiController {
    private final BookService service;
    public BookApiController(BookService service) { this.service = service; }

    @GetMapping("/books")
    public BooksDto books() {
        return new BooksDto("/api/books", service.findAllBooks().stream().map(this::toDto).toList());
    }

    @GetMapping("/books/{id}")
    public ResponseEntity<BookDto> book(@PathVariable Long id) {
        return service.findBookIfPresent(id).map(b -> ResponseEntity.ok(toDto(b)))
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @PostMapping(value = "/books", consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public ResponseEntity<BookDto> create(@Valid @RequestBody BookRequest request) {
        Book book = service.createBook(request.getTitle(), request.getPublishedYear(), request.getAuthorId());
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(book.getId()).toUri();
        return ResponseEntity.created(location).body(toDto(book));
    }

    @PutMapping(value = "/books/{id}", consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public ResponseEntity<BookDto> update(@PathVariable Long id, @Valid @RequestBody BookRequest request) {
        return service.updateBook(id, request.getTitle(), request.getPublishedYear(), request.getAuthorId())
                .map(b -> ResponseEntity.ok(toDto(b)))
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @DeleteMapping("/books/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return service.deleteBookIfPresent(id) ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }

    @GetMapping("/authors/{id}/books")
    public ResponseEntity<BooksDto> authorBooks(@PathVariable Long id) {
        return service.findBooksByAuthor(id).map(books -> ResponseEntity.ok(
                new BooksDto("/api/authors/" + id + "/books", books.stream().map(this::toDto).toList())))
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    private BookDto toDto(Book book) {
        Author author = book.getAuthor();
        AuthorDto authorDto = new AuthorDto("/api/authors/" + author.getId(), author.getName(),
                "/api/authors/" + author.getId() + "/books", null);
        return new BookDto("/api/books/" + book.getId(), book.getTitle(), book.getPublishedYear(), authorDto);
    }
}
