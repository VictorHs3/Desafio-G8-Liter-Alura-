package com.alura.literalura.repository;

import com.alura.literalura.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface LivroRepository extends JpaRepository<Livro, Long> {
    
    Optional<Livro> findByTituloContainingIgnoreCase(String titulo);
    
    @Query("SELECT l FROM Livro l WHERE l.idiomas LIKE %:idioma%")
    List<Livro> findByIdioma(@Param("idioma") String idioma);
    
    @Query("SELECT l FROM Livro l LEFT JOIN FETCH l.autor")
    List<Livro> findAllWithAutor();
    
    List<Livro> findTop10ByOrderByNumeroDownloadsDesc();
}
