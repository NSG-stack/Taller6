package com.example.calculadora.app;

import com.example.calculadora.core.MotorCalculadora;
import com.example.calculadora.operaciones.binarias.*;
import com.example.calculadora.operaciones.unarias.*;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        MotorCalculadora calculadora = new MotorCalculadora();
        
        calculadora.registrarOperacion(new Suma());
        calculadora.registrarOperacion(new Resta());
        calculadora.registrarOperacion(new Multiplicacion());
        calculadora.registrarOperacion(new Division());
        calculadora.registrarOperacion(new RaizCuadrada());
        calculadora.registrarOperacion(new LogaritmoNatural());

        Scanner scanner = new Scanner(System.in);
        System.out.println("--- Calculadora SoLiD (Refactorización LSP Absoluta) ---");
        System.out.println("Operaciones soportadas: " + calculadora.obtenerSimbolosSoportados());
        System.out.println("Escribe 'salir' para terminar.");

        while (true) {
            System.out.print("\nIngrese la operación " + calculadora.obtenerSimbolosSoportados() + " o 'salir': ");
            String op = scanner.next();

            if (op.equalsIgnoreCase("salir")) {
                System.out.println("Saliendo de la calculadora...");
                break;
            }

            try {
                if (calculadora.existeOperacion(op)) {
                    int cantidadOperandos = calculadora.obtenerCantidadOperandos(op);
                    int[] operandos = new int[cantidadOperandos];
                    
                    for (int i = 0; i < cantidadOperandos; i++) {
                        System.out.print("Ingrese el operando " + (i + 1) + " (entero): ");
                        operandos[i] = scanner.nextInt();
                    }
                    
                    if (calculadora.sonOperandosValidos(op, operandos)) {
                        double resultado = calculadora.calcular(op, operandos);
                        System.out.println("Resultado: " + resultado);
                    } else {
                        System.out.println("Los operandos ingresados no son válidos para la operación '" + op + "'. Revisa las reglas matemáticas.");
                    }
                } else {
                    System.out.println("Operación no reconocida. Intente de nuevo.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Por favor ingrese números enteros válidos.");
                scanner.nextLine(); // Limpiar el buffer
            } catch (Exception e) {
                System.out.println("Error del sistema: " + e.getMessage());
            }
        }
        scanner.close();
    }
}
