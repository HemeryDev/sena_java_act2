package com.example;

public class TiposDeDatosPrimitivos {
    public static void demostrarEnteros() {
        // TODO

        byte edad = 25;
        short codigoPostal = 5001; 

        System.out.println("Edad: " + edad + "Código Postal: " + codigoPostal);
        
    }

    public static void demostrarFlotantes() {
        // TODO

            float precio = 19.99f;
            double distancia = 12345.6789;

            System.out.println("Precio: " + precio + "Distancia:  " + distancia);

    }

    public static void demostrarCaracteres() {
        // TODO

        char letra = 'A';
        char simbolo = '@';
        String texto = "Hola";

        System.out.println("Letra: " + letra + "Simbolo: " + simbolo);
        System.out.println("cantodad de caracteres en texto: " + texto.length());

    }

    public static void demostrarBooleanos() {
        // TODO

        boolean esMayorDeEdad = true;
        boolean tieneLicencia = false;
        System.out.println("Es mayor de edad: " + esMayorDeEdad + "Tiene licencia: " + tieneLicencia);
    }

    public static void demostrarValoresPorDefecto() {
        // TODO

        int numeroEntero;
        double numeroDecimal;
        char caracter;
        boolean flag;
    
        // System.out.println("int: " + numeroEntero);
        // System.out.println("double: " + numeroDecimal);
        // System.out.println("char: '" + caracter + "'");
        // System.out.println("boolean: " + flag);
        
    }
}