package org.example;

public class Suma extends Operation {


    public Suma(float operando1, float operando2) {
       super(operando1,operando2);
    }

    @Override
    public float Calcular(){
        resultado = operando1 + operando2;
        return resultado;
    }





}
