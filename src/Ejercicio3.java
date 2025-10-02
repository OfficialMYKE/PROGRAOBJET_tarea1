/*
Michael Carrillo
Ejercicio 3: Requisitos para el cuartel
Objetivo: Determinar si un estudiante cumple (≥18 años y altura ≥ 1.60 m).
Entradas: edad (int), altura (double).
Salida: “Cumple” o “No cumple”.
Reglas: edad y altura deben ser positivas.

 */

import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int edad;
        System.out.print("Ingrese su edad: ");
        edad = sc.nextInt();

        if (edad >= 18){
            System.out.print("CUMPLE, con la edad requerida" + System.lineSeparator()) ;
        }
        else {
            System.out.print("NO CUMPLE, con la edad requerida" + System.lineSeparator());
        }

        double altura;
        System.out.print("Ingrese su altura: ");
        altura = sc.nextDouble();
        if (altura >= 1.60){
            System.out.print("CUMPLE, con la altura requerida" + System.lineSeparator());
        }
        else {
          System.out.print("NO CUMPLE, con la altura requerida" + System.lineSeparator());
        }

    }
}
