package com.example;

public class VariablesYConstantes {
    public static void demostrarDeclaracionAsignacion() {        
        // TODO

        int edad = 43;

        Double Estatura = 1.75;

        System.out.print("La edad es: " +edad + " y la estatura es: " +Estatura);
        
        
    }

    public static void demostrarConvencionesNombres() {
        // TODO

        String CasaLaca = "Casa Laca";
        String nombreCompleto = "Juan Pérez";
        int DireccionVivienda = 123;
        System.out.print("La casa es: " + CasaLaca + "La direccion es: " + DireccionVivienda + " y el nombre completo es: " + nombreCompleto);
    }

    public static void demostrarConstantes() {
        // TODO

        // SCREAMING_SNAKE_CASE es la convención para nombrar constantes en Java
        final Double PI = 3.1416;
        System.out.print("El valor de PI es: " + PI);
    }
}