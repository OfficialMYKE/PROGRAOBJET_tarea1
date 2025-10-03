/*
Michael Carrillo
Ejercicio 1: Registro de inventarios de plásticos
Objetivo: Registrar producto plástico y calcular valor total de stock.
*/

import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el nombre del producto plastico: ");
        String producto = sc.nextLine();
        System.out.print("Ingrese el valor del producto: ");
        float valor = sc.nextFloat();

        float IVA = (float) (valor * 0.15);
        float valor_final = valor + IVA;

        System.out.print("Producto: " +producto + System.lineSeparator()+ "Valor Total: " +valor_final);
        sc.close();

        /*Comentario = Holaaaaaaaaaaa 3/10/26*/
    }
}
