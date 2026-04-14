package br.edu.uniacademia.aquarismo.repository;

import br.edu.uniacademia.aquarismo.model.Peixe;
import br.edu.uniacademia.aquarismo.model.enm.EStatusPeixe;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PeixeRepository extends JpaRepository<Peixe, Integer> {

    List<Peixe> findByStatus(EStatusPeixe status);

    List<Peixe> findByTanqueId(Integer idTanque);

    List<Peixe> findByEspecieLike(String especie);

    List<Peixe> findByTanqueIdAndStatus(Integer idTanque, EStatusPeixe status);
}
