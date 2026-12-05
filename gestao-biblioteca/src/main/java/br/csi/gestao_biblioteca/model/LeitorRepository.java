package br.csi.gestao_biblioteca.model;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface LeitorRepository extends JpaRepository<Leitor, Long> {
    java.util.Optional<Leitor> findLeitorByUuid(UUID uuid);
    
}
