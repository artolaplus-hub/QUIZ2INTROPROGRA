/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package quizsemana11;

/**
 *
 * @author fabri
 */
public class QuizSemana11 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         TiendaAbarrotes tienda = new TiendaAbarrotes(null, null);
        
        tienda.pregProductos();
        tienda.ventasRandom();
        tienda.mostrarVentas();
        tienda.totalVentas();
    } 
}
