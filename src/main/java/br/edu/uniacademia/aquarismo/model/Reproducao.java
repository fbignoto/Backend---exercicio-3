package br.edu.uniacademia.aquarismo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "reproducoes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Reproducao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "peixe_mae_id")
    private Peixe peixeMae;

    @ManyToOne
    @JoinColumn(name = "peixe_pai_id")
    private Peixe peixePai;

    @NotNull
    @Column(nullable = false)
    private LocalDate dataReproducao;

    @Min(0)
    private int quantidadeFilhotes;

    @ManyToOne
    @JoinColumn(name = "tanque_reproducao_id")
    private Tanque tanqueReproducao;

    @Column(length = 255)
    private String observacoes;
}
