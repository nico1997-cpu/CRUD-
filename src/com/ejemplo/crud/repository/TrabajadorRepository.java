package com.ejemplo.crud.repository;
import com.ejemplo.crud.model.Trabajador;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TrabajadorRepository {
    private final List<Trabajador> trabajadores = new ArrayList<>();
    private int nextId = 1;

    public TrabajadorRepository() {
        // Datos de ejemplo iniciales
        addInicial(new Trabajador("Juan Pérez", 30, "Desarrollador", 3200000));
        addInicial(new Trabajador("María Gómez", 28, "Diseñadora UX", 2800000));
        addInicial(new Trabajador("Carlos Ramírez", 42, "Gerente de Proyectos", 5200000));
        addInicial(new Trabajador("Ana Martínez", 35, "Analista de Datos", 3800000));
        addInicial(new Trabajador("Luis Fernández", 39, "DevOps", 4500000));
    }

    private void addInicial(Trabajador t) {
        t.setId(nextId++);
        trabajadores.add(t);
    }

    public Trabajador create(Trabajador trabajador) {
        trabajador.setId(nextId++);
        trabajadores.add(trabajador);
        return trabajador;
    }

    public List<Trabajador> findAll() {
        return new ArrayList<>(trabajadores); // copia defensiva
    }

    public Optional<Trabajador> findById(int id) {
        return trabajadores.stream()
                .filter(t -> t.getId() == id)
                .findFirst();
    }

    public boolean update(Trabajador trabajadorActualizado) {
        for (int i = 0; i < trabajadores.size(); i++) {
            if (trabajadores.get(i).getId() == trabajadorActualizado.getId()) {
                trabajadores.set(i, trabajadorActualizado);
                return true;
            }
        }
        return false;
    }

    public boolean delete(int id) {
        return trabajadores.removeIf(t -> t.getId() == id);
    }
}