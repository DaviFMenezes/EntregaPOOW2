package br.csi.gestao_biblioteca.service;

import br.csi.gestao_biblioteca.infra.RecursoNaoEncontradoException;
import br.csi.gestao_biblioteca.model.Leitor;
import br.csi.gestao_biblioteca.model.LeitorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.UUID;

@Service
public class LeitorService {
    private final LeitorRepository repository;

    public LeitorService(LeitorRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public Leitor salvar(Leitor leitor) {
        return repository.save(leitor);
    }

    @Transactional(readOnly = true)
    public List<Leitor> listar() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Leitor buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Leitor não encontrado"));
    }

    @Transactional
    public Leitor atualizar(Long id, Leitor dados) {
        Leitor leitor = buscarPorId(id);
        leitor.setNome(dados.getNome());
        leitor.setEmail(dados.getEmail());
        leitor.setTelefone(dados.getTelefone());
        return leitor;
    }

    @Transactional
    public void excluir(Long id) {
        Leitor leitor = buscarPorId(id);
        repository.delete(leitor);
    }

    @Transactional(readOnly = true)
    public Leitor buscarPorUuid(String uuid) {
        return repository.findLeitorByUuid(UUID.fromString(uuid))
                .orElseThrow(() -> new RecursoNaoEncontradoException("Leitor não encontrado"));
    }

    @Transactional
    public Leitor atualizarPorUuid(String uuid, Leitor dados) {
        Leitor leitor = buscarPorUuid(uuid);
        leitor.setNome(dados.getNome());
        leitor.setEmail(dados.getEmail());
        leitor.setTelefone(dados.getTelefone());
        return leitor;
    }

    @Transactional
    public void excluirPorUuid(String uuid) {
        Leitor leitor = buscarPorUuid(uuid);
        repository.delete(leitor);
    }
}
