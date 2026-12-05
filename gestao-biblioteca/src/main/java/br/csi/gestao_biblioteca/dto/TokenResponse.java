package br.csi.gestao_biblioteca.dto;

public record TokenResponse(String token, String tipo, long expiraEmSegundos) {}
