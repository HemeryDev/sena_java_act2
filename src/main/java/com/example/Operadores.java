package com.example;

public class Operadores {
    public static void demostrarAritmeticos() {
        // TODO

        int a = 10;
        int b = 5;
        int suma = a + b;
        int resta = a - b;
        int multiplicacion = a * b;

        System.out.println("La suma de " + a + " y " + b + " es: " + suma);
        System.out.println("La resta de " + a + " y " + b + " es: " + resta);
        System.out.print("La multiplicacion de " + a + " y " + b + " es: " + multiplicacion);
    
    }

    public static void demostrarIncrementoDecremento() {
        // TODO

        int contador = 0;

        contador++;
        contador += 1;
        
        contador--;
        contador -= 1;


    }

    public static void demostrarRelacionales() {
        // TODO

        int x = 10;
        int y = 20;
        boolean esMayor = x > y;
        boolean esMenor = x < y;
        boolean esIgual = x == y;

        System.out.println(x + " es mayor que " + y + ": " + esMayor);
        System.out.println(x + " es menor que " + y + ": " + esMenor);
        System.out.println(x + " es igual a " + y + ": " + esIgual);
        

    }

    public static void demostrarLogicos() {
        // TODO

        boolean esudiante = true;
        boolean tieneDescuento = false;
        
        boolean puedeComprar = esudiante && tieneDescuento;
        boolean puedeComprar2 = esudiante || tieneDescuento;

        System.out.println("Puede comprar con descuento: " + puedeComprar);
        System.out.println("Puede comprar sin descuento: " + puedeComprar2);
    }

    public static void demostrarAsignacionCompuesta() {
        // TODO

        int numero = 10;
        numero += 5; // numero ahora es 15
        numero -= 3; // numero ahora es 12
        numero *= 2; // numero ahora es 24
        numero /= 4; // numero ahora es 6
        System.out.println("El resultado final es: " + numero);
        System.out.println("El resultado final es: " + numero);
    }

    public static void demostrarOperadorTernario() {
        // TODO
        int edad = 18;
        String mensaje = (edad >= 18) ? "Eres mayor de edad" : "Eres menor de edad";
        System.out.println(mensaje);

        

    
    }
}