package org.example;

public class Division extends Operation{

    public Division(float operando1, float operando2) {
        super(operando1, operando2);
    }

    @Override
    public float Calcular(){
        try {
            if (operando2 != 0) {
                resultado = operando1 / operando2;
            } else {
                throw new ArithmeticException("Error: No se puede dividir entre cero.");
            }
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
            resultado = Float.NaN;
        }
        return resultado;
    }

}
