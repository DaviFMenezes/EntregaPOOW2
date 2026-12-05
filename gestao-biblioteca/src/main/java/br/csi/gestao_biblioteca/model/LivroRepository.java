package br.csi.gestao_biblioteca.model;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.UUID;

public interface LivroRepository extends JpaRepository<Livro, Long> {
    java.util.Optional<Livro> findLivroByUuid(UUID uuid);

    @Query("select l from Livro l where l.autor.id = :autorId")
    java.util.List<Livro> findTodosPorAutorId(@Param("autorId") Long autorId);
    
}
