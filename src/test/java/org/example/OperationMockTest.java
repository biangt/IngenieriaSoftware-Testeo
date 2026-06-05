package org.example;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class OperationMockTest {

    @Test
    public void testMockRetornaValorConfigurado() {
        // Creamos un mock de la clase abstracta Operation
        Operation operacionMock = Mockito.mock(Operation.class);

        // Le decimos qué debe devolver cuando llamen a Calcular()
        Mockito.when(operacionMock.Calcular()).thenReturn(15.0f);

        // Verificamos que devuelve lo que configuramos
        assertEquals(15.0f, operacionMock.Calcular());
    }

    @Test
    public void testMockVerificaQueSeLlamo() {
        Suma sumaMock = Mockito.mock(Suma.class);
        Mockito.when(sumaMock.Calcular()).thenReturn(10.0f);

        sumaMock.Calcular();

        // Verifica que Calcular() fue llamado exactamente 1 vez
        Mockito.verify(sumaMock, Mockito.times(1)).Calcular();
    }
}