package org.example;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese el primer operando:");
        float operando1 = scanner.nextFloat();

        System.out.println("Ingrese el segundo operando:");
        float operando2 = scanner.nextFloat();

        System.out.println("Seleccione la operación:\n 1. para Suma\n 2. para División\n 3. para Resta\n 4. para Multiplicacion\n");
        int operacion = scanner.nextInt();

        Operation op = null;
        switch (operacion) {
            case 1:
                op = new Suma(operando1, operando2);
                break;
            case 2:
                op = new Division(operando1, operando2);
                break;
            case 3:
                op = new Resta(operando1, operando2);
                break;
            case 4:
                op = new Multiplicacion(operando1, operando2);
                break;
            default:
                System.out.println("Operación no válida");
                System.exit(0);
        }

        float resultado = op.Calcular();
        System.out.println("El resultado es: " + resultado);

        scanner.close();




    }
}