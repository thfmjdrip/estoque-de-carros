package com.carro.estoque.buisness;

import com.carro.estoque.buisness.dto.DtoCar;
import com.carro.estoque.buisness.mapper.CarConverter;
import com.carro.estoque.infrastrucuture.entity.Carro;
import com.carro.estoque.infrastrucuture.exceptions.ConflictCar;
import com.carro.estoque.infrastrucuture.exceptions.ResourceNotFoundException;
import com.carro.estoque.infrastrucuture.repository.CarRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CarService {
    private final CarRepository repository;
    private final CarConverter carConverter;


    public DtoCar saveCar(Carro car){
        checkCarExist(car.getNameCar());
        repository.save(car);
        return carConverter.paraDto(car);

    }

    public DtoCar getCarById(Long id){
        Carro carro = repository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Id nao encontrado"));
        return carConverter.paraDto(carro);
    }

    public DtoCar updateCar(Long id, Carro carUpdate) {

        Carro carExisting = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Carro não encontrado para atualização"));


        carExisting.setNameCar(carUpdate.getNameCar());
        carExisting.setTypeCar(carUpdate.getTypeCar());
        carExisting.setYear(carUpdate.getYear());
        carExisting.setEstimatedValue(carUpdate.getEstimatedValue());
        Carro carSaved = repository.save(carExisting);


        return carConverter.paraDto(carSaved);
    }

    public void deleteCarById(Long id){
       if (!repository.existsById(id)){
           throw new ResourceNotFoundException("Id nao encontrado"+id);
       }
       repository.deleteById(id);
    }

    public void checkCarExist(String name){
        if (repository.findByNameCar(name)){
            throw new ConflictCar("carro ja registrado");
        }
    }



}
