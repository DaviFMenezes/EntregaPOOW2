package br.csi.gestao_biblioteca.service;

import br.csi.gestao_biblioteca.infra.RecursoNaoEncontradoException;
import br.csi.gestao_biblioteca.model.Autor;
import br.csi.gestao_biblioteca.model.AutorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.UUID;

@Service
public class AutorService {
    private final AutorRepository repository;

    public AutorService(AutorRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public Autor salvar(Autor autor) {
        return repository.save(autor);
    }

    @Transactional(readOnly = true)
    public List<Autor> listar() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Autor buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Autor não encontrado"));
    }

    @Transactional
    public Autor atualizar(Long id, Autor dados) {
        Autor autor = buscarPorId(id);
        autor.setNome(dados.getNome());
        autor.setNacionalidade(dados.getNacionalidade());
        return autor;
    }

    @Transactional
    public void excluir(Long id) {
        Autor autor = buscarPorId(id);
        repository.delete(autor);
    }

    @Transactional(readOnly = true)
    public Autor buscarPorUuid(String uuid) {
        return repository.findAutorByUuid(UUID.fromString(uuid))
                .orElseThrow(() -> new RecursoNaoEncontradoException("Autor não encontrado"));
    }

    @Transactional
    public Autor atualizarPorUuid(String uuid, Autor dados) {
        Autor autor = buscarPorUuid(uuid);
        autor.setNome(dados.getNome());
        autor.setNacionalidade(dados.getNacionalidade());
        return autor;
    }

    @Transactional
    public void excluirPorUuid(String uuid) {
        Autor autor = buscarPorUuid(uuid);
        repository.delete(autor);
    }
}
