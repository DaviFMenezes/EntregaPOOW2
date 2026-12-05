package br.csi.gestao_biblioteca.service;

import br.csi.gestao_biblioteca.dto.CadastroUsuarioRequest;
import br.csi.gestao_biblioteca.dto.LoginRequest;
import br.csi.gestao_biblioteca.dto.TokenResponse;
import br.csi.gestao_biblioteca.dto.UsuarioResponse;
import br.csi.gestao_biblioteca.model.Usuario;
import br.csi.gestao_biblioteca.model.UsuarioRepository;
import br.csi.gestao_biblioteca.security.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UsuarioService {
    private final UsuarioRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    public UsuarioService(UsuarioRepository repository, PasswordEncoder passwordEncoder,
                          AuthenticationManager authenticationManager, JwtService jwtService) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }
    @Transactional(readOnly = true)
    public List<UsuarioResponse> listar() {
        return repository.findAll().stream().map(this::paraResposta).toList();
    }
    @Transactional
    public UsuarioResponse cadastrar(CadastroUsuarioRequest dados) {
        if (repository.existsByLogin(dados.login())) throw new ResponseStatusException(HttpStatus.CONFLICT, "Login já cadastrado");
        Usuario usuario = repository.save(new Usuario(dados.nome(), dados.login(), passwordEncoder.encode(dados.senha())));
        return paraResposta(usuario);
    }
    public TokenResponse autenticar(LoginRequest dados) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(dados.login(), dados.senha()));
        return new TokenResponse(jwtService.gerarToken(dados.login()), "Bearer", jwtService.getDuracaoSegundos());
    }
    private UsuarioResponse paraResposta(Usuario usuario) {
        return new UsuarioResponse(usuario.getId(), usuario.getUuid(), usuario.getNome(), usuario.getLogin());
    }
}
