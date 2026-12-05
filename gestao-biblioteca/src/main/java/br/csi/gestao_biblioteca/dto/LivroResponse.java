package br.csi.gestao_biblioteca.dto;

import java.util.UUID;

public record LivroResponse(Long id, UUID uuid, String titulo, String isbn, String genero,
                            Integer anoPublicacao, Integer quantidade, Long autorId, String autorNome) {}
