package br.edu.uniacademia.aquarismo.repository;

import br.edu.uniacademia.aquarismo.model.Tanque;
import br.edu.uniacademia.aquarismo.model.enm.ETipoAgua;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TanqueRepository extends JpaRepository<Tanque, Integer> {

    Optional<Tanque> findByNome(String nome);

    List<Tanque> findByAtivoTrue();

    List<Tanque> findByTipoAgua(ETipoAgua tipoAgua);

    List<Tanque> findByCapacidadeLitrosGreaterThanEqual(double litros);
}
