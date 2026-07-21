/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;
import java.sql.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import modelo.Factura;
/**
 *
 * @author sebaa
 */
public class FacturaControlador {
     private Connection conectado;
    private CallableStatement ejecutar;

    public ArrayList<String[]> obtenerProductos() {
        ArrayList<String[]> lregistros = new ArrayList<>();
        try {
            String sentenciasSQL = "select *from productos;";
            ejecutar = conectado.prepareCall(sentenciasSQL);
            ResultSet res = ejecutar.executeQuery();

            while (res.next()) {
                String[] listaProductos = new String[3];
                listaProductos[0] = res.getInt("id_producto") + "";
                listaProductos[1] = res.getString("nombre");
                listaProductos[2] = res.getDouble("precio") + "";
                lregistros.add(listaProductos);
            }
            ejecutar.close();
            conectado.close();
            return lregistros;
        } catch (SQLException e) {
            System.out.println("------" + e);
        }
        return lregistros;
    }

    public void insertarFactura(Factura f) {
        try {
            String sentenciasSQL = "INSERT INTO facturas (id_cliente, fecha, subtotal, descuento, total) VALUES ("
                    + f.getCliente().getId() + ",'"
                    + f.getFecha().toString() + "',"
                    + f.calcularSubtotalAcumulado() + ","
                    + f.calcularDescuento() + ","
                    + f.calcularTotalNeto() + ");";

            ejecutar = conectado.prepareCall(sentenciasSQL);
            int res = ejecutar.executeUpdate();

            if (res > 0) {
                JOptionPane.showMessageDialog(null, "Factura Registrada con éxito");
                ejecutar.close();
            } else {
                JOptionPane.showMessageDialog(null, "La Factura no ha sido registrada");
            }
            conectado.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Comuníquese con el Administrador para solicitar ayuda");
            System.out.println("------" + e);
        }
    }
}
