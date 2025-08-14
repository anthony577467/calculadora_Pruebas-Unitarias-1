package com.example.calculadora;



public class Calculadora {

    public int sumar(int a, int b) {
        return a + b;
    }

    public int restar(int a, int b) {
        return a - b;
    }

    public int multiplicar(int a, int b) {
        return a * b;
    }

    public double porcentaje(int parte, int total) {
        if (total == 0) {
            throw new ArithmeticException("El total no puede ser cero");
        }
        return (parte * 100.0) / total;
    }

    public double raizCuadrada(double x) {
        if (x < 0) {
            throw new IllegalArgumentException("No se puede calcular raíz de número negativo");
        }
        return Math.sqrt(x);
    }
}
