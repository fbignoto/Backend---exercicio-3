package br.edu.uniacademia.aquarismo.service;

import br.edu.uniacademia.aquarismo.dto.RegisterDTO;
import br.edu.uniacademia.aquarismo.exceptions.DadosInvalidosException;
import br.edu.uniacademia.aquarismo.exceptions.RecursoNaoEncontradoException;
import br.edu.uniacademia.aquarismo.model.Usuario;
import br.edu.uniacademia.aquarismo.model.enm.ERole;
import br.edu.uniacademia.aquarismo.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService implements UserDetailsService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String login) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.findByLogin(login)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado: " + login));

        return new User(
                usuario.getLogin(),
                usuario.getSenha(),
                List.of(new SimpleGrantedAuthority(usuario.getRole().name()))
        );
    }

    public Usuario registrar(RegisterDTO dto) {
        if (usuarioRepository.existsByLogin(dto.getLogin())) {
            throw new DadosInvalidosException("Login já cadastrado: " + dto.getLogin());
        }

        Usuario usuario = new Usuario();
        usuario.setNome(dto.getNome());
        usuario.setLogin(dto.getLogin());
        usuario.setSenha(passwordEncoder.encode(dto.getSenha()));
        usuario.setRole(dto.getRole() == null ? ERole.ROLE_USER : dto.getRole());

        return usuarioRepository.save(usuario);
    }

    public Usuario buscarPorLogin(String login) {
        return usuarioRepository.findByLogin(login)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário", login));
    }
}
