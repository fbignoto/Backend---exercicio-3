package br.edu.uniacademia.aquarismo.dto.tanque;

import br.edu.uniacademia.aquarismo.model.enm.ETipoAgua;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TanqueResponseDTO {
    private Integer id;
    private String nome;
    private double capacidadeLitros;
    private ETipoAgua tipoAgua;
    private double temperaturaPadrao;
    private String localizacao;
    private boolean ativo;
    private LocalDate dataCriacao;
    private int quantidadePeixes;
}
