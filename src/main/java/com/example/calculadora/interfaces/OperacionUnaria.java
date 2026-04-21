package com.example.calculadora.interfaces;

import com.example.calculadora.core.OperacionInvalidaException;

public abstract class OperacionUnaria implements Operacion {
    @Override
    public int getCantidadOperandos() {
        return 1;
    }

    @Override
    public double ejecutar(int... operandos) throws OperacionInvalidaException {
        if (operandos == null || operandos.length != 1) {
            throw new IllegalArgumentException("La operación unaria requiere exactamente 1 operando.");
        }
        
        // Verificación Dinámica Segregada (ISP)
        if (this instanceof Validable) {
            if (!((Validable) this).validar(operandos)) {
                throw new OperacionInvalidaException("Operando inválido para la operación: " + getSimbolo());
            }
        }
        
        return ejecutar(operandos[0]);
    }

    protected abstract double ejecutar(int a);
}
