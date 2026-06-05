package org.example;

import org.junit.Before;
import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.Assert.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class RestaTest {

    Resta restar;
    @Before
    public void setUp() throws Exception {
        restar = new Resta(20,55);
    }

    @Test
    public void calcular() {

        assertEquals(-35,restar.Calcular());
    }

}