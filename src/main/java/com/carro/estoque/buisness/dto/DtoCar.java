package com.carro.estoque.buisness.dto;

import com.carro.estoque.buisness.enumCar.TypeCar;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class DtoCar {

    private Long id;
    private String nameCar;
    private TypeCar typeCar;
    private LocalDate year;
    private LocalDateTime insertAt;
    private Double estimatedValue;

}
