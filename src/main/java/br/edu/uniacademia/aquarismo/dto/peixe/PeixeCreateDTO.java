package br.edu.uniacademia.aquarismo.dto.peixe;

import br.edu.uniacademia.aquarismo.model.enm.ESexoPeixe;
import br.edu.uniacademia.aquarismo.model.enm.EStatusPeixe;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PeixeCreateDTO {

    @NotBlank(message = "O nome do peixe é obrigatório")
    private String nome;

    private String especie;
    private String cor;
    private ESexoPeixe sexo;

    @Positive(message = "O tamanho deve ser positivo")
    private double tamanhoEstimadoCm;

    private LocalDate dataNascimento;

    @NotNull(message = "O tanque é obrigatório")
    private Integer tanqueId;

    private EStatusPeixe status;
    private String observacoes;
}
