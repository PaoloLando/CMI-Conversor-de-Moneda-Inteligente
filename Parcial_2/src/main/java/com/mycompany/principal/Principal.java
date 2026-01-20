package com.mycompany.principal;



import com.mycompany.igu.PantallaPrincipal;



public class Principal {



    public static void main(String[] args) {

        // Creamos una instancia de nuestra pantalla principal

        PantallaPrincipal pantalla = new PantallaPrincipal();

        // La hacemos visible

        pantalla.setVisible(true);

        // La centramos en la pantalla

        pantalla.setLocationRelativeTo(null);

    }

}