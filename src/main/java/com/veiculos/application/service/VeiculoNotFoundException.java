package com.veiculos.application.service;

public class VeiculoNotFoundException extends RuntimeException {
    public VeiculoNotFoundException(Long id) {
        super("Veículo não encontrado com id: " + id);
    }
}