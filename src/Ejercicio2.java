/*
Michael Carrillo
Ejercicio 2: Registro de clientes
Objetivo: Capturar datos de un cliente y mostrar ficha.
Entradas: cedula, nombres, telefono, email.
Salida: Ficha en consola.
Reglas: validar que los campos no estén vacíos.
*/
import com.sun.source.tree.WhileLoopTree;
import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String cedula =  "";
        while (cedula.isBlank()) {
         System.out.print("Ingrese su numero de cedula: ");
         cedula = sc.nextLine();
         if (cedula.isBlank()){
             System.out.print("El campo cedula esta vacio");
         }
        }

        String nombres = "";
        while (nombres.isBlank()) {
            System.out.print("Ingrese sus nombres: ");
            nombres = sc.nextLine();
            if (nombres.isBlank()){
                System.out.print("El campo nombre esta vacio");
            }
        }

        String telefono = "";
        while (telefono.isBlank()){
            System.out.print("Ingresu su numero de telefono: ");
            telefono = sc.nextLine();
            if (telefono.isBlank()){
                System.out.print("El campo numero de telefo esta vacio");
            }
        }

        String email = "";
        while (email.isBlank()){
            System.out.print("Ingrese su email: ");
            email = sc.nextLine();
            if (email.isBlank()){
                System.out.print("El campo email esta vacio");
            }
        }
        System.out.print("Cedula: " + cedula + System.lineSeparator());
        System.out.print("Nombres: "+ nombres + System.lineSeparator());
        System.out.print("Telefono: " + telefono + System.lineSeparator());
        System.out.print("Email: "+ email + System.lineSeparator());
    }
}
