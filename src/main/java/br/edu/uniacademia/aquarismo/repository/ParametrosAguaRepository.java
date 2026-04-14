package br.edu.uniacademia.aquarismo.repository;

import br.edu.uniacademia.aquarismo.model.ParametrosAgua;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ParametrosAguaRepository extends JpaRepository<ParametrosAgua, Integer> {

    List<ParametrosAgua> findByTanqueId(Integer idTanque);

    // Último registro de um tanque
    Optional<ParametrosAgua> findTopByTanqueIdOrderByDataHoraRegistroDesc(Integer idTanque);

    // Tanques com pH fora da faixa ideal (6.5 a 8.0)
    @Query("SELECT p FROM ParametrosAgua p WHERE p.tanque.id = :idTanque AND (p.ph < 6.5 OR p.ph > 8.0)")
    List<ParametrosAgua> findRegistrosPhCritico(@Param("idTanque") Integer idTanque);
}
