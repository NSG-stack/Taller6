package com.example.calculadora.operaciones.binarias;

import com.example.calculadora.interfaces.OperacionBinaria;
import com.example.calculadora.interfaces.Validable;

public class Division extends OperacionBinaria implements Validable {
    @Override
    public String getSimbolo() { return "/"; }

    @Override
    public boolean validar(int... operandos) {
        return operandos[1] != 0;
    }

    @Override
    protected double ejecutar(int a, int b) {
        return (double) a / b;
    }
}
