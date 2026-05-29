package br.edu.uniacademia.aquarismo.repository;

import br.edu.uniacademia.aquarismo.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    Optional<Usuario> findByLogin(String login);

    boolean existsByLogin(String login);
}
