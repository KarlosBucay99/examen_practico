package com.carlosbucay.models;

import java.util.List;

public class OptimizacionRequest {
    private int capacidad;
    private List<ObjetoInversion> objetos;

    public int getCapacidad() { return capacidad; }
    public void setCapacidad(int capacidad) { this.capacidad = capacidad; }
    public List<ObjetoInversion> getObjetos() { return objetos; }
    public void setObjetos(List<ObjetoInversion> objetos) { this.objetos = objetos; }
}
