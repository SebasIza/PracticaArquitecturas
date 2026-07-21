/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package modelo;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author sebaa
 */
public class Factura {
    private int idFactura;
    private LocalDate fecha;
    private Cliente cliente;
    private List<DetalleFactura> detalles;

    public Factura() {
        this.detalles = new ArrayList<>();
        this.fecha = LocalDate.now();
    }

    public Factura(int idFactura, Cliente cliente) {
        this.idFactura = idFactura;
        this.cliente = cliente;
        this.fecha = LocalDate.now();
        this.detalles = new ArrayList<>();
    }

    public int getIdFactura() { return idFactura; }
    public void setIdFactura(int idFactura) { this.idFactura = idFactura; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public List<DetalleFactura> getDetalles() { return detalles; }
    public void setDetalles(List<DetalleFactura> detalles) { this.detalles = detalles; }

    public void agregarDetalle(DetalleFactura detalle) {
        this.detalles.add(detalle);
    }

    public double calcularSubtotalAcumulado() {
        double subtotalGeneral = 0.0;
        for (DetalleFactura d : detalles) {
            subtotalGeneral += d.getSubtotal();
        }
        return subtotalGeneral;
    }

    public double calcularDescuento() {
        if (cliente != null) {
            return cliente.calcularDescuento(calcularSubtotalAcumulado());
        }
        return 0.0;
    }

    public double calcularTotalNeto() {
        return calcularSubtotalAcumulado() - calcularDescuento();
    }
}
