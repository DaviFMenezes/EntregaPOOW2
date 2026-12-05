package br.csi.gestao_biblioteca.controller;

import br.csi.gestao_biblioteca.dto.CadastroUsuarioRequest;
import br.csi.gestao_biblioteca.dto.LoginRequest;
import br.csi.gestao_biblioteca.dto.TokenResponse;
import br.csi.gestao_biblioteca.dto.UsuarioResponse;
import br.csi.gestao_biblioteca.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/usuario")
public class UsuarioController {
    private final UsuarioService service;
    public UsuarioController(UsuarioService service) { this.service = service; }
    @GetMapping
    public ResponseEntity<List<UsuarioResponse>> listar() { return ResponseEntity.ok(service.listar()); }
    @PostMapping
    public ResponseEntity<UsuarioResponse> cadastrar(@Valid @RequestBody CadastroUsuarioRequest dados) {
        UsuarioResponse usuario = service.cadastrar(dados);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(usuario.id()).toUri();
        return ResponseEntity.created(location).body(usuario);
    }
    @PostMapping("/login")
    public ResponseEntity<TokenResponse> autenticar(@Valid @RequestBody LoginRequest dados) {
        return ResponseEntity.ok(service.autenticar(dados));
    }
}
