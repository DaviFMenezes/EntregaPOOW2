package br.csi.gestao_biblioteca.controller;

import br.csi.gestao_biblioteca.model.Autor;
import br.csi.gestao_biblioteca.service.AutorService;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@SecurityRequirement(name = "bearerAuth")
@RestController
@RequestMapping("/autor")
@Tag(name = "Autores", description = "Operações de autores")
public class AutorController {
    private final AutorService service;

    public AutorController(AutorService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Autor>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Autor> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Autor> salvar(@Valid @RequestBody Autor autor) {
        Autor salvo = service.salvar(autor);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(salvo.getId()).toUri();
        return ResponseEntity.created(location).body(salvo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Autor> atualizar(@PathVariable Long id, @Valid @RequestBody Autor autor) {
        return ResponseEntity.ok(service.atualizar(id, autor));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/uuid/{uuid}")
    public ResponseEntity<Autor> buscarUUID(@PathVariable String uuid) {
        return ResponseEntity.ok(service.buscarPorUuid(uuid));
    }

    @PutMapping("/uuid/{uuid}")
    public ResponseEntity<Autor> atualizarUUID(@PathVariable String uuid, @Valid @RequestBody Autor autor) {
        return ResponseEntity.ok(service.atualizarPorUuid(uuid, autor));
    }

    @DeleteMapping("/uuid/{uuid}")
    public ResponseEntity<Void> deletarUUID(@PathVariable String uuid) {
        service.excluirPorUuid(uuid);
        return ResponseEntity.noContent().build();
    }
}
