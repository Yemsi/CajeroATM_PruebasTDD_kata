package com.atm.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {

    @Test
    void sumaDosNumeros() {
        Calculator calc = new Calculator();
        int resultado = calc.sumar(2, 3);
        assertEquals(5, resultado);
    }
}

