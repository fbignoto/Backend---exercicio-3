package br.edu.uniacademia.aquarismo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "vendas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Venda {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "peixe_id", nullable = false)
    private Peixe peixe;

    @NotBlank
    @Column(length = 100, nullable = false)
    private String nomeComprador;

    @NotNull
    @Column(nullable = false)
    private LocalDate dataVenda;

    @Positive
    @Column(nullable = false)
    private double valorVenda;

    // Ex: "PIX", "Dinheiro", "Cartão de Crédito"
    @Column(length = 50)
    private String formaPagamento;

    @Column(length = 255)
    private String observacoes;
}
