package ru.edu.library.data;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {
    @Query("select b from Book b join fetch b.author order by b.id")
    List<Book> findAllWithAuthor();

    @Query("select b from Book b join fetch b.author where b.author.id = :authorId order by b.id")
    List<Book> findAllWithAuthorByAuthorId(@Param("authorId") Long authorId);

    @Query("select b from Book b join fetch b.author where b.id = :id")
    Optional<Book> findWithAuthorById(@Param("id") Long id);
}
