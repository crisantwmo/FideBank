package com.mycompany.fidebank.modelo;

public class CuentaBancaria {
    protected String numeroCuenta;
    protected String pin;
    protected double saldo;
    protected Cliente cliente;

    public CuentaBancaria(String numeroCuenta, String pin, double saldo, Cliente cliente) {
        this.numeroCuenta = numeroCuenta;
        this.pin = pin;
        this.saldo = saldo;
        this.cliente = cliente;
    }

    public String getNumeroCuenta() { return numeroCuenta; }
    public String getPin() { return pin; }
    public double getSaldo() { return saldo; }
    public void setSaldo(double saldo) { this.saldo = saldo; }
    public Cliente getCliente() { return cliente; }

    @Override
    public String toString() {
        return "Titular: " + (cliente != null ? cliente.getNombre() : "N/A") + 
               "\nNo. Cuenta: " + numeroCuenta + 
               "\nSaldo Disponible: $" + saldo;
    }
}