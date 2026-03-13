package com.ejemplo.crud.service;

import com.ejemplo.crud.model.Trabajador;
import com.ejemplo.crud.repository.TrabajadorRepository;


import java.util.List;
import java.util.Optional;

public class TrabajadorService {

    private final TrabajadorRepository repository;

    public TrabajadorService() {
        this.repository = new TrabajadorRepository();
    }

    public Trabajador create(Trabajador trabajador) {
        // Chequeo principal de null
        if (trabajador == null) {
            throw new IllegalArgumentException("No se puede crear un trabajador nulo");
        }

        // Validaciones de campos obligatorios
        if (trabajador.getNombre() == null || trabajador.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre es obligatorio y no puede estar vacío");
        }

        if (trabajador.getCargo() == null || trabajador.getCargo().trim().isEmpty()) {
            throw new IllegalArgumentException("El cargo es obligatorio y no puede estar vacío");
        }

        // Validaciones de valores lógicos
        if (trabajador.getEdad() < 18) {
            throw new IllegalArgumentException("La edad mínima permitida es 18 años");
        }

        if (trabajador.getSalario() <= 0) {
            throw new IllegalArgumentException("El salario debe ser mayor que 0");
        }

        return repository.create(trabajador);
    }

    public List<Trabajador> findAll() {
        return repository.findAll();
    }

    public Optional<Trabajador> findById(int id) {
        return repository.findById(id);
    }

    public boolean update(Trabajador trabajador) {
        // Protección contra null
        if (trabajador == null) {
            return false;
        }

        // Verificamos que exista antes de intentar actualizar
        if (repository.findById(trabajador.getId()).isEmpty()) {
            return false;
        }

        return repository.update(trabajador);
    }

    public boolean delete(int id) {
        return repository.delete(id);
    }
}