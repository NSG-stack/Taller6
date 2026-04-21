package com.example.calculadora.operaciones.binarias;

import com.example.calculadora.interfaces.OperacionBinaria;

public class Multiplicacion extends OperacionBinaria {
    @Override
    public String getSimbolo() { return "*"; }

    @Override
    protected double ejecutar(int a, int b) {
        return a * b;
    }
}
