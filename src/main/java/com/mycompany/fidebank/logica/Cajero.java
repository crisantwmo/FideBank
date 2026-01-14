package com.mycompany.fidebank.logica;

import com.mycompany.fidebank.modelo.Cliente;
import com.mycompany.fidebank.modelo.CuentaBancaria;
import com.mycompany.fidebank.persistencia.ConexionDB;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Cajero {

    private List<Cliente> listaClientes = new ArrayList<>();
    private List<CuentaBancaria> listaCuentas = new ArrayList<>();

    public void cargarClientesDesdeDB() {
        listaClientes.clear();
        listaCuentas.clear();
        try (Connection conn = ConexionDB.conectar()) {
            if (conn == null) return;
            String sql = "SELECT cl.id, cl.nombre, cu.numero_cuenta, cu.pin, cu.saldo " +
                         "FROM CLIENTES cl JOIN CUENTAS cu ON cl.id = cu.cliente_id";
            try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
                while (rs.next()) {
                    Cliente cliente = new Cliente(String.valueOf(rs.getInt("id")), rs.getString("nombre"));
                    CuentaBancaria cuenta = new CuentaBancaria(
                        rs.getString("numero_cuenta"), rs.getString("pin"), 
                        rs.getDouble("saldo"), cliente
                    );
                    listaClientes.add(cliente);
                    listaCuentas.add(cuenta);
                }
                System.out.println("Carga exitosa. Cuentas: " + listaCuentas.size());
            }
        } catch (SQLException e) {
            System.err.println("Error carga DB: " + e.getMessage());
        }
    }

    public CuentaBancaria validarAcceso(String numero, String pin) {
        for (CuentaBancaria c : listaCuentas) {
            if (c.getNumeroCuenta().equals(numero) && c.getPin().equals(pin)) return c;
        }
        return null;
    }

    public boolean depositar(String numeroCuenta, double monto) {
        for (CuentaBancaria c : listaCuentas) {
            if (c.getNumeroCuenta().equals(numeroCuenta)) {
                c.setSaldo(c.getSaldo() + monto);
                return true;
            }
        }
        return false;
    }

    public boolean transferir(String origen, String destino, double monto) {
        CuentaBancaria co = buscarCuenta(origen);
        CuentaBancaria cd = buscarCuenta(destino);
        if (co != null && cd != null && co.getSaldo() >= monto) {
            co.setSaldo(co.getSaldo() - monto);
            cd.setSaldo(cd.getSaldo() + monto);
            return true;
        }
        return false;
    }

    private CuentaBancaria buscarCuenta(String numero) {
        for (CuentaBancaria c : listaCuentas) {
            if (c.getNumeroCuenta().equals(numero)) return c;
        }
        return null;
    }

    public void registrarCliente(Cliente c) { this.listaClientes.add(c); }
    public List<Cliente> getClientes() { return listaClientes; }
    public List<CuentaBancaria> getListaCuentas() { return listaCuentas; }
}