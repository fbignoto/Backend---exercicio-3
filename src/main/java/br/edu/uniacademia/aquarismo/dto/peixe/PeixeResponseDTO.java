package br.edu.uniacademia.aquarismo.dto.peixe;

import br.edu.uniacademia.aquarismo.model.enm.ESexoPeixe;
import br.edu.uniacademia.aquarismo.model.enm.EStatusPeixe;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PeixeResponseDTO {
    private Integer id;
    private String nome;
    private String especie;
    private String cor;
    private ESexoPeixe sexo;
    private double tamanhoEstimadoCm;
    private LocalDate dataNascimento;
    private Integer tanqueId;
    private String tanqueNome;
    private EStatusPeixe status;
    private String observacoes;
}
