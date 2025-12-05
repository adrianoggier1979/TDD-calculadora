package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CalculadoraTest {

    Calculadora calculadora;

    @BeforeEach
    public void setUp() {
        calculadora = new Calculadora();
    }

    @Test
    public void somarDoisNumeros() {
        // Given
        Integer a = 4;
        Integer b = 6;

        // When
        Integer resultado = calculadora.somar(a, b);

        // Then
        Assertions.assertEquals(10, resultado);
    }

    @Test
    public void subtrairDoisNumeros() {
        // Given
        Integer a = 7;
        Integer b = 6;

        // When
        Integer resultado = calculadora.subtrair(a, b);

        // Then
        Assertions.assertEquals(1, resultado);
    }

    @Test
    public void multiplicarDoisNumeros() {
        // Given
        Integer a = 5;
        Integer b = 4;

        // When
        Integer resultado = calculadora.multiplicar(a, b);

        // Then
        Assertions.assertEquals(20, resultado);
    }

    @Test
    public void dividirDoisNumeros() {
        // Given
        Integer a = 6;
        Integer b = 3;

        // When
        Double resultado = calculadora.dividir(a, b);

        // Then
        Assertions.assertEquals(2.0, resultado);
    }

    @Test
    public void dividirPorZero() {
        // Given
        Integer a = 10;
        Integer b = 0;

        // When / Then
        Assertions.assertThrows(ArithmeticException.class, () -> {
            calculadora.dividir(a, b);
        });
    }
}
