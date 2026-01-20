package com.mycompany.persistencia;



import com.mycompany.dominio.Moneda;

import java.io.BufferedReader;

import java.io.File;

import java.io.FileReader;

import java.io.FileWriter;

import java.io.IOException;

import java.io.PrintWriter;

import java.util.ArrayList;

import java.util.List;



public class ManejadorArchivo {



    private static final String NOMBRE_ARCHIVO = "cotizaciones_globales.txt";



    public static void guardarDatos(List<Moneda> listaMonedas) {

        File archivo = new File(NOMBRE_ARCHIVO);

        try (PrintWriter salida = new PrintWriter(new FileWriter(archivo))) {

            for (Moneda moneda : listaMonedas) {

                salida.println(moneda.toString());

            }

        } catch (IOException ex) {

            System.err.println("Error al guardar el archivo: " + ex.getMessage());

        }

    }



    public static List<Moneda> leerDatos() {

        List<Moneda> listaMonedas = new ArrayList<>();

        File archivo = new File(NOMBRE_ARCHIVO);



        if (!archivo.exists()) {

            return listaMonedas;

        }



        try (BufferedReader entrada = new BufferedReader(new FileReader(archivo))) {

            String linea;

            while ((linea = entrada.readLine()) != null) {

                String[] partes = linea.split(";");

                if (partes.length == 2) {

                    String nombre = partes[0];

                    double tasa = Double.parseDouble(partes[1]);

                    listaMonedas.add(new Moneda(nombre, tasa));

                }

            }

        } catch (IOException | NumberFormatException ex) {

            System.err.println("Error al leer o parsear el archivo: " + ex.getMessage());

        }

        return listaMonedas;

    }

}