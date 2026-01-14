package com.mycompany.fidebank.main;

import com.mycompany.fidebank.logica.Cajero;
import com.mycompany.fidebank.logica.ServidorBanco;
import GUI.VentanaMenuPrincipal;

/**
 *
 * @author keny
 */

public class FideBank {
    public static VentanaMenuPrincipal menuPrincipal;

    public static void main(String[] args) {
        Cajero cajero = new Cajero();
        cajero.cargarClientesDesdeDB();

        ServidorBanco servidor = new ServidorBanco(cajero, null);
        servidor.setDaemon(false);
        servidor.start();

        java.awt.EventQueue.invokeLater(() -> {
            menuPrincipal = new VentanaMenuPrincipal(cajero);
            menuPrincipal.setVisible(true);
        });
    }
}