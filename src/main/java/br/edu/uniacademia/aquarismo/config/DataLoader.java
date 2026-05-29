package br.edu.uniacademia.aquarismo.config;

import br.edu.uniacademia.aquarismo.model.Usuario;
import br.edu.uniacademia.aquarismo.model.enm.ERole;
import br.edu.uniacademia.aquarismo.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public DataLoader(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (usuarioRepository.count() > 0) {
            return;
        }

        criarUsuario("Administrador", "admin", "admin123", ERole.ROLE_ADMIN);
        criarUsuario("Funcionario Padrao", "funcionario", "func123", ERole.ROLE_FUNCIONARIO);
        criarUsuario("Usuario Comum", "user", "user123", ERole.ROLE_USER);
    }

    private void criarUsuario(String nome, String login, String senha, ERole role) {
        Usuario usuario = new Usuario();
        usuario.setNome(nome);
        usuario.setLogin(login);
        usuario.setSenha(passwordEncoder.encode(senha));
        usuario.setRole(role);
        usuarioRepository.save(usuario);
    }
}
