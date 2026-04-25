package br.edu.uniacademia.aquarismo.dto.tanque;

import br.edu.uniacademia.aquarismo.model.enm.ETipoAgua;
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
public class TanqueCreateDTO {

    @NotBlank(message = "O nome do tanque é obrigatório")
    private String nome;

    @Positive(message = "A capacidade deve ser positiva")
    private double capacidadeLitros;

    @NotNull(message = "O tipo de água é obrigatório")
    private ETipoAgua tipoAgua;

    private double temperaturaPadrao;
    private String localizacao;
    private boolean ativo = true;
    private LocalDate dataCriacao;
}
