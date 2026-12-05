package br.csi.gestao_biblioteca;

import br.csi.gestao_biblioteca.model.Autor;
import br.csi.gestao_biblioteca.model.AutorRepository;
import br.csi.gestao_biblioteca.model.Leitor;
import br.csi.gestao_biblioteca.model.LeitorRepository;
import br.csi.gestao_biblioteca.model.Livro;
import br.csi.gestao_biblioteca.model.LivroRepository;
import br.csi.gestao_biblioteca.model.Usuario;
import br.csi.gestao_biblioteca.model.UsuarioRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@OpenAPIDefinition(
        info = @Info(
                title = "API Gestão de Biblioteca",
                version = "1.0",
                description = "API REST para gerenciamento de livros, autores e leitores",
                contact = @Contact(name = "Suporte", email = "suporte@biblioteca.com")
        )
)
@SecurityScheme(name = "bearerAuth", type = SecuritySchemeType.HTTP, scheme = "bearer", bearerFormat = "JWT")
@SpringBootApplication
public class GestaoBibliotecaApplication {

    public static void main(String[] args) {
        SpringApplication.run(GestaoBibliotecaApplication.class, args);
    }

    @Bean
    public CommandLineRunner demo(AutorRepository autores, LivroRepository livros, LeitorRepository leitores,
                                  UsuarioRepository usuarios, PasswordEncoder passwordEncoder,
                                  @Value("${app.admin.login:}") String adminLogin,
                                  @Value("${app.admin.password:}") String adminPassword) {
        return args -> {
            if (autores.count() == 0) {
                autores.save(new Autor("Machado de Assis", "brasileiro"));
                autores.save(new Autor("Clarice Lispector", "brasileira"));
            }
            if (livros.count() == 0) {
                var listaAutores = autores.findAll();
                Livro domCasmurro = new Livro("Dom Casmurro", "978-85-01-00001-1", "Romance", 1899, 5);
                Livro horaDaEstrela = new Livro("A Hora da Estrela", "978-85-01-00002-8", "Romance", 1977, 3);
                if (!listaAutores.isEmpty()) domCasmurro.setAutor(listaAutores.get(0));
                if (listaAutores.size() > 1) horaDaEstrela.setAutor(listaAutores.get(1));
                livros.save(domCasmurro);
                livros.save(horaDaEstrela);
            }
            if (!adminLogin.isBlank() && !adminPassword.isBlank() && !usuarios.existsByLogin(adminLogin)) {
                Usuario admin = new Usuario("Administrador", adminLogin, passwordEncoder.encode(adminPassword));
                admin.setPerfil("ROLE_ADMIN");
                usuarios.save(admin);
            }
            if (leitores.count() == 0) {
                leitores.save(new Leitor("Ana Souza", "ana@email.com", "99999-1111"));
                leitores.save(new Leitor("Carlos Lima", "carlos@email.com", "99999-2222"));
            }
        };
    }
}
