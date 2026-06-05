package org.example;

public class Multiplicacion extends Operation{

    public Multiplicacion(float operando1, float operando2) {
        super(operando1, operando2);
    }

    @Override
    public float Calcular(){
        resultado = operando1 * operando2;
        return resultado;
    }
}
