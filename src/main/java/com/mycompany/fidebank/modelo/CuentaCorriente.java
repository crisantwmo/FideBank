package com.mycompany.fidebank.modelo;

public class CuentaCorriente extends CuentaBancaria {
    public CuentaCorriente(String numeroCuenta, String pin, double saldo, Cliente cliente) {
        super(numeroCuenta, pin, saldo, cliente);
    }
}