package br.csi.gestao_biblioteca.controller;

import br.csi.gestao_biblioteca.dto.LivroRequest;
import br.csi.gestao_biblioteca.dto.LivroResponse;
import br.csi.gestao_biblioteca.model.Livro;
import br.csi.gestao_biblioteca.service.LivroService;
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
@RequestMapping("/livro")
@Tag(name = "Livros", description = "Operações de livros")
public class LivroController {
    private final LivroService service;
    public LivroController(LivroService service) { this.service = service; }

    @GetMapping
    public ResponseEntity<List<LivroResponse>> listar() {
        return ResponseEntity.ok(service.listar().stream().map(this::paraResposta).toList());
    }
    @GetMapping("/por-autor/{autorId}")
    public ResponseEntity<List<LivroResponse>> listarPorAutor(@PathVariable Long autorId) {
        return ResponseEntity.ok(service.listarPorAutor(autorId).stream().map(this::paraResposta).toList());
    }
    @GetMapping("/{id}")
    public ResponseEntity<LivroResponse> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(paraResposta(service.buscarPorId(id)));
    }
    @PostMapping
    public ResponseEntity<LivroResponse> salvar(@Valid @RequestBody LivroRequest dados) {
        Livro salvo = service.salvar(paraEntidade(dados), dados.autorId());
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(salvo.getId()).toUri();
        return ResponseEntity.created(location).body(paraResposta(salvo));
    }
    @PutMapping("/{id}")
    public ResponseEntity<LivroResponse> atualizar(@PathVariable Long id, @Valid @RequestBody LivroRequest dados) {
        return ResponseEntity.ok(paraResposta(service.atualizar(id, paraEntidade(dados), dados.autorId())));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) { service.excluir(id); return ResponseEntity.noContent().build(); }
    @GetMapping("/uuid/{uuid}")
    public ResponseEntity<LivroResponse> buscarUUID(@PathVariable String uuid) { return ResponseEntity.ok(paraResposta(service.buscarPorUuid(uuid))); }
    @PutMapping("/uuid/{uuid}")
    public ResponseEntity<LivroResponse> atualizarUUID(@PathVariable String uuid, @Valid @RequestBody LivroRequest dados) {
        return ResponseEntity.ok(paraResposta(service.atualizarPorUuid(uuid, paraEntidade(dados), dados.autorId())));
    }
    @DeleteMapping("/uuid/{uuid}")
    public ResponseEntity<Void> deletarUUID(@PathVariable String uuid) { service.excluirPorUuid(uuid); return ResponseEntity.noContent().build(); }

    private Livro paraEntidade(LivroRequest dados) { return new Livro(dados.titulo(), dados.isbn(), dados.genero(), dados.anoPublicacao(), dados.quantidade()); }
    private LivroResponse paraResposta(Livro livro) {
        return new LivroResponse(livro.getId(), livro.getUuid(), livro.getTitulo(), livro.getIsbn(), livro.getGenero(),
                livro.getAnoPublicacao(), livro.getQuantidade(), livro.getAutor() == null ? null : livro.getAutor().getId(),
                livro.getAutor() == null ? null : livro.getAutor().getNome());
    }
}
