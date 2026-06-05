package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.Assert.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class SumaTest {
    Suma sumar;
    @org.junit.Before
    public void setUp() throws Exception {
        sumar = new Suma(8,4);
    }

    @org.junit.Test
    public void calcular() {
        assertEquals(12,sumar.Calcular());
    }

}