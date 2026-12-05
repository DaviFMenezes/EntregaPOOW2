package br.csi.gestao_biblioteca.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.hibernate.annotations.UuidGenerator;
import java.util.UUID;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "livros")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@Schema(description = "Entidade que representa um livro")
public class Livro {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @UuidGenerator
    @Column(nullable = false, updatable = false)
    private UUID uuid;

    @NotBlank(message = "Título é obrigatório")
    @Size(max = 150, message = "Título deve ter no máximo 150 caracteres")
    @Schema(example = "Dom Casmurro")
    private String titulo;

    @NotBlank(message = "ISBN é obrigatório")
    @Size(max = 30, message = "ISBN deve ter no máximo 30 caracteres")
    @Column(unique = true, nullable = false)
    @Schema(example = "978-85-01-00001-1")
    private String isbn;

    @NotBlank(message = "Gênero é obrigatório")
    @Size(max = 50, message = "Gênero deve ter no máximo 50 caracteres")
    @Schema(example = "Romance")
    private String genero;

    @Min(value = 0, message = "Ano de publicação deve ser positivo")
    @Schema(example = "1899")
    private Integer anoPublicacao;

    @NotNull(message = "Quantidade é obrigatória")
    @Min(value = 0, message = "Quantidade não pode ser negativa")
    @Schema(example = "5")
    private Integer quantidade;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "autor_id")
    @JsonIgnoreProperties({"livros"})
    private Autor autor;

    public Livro(String titulo, String isbn, String genero, Integer anoPublicacao, Integer quantidade) {
        this.titulo = titulo;
        this.isbn = isbn;
        this.genero = genero;
        this.anoPublicacao = anoPublicacao;
        this.quantidade = quantidade;
    }
}
