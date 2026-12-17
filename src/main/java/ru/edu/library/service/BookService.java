package ru.edu.library.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.edu.library.data.Author;
import ru.edu.library.data.AuthorRepository;
import ru.edu.library.data.Book;
import ru.edu.library.data.BookRepository;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class BookService {
    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public BookService(BookRepository bookRepository, AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    public List<Book> findAllBooks() {
        return bookRepository.findAllWithAuthor();
    }

    public List<Author> findAllAuthors() {
        return authorRepository.findAllByOrderByNameAsc();
    }

    public Book findBook(Long id) {
        return bookRepository.findWithAuthorById(id)
                .orElseThrow(() -> new IllegalArgumentException("Книга не найдена."));
    }

    @Transactional
    public void createBook(BookForm form) {
        bookRepository.save(toBook(form));
    }

    @Transactional
    public void updateBook(Long id, BookForm form) {
        Book book = findBook(id);
        Author author = findAuthor(form.getAuthorId());
        book.setTitle(form.getTitle().trim());
        book.setPublishedYear(form.getPublishedYear());
        book.setAuthor(author);
    }

    @Transactional
    public void deleteBook(Long id) {
        Book book = findBook(id);
        bookRepository.delete(book);
    }


    public Optional<Author> findAuthorById(Long id) {
        return authorRepository.findById(id);
    }

    public Optional<Book> findBookIfPresent(Long id) {
        return bookRepository.findWithAuthorById(id);
    }

    public Optional<List<Book>> findBooksByAuthor(Long authorId) {
        if (!authorRepository.existsById(authorId)) return Optional.empty();
        return Optional.of(bookRepository.findAllWithAuthorByAuthorId(authorId));
    }

    @Transactional
    public Book createBook(String title, Integer year, Long authorId) {
        if (title == null || title.isBlank()) throw new IllegalArgumentException("Название книги обязательно.");
        Author author = findAuthor(authorId);
        return bookRepository.save(new Book(title.trim(), year, author));
    }

    @Transactional
    public Optional<Book> updateBook(Long id, String title, Integer year, Long authorId) {
        if (title == null || title.isBlank()) throw new IllegalArgumentException("Название книги обязательно.");
        Optional<Book> found = bookRepository.findWithAuthorById(id);
        if (found.isEmpty()) return Optional.empty();
        Book book = found.get();
        book.setTitle(title.trim());
        book.setPublishedYear(year);
        book.setAuthor(findAuthor(authorId));
        return Optional.of(book);
    }

    @Transactional
    public boolean deleteBookIfPresent(Long id) {
        Optional<Book> found = bookRepository.findById(id);
        if (found.isEmpty()) return false;
        bookRepository.delete(found.get());
        return true;
    }

    private Book toBook(BookForm form) {
        return new Book(form.getTitle().trim(), form.getPublishedYear(), findAuthor(form.getAuthorId()));
    }

    private Author findAuthor(Long id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Выбранный автор не найден."));
    }
}
