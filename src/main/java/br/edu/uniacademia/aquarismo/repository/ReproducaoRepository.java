package br.edu.uniacademia.aquarismo.repository;

import br.edu.uniacademia.aquarismo.model.Reproducao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ReproducaoRepository extends JpaRepository<Reproducao, Integer> {

    List<Reproducao> findByTanqueReproducaoId(Integer idTanque);

    List<Reproducao> findByDataReproducaoBetween(LocalDate inicio, LocalDate fim);

    List<Reproducao> findByPeixeMaeId(Integer idPeixeMae);
}
