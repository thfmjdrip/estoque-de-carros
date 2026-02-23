package com.carro.estoque.infrastrucuture.exceptions;

public class ConflictCar extends RuntimeException {
    public ConflictCar(String message) {
        super(message);
    }

    public ConflictCar(String message,Throwable throwable){super(message,throwable);}
}
