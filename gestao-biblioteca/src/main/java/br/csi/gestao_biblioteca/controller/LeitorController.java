package br.csi.gestao_biblioteca.controller;

import br.csi.gestao_biblioteca.model.Leitor;
import br.csi.gestao_biblioteca.service.LeitorService;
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
@RequestMapping("/leitor")
@Tag(name = "Leitores", description = "Operações de leitores")
public class LeitorController {
    private final LeitorService service;

    public LeitorController(LeitorService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Leitor>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Leitor> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Leitor> salvar(@Valid @RequestBody Leitor leitor) {
        Leitor salvo = service.salvar(leitor);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(salvo.getId()).toUri();
        return ResponseEntity.created(location).body(salvo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Leitor> atualizar(@PathVariable Long id, @Valid @RequestBody Leitor leitor) {
        return ResponseEntity.ok(service.atualizar(id, leitor));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/uuid/{uuid}")
    public ResponseEntity<Leitor> buscarUUID(@PathVariable String uuid) {
        return ResponseEntity.ok(service.buscarPorUuid(uuid));
    }

    @PutMapping("/uuid/{uuid}")
    public ResponseEntity<Leitor> atualizarUUID(@PathVariable String uuid, @Valid @RequestBody Leitor leitor) {
        return ResponseEntity.ok(service.atualizarPorUuid(uuid, leitor));
    }

    @DeleteMapping("/uuid/{uuid}")
    public ResponseEntity<Void> deletarUUID(@PathVariable String uuid) {
        service.excluirPorUuid(uuid);
        return ResponseEntity.noContent().build();
    }
}
