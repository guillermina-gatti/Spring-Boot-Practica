package com.poo.proyecto.catalogoDePeliculas.entity;

public class CatalogoVacioException extends RuntimeException {
    public CatalogoVacioException(String message) {
        super(message);
    }
}
