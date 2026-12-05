package br.csi.gestao_biblioteca.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record LivroRequest(
        @NotBlank(message = "Título é obrigatório") @Size(max = 150, message = "Título deve ter no máximo 150 caracteres") String titulo,
        @NotBlank(message = "ISBN é obrigatório") @Size(max = 30, message = "ISBN deve ter no máximo 30 caracteres") String isbn,
        @NotBlank(message = "Gênero é obrigatório") @Size(max = 50, message = "Gênero deve ter no máximo 50 caracteres") String genero,
        @Min(value = 0, message = "Ano de publicação deve ser positivo") Integer anoPublicacao,
        @NotNull(message = "Quantidade é obrigatória") @Min(value = 0, message = "Quantidade não pode ser negativa") Integer quantidade,
        @Min(value = 1, message = "O ID do autor deve ser positivo") Long autorId
) {}
