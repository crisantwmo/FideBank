package com.mycompany.fidebank.logica;

import com.mycompany.fidebank.persistencia.ConexionDB;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ServidorBanco extends Thread {
    private Cajero cajero;
    private int puerto = 5005;

    public ServidorBanco(Cajero cajero, Object o) {
        this.cajero = cajero;
    }

    @Override
    public void run() {
        try (ServerSocket servidor = new ServerSocket(puerto)) {
            System.out.println("[SERVER] Servidor escuchando en puerto " + puerto + "...");

            while (true) {
                try (Socket cliente = servidor.accept();
                     BufferedReader entrada = new BufferedReader(new InputStreamReader(cliente.getInputStream()))) {
                    
                    String trama = entrada.readLine();
                    if (trama != null) {
                        System.out.println("[SERVER] Trama recibida: " + trama);
                        procesarTrama(trama);
                    }
                } catch (Exception e) {
                    System.err.println("[SERVER] Error con cliente: " + e.getMessage());
                }
            }
        } catch (Exception e) {
            System.err.println("[SERVER] Error fatal: " + e.getMessage());
        }
    }

    private void procesarTrama(String trama) {
        try {
            String[] partes = trama.split("\\|");
            String operacion = partes[0];

            if (operacion.equals("DEPOSITO")) {
                String numCuenta = partes[1];
                double monto = Double.parseDouble(partes[2]);

                // 1. Actualizar en memoria (Cajero)
                boolean exito = cajero.depositar(numCuenta, monto);

                // 2. Actualizar en Base de Datos
                if (exito) {
                    actualizarSaldoEnDB(numCuenta, monto);
                    System.out.println("[SERVER] Depósito exitoso para " + numCuenta + " por ₡" + monto);
                }
            }
        } catch (Exception e) {
            System.err.println("[SERVER] Error al procesar trama: " + e.getMessage());
        }
    }

    private void actualizarSaldoEnDB(String numCuenta, double monto) {
        String sql = "UPDATE Cuentas SET saldo = saldo + ? WHERE numero_cuenta = ?";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setDouble(1, monto);
            pstmt.setString(2, numCuenta);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("[SERVER] Error SQL: " + e.getMessage());
        }
    }
}