package org.example;

public abstract class Operation {

    protected float operando1;
    protected float operando2;
    protected float resultado;

    public Operation(float operando1, float operando2) {
        this.operando1 = operando1;
        this.operando2 = operando2;
    }

    public abstract float Calcular();
}
