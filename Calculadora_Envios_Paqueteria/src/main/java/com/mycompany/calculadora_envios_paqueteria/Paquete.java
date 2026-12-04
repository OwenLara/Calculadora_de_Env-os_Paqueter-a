 package com.mycompany.calculadora_envios_paqueteria;

/**
 *
 * @author Owen Lara
 */
public class Paquete {
    private double peso;
    private double largo;
    private double ancho;
    private double alto;
    private double distancia;
    
    public void setPeso(double peso) {
    if (peso > 0) {
        this.peso = peso;
    } else {
        throw new IllegalArgumentException("El peso debe ser mayor que cero");
    }
    
}
    public void setLargo(double largo) {
    if (largo > 0) {
        this.largo = largo;
    } else {
        throw new IllegalArgumentException("El largo debe ser mayor que cero");
    }
}

public void setAncho(double ancho) {
    if (ancho > 0) {
        this.ancho = ancho;
    } else {
        throw new IllegalArgumentException("El ancho debe ser mayor que cero");
    }
}

public void setAlto(double alto) {
    if (alto > 0) {
        this.alto = alto;
    } else {
        throw new IllegalArgumentException("El alto debe ser mayor que cero");
    }
}

public void setDistancia(double distancia) {
    if (distancia > 0) {
        this.distancia = distancia;
    } else {
        throw new IllegalArgumentException("La distancia debe ser mayor que cero");
    }
}
public double getPeso() {
    return peso;
}

public double getLargo() {
    return largo;
}

public double getAncho() {
    return ancho;
}

public double getAlto() {
    return alto;
}

public double getDistancia() {
    return distancia;
}
public double calcularPesoVolumetrico() {
    return (largo * ancho * alto) / 5000;
}
public double calcularPesoFacturable() {
    return Math.max(peso, calcularPesoVolumetrico());
}
public double calcularCostoDistancia() {
    return distancia * 0.50;
}
public double calcularCostoPeso() {
    return calcularPesoFacturable() * 20.00;
}
public double calcularTotal() {
    return calcularCostoPeso() + calcularCostoDistancia();
}
}

