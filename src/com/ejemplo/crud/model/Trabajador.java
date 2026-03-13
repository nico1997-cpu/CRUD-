package com.ejemplo.crud.model;
public class Trabajador {
    private int id;
    private String nombre;
    private int edad;
    private String cargo;
    private double salario;

    public Trabajador() {
    }

    public Trabajador(String nombre, int edad, String cargo, double salario) {
        this.nombre = nombre;
        this.edad = edad;
        this.cargo = cargo;
        this.salario = salario;
    }

    public Trabajador(int id, String nombre, int edad, String cargo, double salario) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.cargo = cargo;
        this.salario = salario;
    }

    // Getters y Setters (igual que antes)
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }
    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }
    public double getSalario() { return salario; }
    public void setSalario(double salario) { this.salario = salario; }

    @Override
    public String toString() {
        return String.format("Trabajador #%d: %s, %d años, %s, $%,.0f",
                id, nombre, edad, cargo, salario);
    }
}