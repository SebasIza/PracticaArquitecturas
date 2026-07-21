/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author sebaa
 */
public class CRegular extends Cliente {

     public CRegular() {
        super();
    }

    public CRegular(int id, String nombre, String email, String telefono) {
        super(id, nombre, email, telefono);
    }

    @Override
    public double calcularDescuento(double subtotal) {
        // Aplica 5% si supera $1000, si no 0%
        if (subtotal > 1000.0) {
            return subtotal * 0.05;
        }
        return 0.0;
    }
}
