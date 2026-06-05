package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DivisionTest {

    @Test
    public void Calcular() {
        Division division= new Division(6, 3);
        assertEquals(2, division.Calcular(),0.01f);
    }


    @Test
    public void testDivisionPorCero() {
        Division division = new Division(10, 0);
        Assertions.assertTrue(Float.isNaN(division.Calcular()));
    }

    @Test
    public void testDivisionResultadoCero() {
        Division division = new Division(0, 5);
        assertEquals(0.0, division.Calcular(), 0.0001);
    }

    @Test
    public void testDivisionNegativa() {
        Division division = new Division(-10, 2);
        assertEquals(-5.0, division.Calcular(), 0.0001);
    }

    @Test
    public void testDivisionDecimal() {
        Division division = new Division(10, 4);
        assertEquals(2.5, division.Calcular(), 0.0001);
    }

}