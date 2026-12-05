package br.csi.gestao_biblioteca.model;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface AutorRepository extends JpaRepository<Autor, Long> {
    java.util.Optional<Autor> findAutorByUuid(UUID uuid);
    
}
