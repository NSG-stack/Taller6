package com.example.calculadora.operaciones.unarias;

import com.example.calculadora.interfaces.OperacionUnaria;
import com.example.calculadora.interfaces.Validable;

public class RaizCuadrada extends OperacionUnaria implements Validable {
    @Override
    public String getSimbolo() { return "sqrt"; }

    @Override
    public boolean validar(int... operandos) {
        return operandos[0] >= 0;
    }

    @Override
    protected double ejecutar(int a) {
        return Math.sqrt(a);
    }
}
