package com.alura.literalura.repository;

import com.alura.literalura.model.Livro;
import com.alura.literalura.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ILivroRepo extends JpaRepository<Livro, Long> {
    @Query("SELECT COUNT(b) > 0 FROM Book b WHERE b.title LIKE %:title%")
    Boolean verifiedBDExistence(@Param("title") String title);

    @Query(value = "SELECT * FROM books WHERE :language = ANY (books.languages)", nativeQuery = true)
    List<Livro> findBooksByLanguage(@Param("language") String language);

    @Query("SELECT b FROM Book b ORDER BY b.downloads DESC LIMIT 10")
    List<Livro> findTop10();
}