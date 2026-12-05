package br.csi.gestao_biblioteca.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CadastroUsuarioRequest(
        @NotBlank(message = "Nome é obrigatório") @Size(max = 100, message = "Nome deve ter até 100 caracteres") String nome,
        @NotBlank(message = "Login é obrigatório") @Size(min = 3, max = 60, message = "Login deve ter entre 3 e 60 caracteres") String login,
        @NotBlank(message = "Senha é obrigatória") @Size(min = 8, max = 72, message = "Senha deve ter entre 8 e 72 caracteres") String senha
) {}
