package com.calculadora;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class AppTest {
    @Test
    public void testeSomar() {
        // Verifica se 2 + 3 e igual a 5
        assertEquals(5.0, App.somar(2, 3), 0.001);
    }

    @Test
    public void testeMultiplicar() {
        // Verifica se 4 * 2 e igual a 8
        assertEquals(8.0, App.multiplicar(4, 2), 0.001);
    }

    // Falha proposital
    @Test
    public void testeDividir() {
        // Assume valor errado propositalmente
        assertEquals(2.0, App.dividir(15, 3), 0.001);
    }
}
