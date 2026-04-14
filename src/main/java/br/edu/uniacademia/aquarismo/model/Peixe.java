package br.edu.uniacademia.aquarismo.model;

import br.edu.uniacademia.aquarismo.model.enm.ESexoPeixe;
import br.edu.uniacademia.aquarismo.model.enm.EStatusPeixe;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "peixes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Peixe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank
    @Column(length = 60, nullable = false)
    private String nome;

    // Nome científico, ex: "Paracheirodon innesi"
    @Column(length = 100)
    private String especie;

    @Column(length = 60)
    private String cor;

    @Enumerated(EnumType.STRING)
    private ESexoPeixe sexo;

    private double tamanhoEstimadoCm;

    private LocalDate dataNascimento;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "tanque_id", nullable = false)
    private Tanque tanque;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EStatusPeixe status = EStatusPeixe.VIVO;

    @Column(length = 255)
    private String observacoes;
}
