package com.example.calculadora.core;

import com.example.calculadora.interfaces.Operacion;
import com.example.calculadora.interfaces.Validable;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class MotorCalculadora {
    private final Map<String, Operacion> operaciones = new HashMap<>();

    public void registrarOperacion(Operacion op) {
        operaciones.put(op.getSimbolo(), op);
    }

    public boolean sonOperandosValidos(String simbolo, int... operandos) {
        Operacion op = operaciones.get(simbolo);
        if (op == null) return false;
        
        // ISP Aplicado: El motor pregunta si la operación requiere ser validada
        if (op instanceof Validable) {
            return ((Validable) op).validar(operandos);
        }
        
        // Si no implementa Validable, asumimos matemáticamente que cualquier número es válido
        return true;
    }

    public double calcular(String simbolo, int... operandos) throws OperacionInvalidaException {
        Operacion op = operaciones.get(simbolo);
        if (op == null) throw new OperacionInvalidaException("Operación no soportada: " + simbolo);
        return op.ejecutar(operandos);
    }

    public int obtenerCantidadOperandos(String simbolo) {
        Operacion op = operaciones.get(simbolo);
        if (op == null) throw new IllegalArgumentException("Operación no soportada: " + simbolo);
        return op.getCantidadOperandos();
    }

    public boolean existeOperacion(String simbolo) {
        return operaciones.containsKey(simbolo);
    }

    public Set<String> obtenerSimbolosSoportados() {
        return operaciones.keySet();
    }
}
