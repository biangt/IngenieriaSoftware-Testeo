package org.example;

import org.junit.Before;
import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.Assert.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MultiplicacionTest {
    Multiplicacion multiplicacion;
    @Before
    public void setUp() throws Exception {
        multiplicacion = new Multiplicacion(3,6);
    }

    @Test
    public void calcular() {
        assertEquals(18,multiplicacion.Calcular());
    }

}