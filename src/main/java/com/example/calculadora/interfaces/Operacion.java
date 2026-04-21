package com.example.calculadora.interfaces;

import com.example.calculadora.core.OperacionInvalidaException;

public interface Operacion {
    String getSimbolo();
    int getCantidadOperandos();
    
    // Contrato de Ejecución puro
    double ejecutar(int... operandos) throws OperacionInvalidaException;
}
