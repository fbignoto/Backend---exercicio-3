package br.edu.uniacademia.aquarismo.model;

import br.edu.uniacademia.aquarismo.model.enm.ETipoAgua;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tanques")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Tanque {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank
    @Column(length = 60, nullable = false, unique = true)
    private String nome;

    @Positive
    @Column(nullable = false)
    private double capacidadeLitros;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ETipoAgua tipoAgua;

    @Column(nullable = false)
    private double temperaturaPadrao;

    @Column(length = 100)
    private String localizacao;

    @Column(nullable = false)
    private boolean ativo = true;

    private LocalDate dataCriacao;

    @ToString.Exclude
    @OneToMany(mappedBy = "tanque", cascade = CascadeType.ALL)
    private List<Peixe> peixes = new ArrayList<>();
}
