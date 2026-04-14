package br.edu.uniacademia.aquarismo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "parametros_agua")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ParametrosAgua {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "tanque_id", nullable = false)
    private Tanque tanque;

    @NotNull
    @Column(nullable = false)
    private LocalDateTime dataHoraRegistro;

    // pH: escala de 0 a 14
    @DecimalMin("0.0")
    @DecimalMax("14.0")
    private double ph;

    private double temperaturaCelsius;

    // Amônia em mg/L
    private double amoniaMgL;

    // Nitrito em mg/L
    private double nitritoMgL;

    // Nitrato em mg/L
    private double nitrateMgL;

    // Dureza geral em graus GH
    private double durezaGh;

    // Salinidade em ppt (relevante para água salgada/salobra)
    private double salinidadePpt;

    @Column(length = 255)
    private String observacoes;
}
