package com.example.calculadora.interfaces;

import com.example.calculadora.core.OperacionInvalidaException;

public abstract class OperacionBinaria implements Operacion {
    @Override
    public int getCantidadOperandos() {
        return 2;
    }

    @Override
    public double ejecutar(int... operandos) throws OperacionInvalidaException {
        if (operandos == null || operandos.length != 2) {
            throw new IllegalArgumentException("La operación binaria requiere exactamente 2 operandos.");
        }
        
        // Verificación Dinámica Segregada (ISP)
        if (this instanceof Validable) {
            if (!((Validable) this).validar(operandos)) {
                throw new OperacionInvalidaException("Operandos inválidos para la operación: " + getSimbolo());
            }
        }
        
        return ejecutar(operandos[0], operandos[1]);
    }

    protected abstract double ejecutar(int a, int b);
}
