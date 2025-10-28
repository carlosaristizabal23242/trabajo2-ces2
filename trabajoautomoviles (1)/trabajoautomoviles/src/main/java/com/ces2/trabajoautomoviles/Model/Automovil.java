package com.ces2.trabajoautomoviles.Model;

import com.ces2.trabajoautomoviles.Model.Model_enums.Marca;
import com.ces2.trabajoautomoviles.Model.Model_enums.Tipo;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Automovil {
    private String modelo;
    private Tipo tipo;
    private Marca marca;
    private List<Integer> kilometrajes = new ArrayList<>();

    public Automovil(String modelo, Tipo tipo, Marca marca) {
        this.modelo = modelo;
        this.tipo = tipo;
        this.marca = marca;
    }

    public void agregarKilometraje(int km) {
        kilometrajes.add(km);
    }

    public String kilometrajesToString() {
        return kilometrajes.stream()
                .map(Object::toString)
                .collect(Collectors.joining(", "));
    }

    // ✅ Para PUNTO 5
    public int totalKilometraje(Function<Automovil, Integer> funcion) {
        return funcion.apply(this);
    }

    // getters
    public String getModelo() { return modelo; }
    public Tipo getTipo() { return tipo; }
    public Marca getMarca() { return marca; }
    public List<Integer> getKilometrajes() { return kilometrajes; }
}

