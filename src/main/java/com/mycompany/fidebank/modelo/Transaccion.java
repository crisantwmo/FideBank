package com.mycompany.fidebank.modelo;

import java.io.Serializable;
import java.util.Date;

public class Transaccion implements Serializable {
    private static final long serialVersionUID = 1L;

    public enum Tipo { RETIRO, DEPOSITO, TRANSFERENCIA }

    private Tipo tipo;
    private String cuentaOrigen;  
    private String cuentaDestino; 
    private double monto;
    private Date fecha;
    private String descripcion;

    public Transaccion(Tipo tipo, String cuentaOrigen, String cuentaDestino, double monto, String descripcion) {
        this.tipo = tipo;
        this.cuentaOrigen = cuentaOrigen;
        this.cuentaDestino = cuentaDestino;
        this.monto = monto;
        this.descripcion = descripcion;
        this.fecha = new Date();
    }

    public String imprimirComprobante() {
        return "--- COMPROBANTE DE TRANSACCIÓN ---\n" +
               "Fecha: " + fecha + "\n" +
               "Tipo: " + tipo + "\n" +
               "Cuenta: " + cuentaOrigen + "\n" +
               (cuentaDestino != null ? "Destino: " + cuentaDestino + "\n" : "") +
               "Monto: ₡" + monto + "\n" +
               "Descripción: " + descripcion + "\n" +
               "----------------------------------";
    }

    @Override
    public String toString() {
        return String.format("[%s] %s: ₡%.2f (%s)", fecha, tipo, monto, descripcion);
    }
}