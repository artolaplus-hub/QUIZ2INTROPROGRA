/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizsemana11;

import java.util.Random;
import javax.swing.JOptionPane;

/**
 *
 * @author fabri
 */
public class TiendaAbarrotes {

    private String[] productos;
    private int[][] ventas;

    public TiendaAbarrotes(String[] productos, int[][] ventas) {
        this.productos = productos;
        this.ventas = ventas;
    }

    public String[] getProductos() {
        return productos;
    }

    public void setProductos(String[] productos) {
        this.productos = productos;
    }

    public int[][] getVentas() {
        return ventas;
    }

    public void setVentas(int[][] ventas) {
        this.ventas = ventas;
    }

    @Override
    public String toString() {
        return "TiendaAbarrotes{" + "productos=" + productos + ", ventas=" + ventas + '}';
    }

    public void pregProductos() {
        int cantProductos = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la cantidad de productos"));
        productos = new String[cantProductos];
        ventas = new int[7][cantProductos];
        for (int i = 0; i < cantProductos; i++) {
            productos[i] = JOptionPane.showInputDialog("Ingrese el nombre del producto " + (i + 1));
        }
    }

    public void ventasRandom() {

        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < productos.length; j++) {
                Random rventas = new Random();
                ventas[i][j] = rventas.nextInt(0, 10);
            }
        }
    }

   public void totalVentas() {
    int[] totalxprodu = new int[productos.length];

    for (int j = 0; j < productos.length; j++) {
        for (int i = 0; i < 7; i++) {
            totalxprodu[j] += ventas[i][j];
        }
    }

    String mensaje = "";
    for (int j = 0; j < productos.length; j++) {
        mensaje += productos[j] + ": " + totalxprodu[j] + "\n";
    }

    JOptionPane.showMessageDialog(null, mensaje);
}
    

    public void mostrarVentas() {

        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};

        String mensaje = "\n";
        for (int j = 0; j < productos.length; j++) {
            mensaje += productos[j] + "\n";
        }
        mensaje += "\n";

        for (int i = 0; i < 7; i++) {
            mensaje += dias[i] + "\n";
            for (int j = 0; j < productos.length; j++) {
                mensaje += ventas[i][j] + "\n";
            }
            mensaje += "\n";
        }

        JOptionPane.showMessageDialog(null, mensaje);
    }
}
