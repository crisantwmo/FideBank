package com.mycompany.fidebank.modelo;

public class CuentaAhorros extends CuentaBancaria {
    private double tasaInteres;

    public CuentaAhorros(String numeroCuenta, String pin, double saldo, Cliente cliente, double tasaInteres) {
        super(numeroCuenta, pin, saldo, cliente);
        this.tasaInteres = tasaInteres;
    }

    public double getTasaInteres() { return tasaInteres; }

    @Override
    public String toString() {
        return super.toString() + "\nTasa Interés: " + (tasaInteres * 100) + "%";
    }
}