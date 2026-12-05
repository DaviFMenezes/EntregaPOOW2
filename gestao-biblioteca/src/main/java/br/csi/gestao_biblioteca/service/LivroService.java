package br.csi.gestao_biblioteca.service;

import br.csi.gestao_biblioteca.infra.RecursoNaoEncontradoException;
import br.csi.gestao_biblioteca.model.Livro;
import br.csi.gestao_biblioteca.model.LivroRepository;
import br.csi.gestao_biblioteca.model.Autor;
import br.csi.gestao_biblioteca.model.AutorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.UUID;

@Service
public class LivroService {
    private final LivroRepository repository;
    private final AutorRepository autorRepository;

    public LivroService(LivroRepository repository, AutorRepository autorRepository) {
        this.repository = repository;
        this.autorRepository = autorRepository;
    }

    @Transactional
    public Livro salvar(Livro livro, Long autorId) {
        livro.setAutor(buscarAutorOpcional(autorId));
        return repository.save(livro);
    }

    @Transactional
    public Livro salvar(Livro livro) {
        return repository.save(livro);
    }

    @Transactional(readOnly = true)
    public List<Livro> listarPorAutor(Long autorId) {
        buscarAutor(autorId);
        return repository.findTodosPorAutorId(autorId);
    }

    @Transactional(readOnly = true)
    public List<Livro> listar() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Autor buscarAutor(Long id) {
        return autorRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException("Autor não encontrado"));
    }

    private Autor buscarAutorOpcional(Long id) {
        return id == null ? null : buscarAutor(id);
    }

    @Transactional(readOnly = true)
    public Livro buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Livro não encontrado"));
    }

    @Transactional
    public Livro atualizar(Long id, Livro dados, Long autorId) {
        Livro livro = atualizar(id, dados);
        livro.setAutor(buscarAutorOpcional(autorId));
        return livro;
    }

    @Transactional
    public Livro atualizar(Long id, Livro dados) {
        Livro livro = buscarPorId(id);
        livro.setTitulo(dados.getTitulo());
        livro.setIsbn(dados.getIsbn());
        livro.setGenero(dados.getGenero());
        livro.setAnoPublicacao(dados.getAnoPublicacao());
        livro.setQuantidade(dados.getQuantidade());
        return livro;
    }

    @Transactional
    public Livro atualizarPorUuid(String uuid, Livro dados, Long autorId) {
        Livro livro = atualizarPorUuid(uuid, dados);
        livro.setAutor(buscarAutorOpcional(autorId));
        return livro;
    }

    @Transactional
    public void excluir(Long id) {
        Livro livro = buscarPorId(id);
        repository.delete(livro);
    }

    @Transactional(readOnly = true)
    public Livro buscarPorUuid(String uuid) {
        return repository.findLivroByUuid(UUID.fromString(uuid))
                .orElseThrow(() -> new RecursoNaoEncontradoException("Livro não encontrado"));
    }

    @Transactional
    public Livro atualizarPorUuid(String uuid, Livro dados) {
        Livro livro = buscarPorUuid(uuid);
        livro.setTitulo(dados.getTitulo());
        livro.setIsbn(dados.getIsbn());
        livro.setGenero(dados.getGenero());
        livro.setAnoPublicacao(dados.getAnoPublicacao());
        livro.setQuantidade(dados.getQuantidade());
        return livro;
    }

    @Transactional
    public void excluirPorUuid(String uuid) {
        Livro livro = buscarPorUuid(uuid);
        repository.delete(livro);
    }
}
