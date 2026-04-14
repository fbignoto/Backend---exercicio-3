package br.edu.uniacademia.aquarismo.repository;

import br.edu.uniacademia.aquarismo.model.Venda;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface VendaRepository extends JpaRepository<Venda, Integer> {

    List<Venda> findByPeixeId(Integer idPeixe);

    List<Venda> findByNomeCompradorLike(String nomeComprador);

    List<Venda> findByDataVendaBetween(LocalDate inicio, LocalDate fim);

    @Query("SELECT SUM(v.valorVenda) FROM Venda v")
    Double totalVendas();
}
