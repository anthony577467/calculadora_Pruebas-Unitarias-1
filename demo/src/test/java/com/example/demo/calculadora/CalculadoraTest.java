package com.example.demo.calculadora;

import com.example.calculadora.Calculadora;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculadoraTest {

    private final Calculadora calc = new Calculadora();

    // ----- Resta -----
    @Test
    void testRestarPositivos() {
        System.out.println("Probando resta de positivos: 10 - 5");
        int esperado = 5;
        int obtenido = calc.restar(10, 5);
        System.out.println("Esperado: " + esperado + " | Obtenido: " + obtenido);
        assertEquals(esperado, obtenido);
    }

    @Test
    void testRestarNegativos() {
        System.out.println("Probando resta con negativos: -5 - (-3)");
        int esperado = -2;
        int obtenido = calc.restar(-5, -3);
        System.out.println("Esperado: " + esperado + " | Obtenido: " + obtenido);
        assertEquals(esperado, obtenido);
    }

    // ----- Multiplicación -----
    @Test
    void testMultiplicarPorCero() {
        System.out.println("Probando multiplicación por cero: 7 * 0");
        int esperado = 0;
        int obtenido = calc.multiplicar(7, 0);
        System.out.println("Esperado: " + esperado + " | Obtenido: " + obtenido);
        assertEquals(esperado, obtenido);
    }

    @Test
    void testMultiplicarNegativos() {
        System.out.println("Probando multiplicación de negativos: -4 * -5");
        int esperado = 20;
        int obtenido = calc.multiplicar(-4, -5);
        System.out.println("Esperado: " + esperado + " | Obtenido: " + obtenido);
        assertEquals(esperado, obtenido);
    }

    // ----- Porcentaje -----
    @Test
    void testPorcentajeNormal() {
        System.out.println("Probando porcentaje: (50, 200)");
        double esperado = 25.0;
        double obtenido = calc.porcentaje(50, 200);
        System.out.println("Esperado: " + esperado + " | Obtenido: " + obtenido);
        assertEquals(esperado, obtenido);
    }

    @Test
    void testPorcentajeConTotalCero() {
        System.out.println("Probando porcentaje con total = 0");
        assertThrows(ArithmeticException.class, () -> calc.porcentaje(10, 0));
    }

    // ----- Raíz Cuadrada (Extra) -----
    @Test
    void testRaizCuadradaNormal() {
        System.out.println("Probando raíz cuadrada de 16");
        double esperado = 4.0;
        double obtenido = calc.raizCuadrada(16);
        System.out.println("Esperado: " + esperado + " | Obtenido: " + obtenido);
        assertEquals(esperado, obtenido);
    }

    @Test
    void testRaizCuadradaNegativa() {
        System.out.println("Probando raíz cuadrada de -9 (debe lanzar excepción)");
        assertThrows(IllegalArgumentException.class, () -> calc.raizCuadrada(-9));
    }
}
