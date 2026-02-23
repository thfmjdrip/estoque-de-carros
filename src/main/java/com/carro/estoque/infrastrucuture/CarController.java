package com.carro.estoque.infrastrucuture;

import com.carro.estoque.buisness.CarService;
import com.carro.estoque.buisness.dto.DtoCar;
import com.carro.estoque.infrastrucuture.entity.Carro;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/car")
public class CarController {
    private final CarService carroService;

    @PostMapping
    public ResponseEntity<DtoCar>saveCar(@RequestBody Carro carro){
        DtoCar dtoCar = carroService.saveCar(carro);
        return new ResponseEntity<>(dtoCar, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DtoCar> getById(@PathVariable Long id) {
        return ResponseEntity.ok(carroService.getCarById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DtoCar> update(@PathVariable Long id, @RequestBody Carro carro) {
        DtoCar carAtualizado = carroService.updateCar(id, carro);
        return ResponseEntity.ok(carAtualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        carroService.deleteCarById(id);
        return ResponseEntity.noContent().build(); // Retorna 204 No Content
    }



}
