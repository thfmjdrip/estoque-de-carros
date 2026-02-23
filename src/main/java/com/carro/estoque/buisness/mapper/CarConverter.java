package com.carro.estoque.buisness.mapper;

import com.carro.estoque.buisness.dto.DtoCar;
import com.carro.estoque.infrastrucuture.entity.Carro;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CarConverter {
    Carro paraCar(DtoCar dtoCar);
    DtoCar paraDto(Carro carro);
}
