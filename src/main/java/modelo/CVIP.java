/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author sebaa
 */
public class CVIP extends Cliente{
    private double porcentajeFidelidad;

    public CVIP() {
        super();
    }

    public CVIP(int id, String nombre, String email, String telefono, double porcentajeFidelidad) {
        super(id, nombre, email, telefono);
        this.porcentajeFidelidad = porcentajeFidelidad;
    }

    public double getPorcentajeFidelidad() { return porcentajeFidelidad; }
    public void setPorcentajeFidelidad(double porcentajeFidelidad) { this.porcentajeFidelidad = porcentajeFidelidad; }

    @Override
    public double calcularDescuento(double subtotal) {
        // Aplica descuento según su porcentaje de fidelidad
        return subtotal * (this.porcentajeFidelidad / 100.0);
    }

}