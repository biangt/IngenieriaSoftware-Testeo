package org.example;

public class Resta extends Operation {

    public Resta(float operando1, float operando2) {
        super(operando1, operando2);
    }

    @Override
    public float Calcular(){
        resultado = operando1 - operando2;
        return resultado;
    }
}
