package com.mycompany.persistencia;



import com.google.gson.Gson;

import com.google.gson.reflect.TypeToken;

import java.io.IOException;

import java.net.URI;

import java.net.http.HttpClient;

import java.net.http.HttpRequest;

import java.net.http.HttpResponse;

import java.util.Collections;

import java.util.Map;



public class Scraper {



    // URL de la API pública que devuelve las tasas de cambio basadas en el ARS

    private static final String API_URL = "https://open.er-api.com/v6/latest/ARS";



    private static final HttpClient client = HttpClient.newHttpClient();

    private static final Gson gson = new Gson();



    public static Map<String, Double> obtenerTasasDeCambio() {

        HttpRequest request = HttpRequest.newBuilder()

                .uri(URI.create(API_URL))

                .build();



        try {

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());



            if (response.statusCode() == 200) {

                Map<String, Object> jsonResponse = gson.fromJson(response.body(), new TypeToken<Map<String, Object>>(){}.getType());

                return (Map<String, Double>) jsonResponse.get("rates");

            } else {

                System.err.println("Error en la petición a la API. Código: " + response.statusCode());

            }



        } catch (IOException | InterruptedException e) {

            System.err.println("Error al conectar o procesar la respuesta de la API: " + e.getMessage());

        }

        return Collections.emptyMap();

    }

}