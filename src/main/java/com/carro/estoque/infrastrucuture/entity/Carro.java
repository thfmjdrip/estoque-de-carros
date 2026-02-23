package com.carro.estoque.infrastrucuture.entity;

import com.carro.estoque.buisness.enumCar.TypeCar;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "tb_carro")
public class Carro {



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome_carro", nullable = false, length = 100,unique = true)
    private String nameCar;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TypeCar typeCar;

    @Column(nullable = false)
    private LocalDate year;

    @Column(updatable = false) // Garante que a data de inserção nunca mude no UPDATE
    private LocalDateTime insertAt;

    private Double estimatedValue;
}
