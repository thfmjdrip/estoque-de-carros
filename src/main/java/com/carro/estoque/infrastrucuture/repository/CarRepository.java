package com.carro.estoque.infrastrucuture.repository;

import com.carro.estoque.infrastrucuture.entity.Carro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CarRepository extends JpaRepository<Carro,Long> {
    Boolean findByNameCar(String nameCar);
}
