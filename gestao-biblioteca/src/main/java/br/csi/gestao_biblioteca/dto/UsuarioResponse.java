package br.csi.gestao_biblioteca.dto;

import java.util.UUID;

public record UsuarioResponse(Long id, UUID uuid, String nome, String login) {}
