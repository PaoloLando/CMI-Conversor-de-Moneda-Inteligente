package com.mycompany.dominio;



import java.io.Serializable;



public class Moneda implements Serializable {



    private String nombre; // Ejemplo: "Euro"

    private double tasaDeCambio; // Tasa de cambio con respecto al USD



    public Moneda() {

    }



    public Moneda(String nombre, double tasaDeCambio) {

        this.nombre = nombre;

        this.tasaDeCambio = tasaDeCambio;

    }



    public String getNombre() {

        return nombre;

    }



    public void setNombre(String nombre) {

        this.nombre = nombre;

    }



    public double getTasaDeCambio() {

        return tasaDeCambio;

    }



    public void setTasaDeCambio(double tasaDeCambio) {

        this.tasaDeCambio = tasaDeCambio;

    }



    @Override

    public String toString() {

        // Formato para guardar en el archivo de texto

        return nombre + ";" + tasaDeCambio;

    }

}