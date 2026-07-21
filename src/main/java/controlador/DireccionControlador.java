/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import com.mycompany.practicaarquitecturas.modelo.Direccion;
import com.mycompany.practicaarquitecturas.modelo.Pais;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author sebaa
 */
public class DireccionControlador {
    //INSTANCIAR LA CONEXIÓN A LA BASE DE DATOS
    ConexionBDD conectar = new ConexionBDD();
    //CLASE QUE ME PERMITA CONECTARME DIRECTAMENTE A MYSQL
    Connection conectado = (Connection) conectar.conectar();
    //CLASE QUE ME PERMITE EJECUTAR MI SENTENCIA SQL
    PreparedStatement ejecutar;
    //OBTENER RESULTADOS DE LA CONSULTA
    ResultSet resultado;

    //MÉTODOS DE TRANSACCIONABILIDAD
    public void insertarDireccion(Direccion d, String nombrePais) { // recibe dos cosas; calle,ciudad,codpostal | pais texto
        //1.- UTILIZAR EXCEPCIÓN
        try {//LANZAR TESTEAR UN CONJUNTO DE CÓDIGO 
              String sentenciaSQL = "INSERT INTO direcciones(calle, ciudad, codPostal, idPais) values "
                      + "('" + d.getCalle() + "','" + d.getCiudad() + "'," + d.getCodPostal() + ","
                      + "(select idPais from paises where nombre = '" + nombrePais + "'));";
                      //saca call,ciudad y codpostal de objeto d
                      //idPais hace una subconsulta busca el pais nombre que coincida con nombrePais
            ejecutar = conectado.prepareCall(sentenciaSQL);
            //TODA INSERCIÓN DEVUELVE UN ESTADO >0 CUANDO FUE FAVORABLE Y MENOR A O CUANDO NO SE REALIZÓ 
            //digamos con un resultSet sacaria un forma de lista de la tabla y devuelve en columnas
            //resultSet res = get.String Cedula
            //while (res.next())
            int res = ejecutar.executeUpdate();
            if (res > 0) {
                JOptionPane.showMessageDialog(null, 
                        "Direccion Creado con éxito");
                ejecutar.close();
            } else {
                JOptionPane.showMessageDialog(null, 
                        "La direccion no ha sido creado,"
                        + " revise que los datos ingresados sean correctos");
            }
            conectado.close();

        } catch (SQLException e) {
            //CAPTURAR PARA DARLE UN TRATAMIENTO 
            JOptionPane.showMessageDialog(null, 
                    "Comuniquese con el Administrador para solicitar ayuda");
            System.out.println("---------------" + e);
        }
        
    }
    
    public ArrayList<String[]> obtenerDirecciones() {
        ArrayList<String[]> lregistros = new ArrayList<>(); //lista vacia donde va a guardar todas las direcciones.
        try {
            String sentenciaSQL = "select d.idDireccion, d.calle, d.ciudad, d.codPostal, p.nombre "
                    + "from direcciones d join paises p on d.idPais = p.idPais;";
                    //Dos tablas que se conectan con el idPais FK
            ejecutar = conectado.prepareCall(sentenciaSQL);
            ResultSet res = ejecutar.executeQuery();
            
            while (res.next()) {
                String[] listaDirecciones = new String[5];
                //Si hay una fila más sigue y crea un casilla nueva de 5 espacios
                //cada vez que el ciclo da una vuelta, se crea una caja distinta.
                listaDirecciones[0] = res.getInt("idDireccion") + "";
                listaDirecciones[1] = res.getString("calle");
                listaDirecciones[2] = res.getString("ciudad");
                listaDirecciones[3] = res.getInt("codPostal") + "";
                listaDirecciones[4] = res.getString("nombre");
                lregistros.add(listaDirecciones);
                //lo guarda en una lista grande
                }
            ejecutar.close();
            conectado.close();
            return lregistros;
        } catch (SQLException e) {
            System.out.println("------" + e);
        }
            return lregistros;
    }   
    
       
    public void actualizarDireccion(Direccion d, String nombrePais, int idDireccion) {
                //recibe el objeto d  con datos nuevos, nombrePais y el idDireccion para saber cual fila actualizar
        try {    
//            String nuevaCalle = JOptionPane.showInputDialog("Ingrese el nuevo nombre del Pais");
//            String nuevaDireccion = JOptionPane.showInputDialog("Ingrese el nuevo nombre del Pais");
//            String nuevoCodPostal = JOptionPane.showInputDialog("Ingrese el nuevo nombre de la capital");
              String sentenciaSQL = "update direcciones set calle = '" + d.getCalle() + "', ciudad = '" + d.getCiudad()
                + "', codPostal = " + d.getCodPostal() + ", idPais = (select idPais from paises where nombre = '" + nombrePais + "')"
                + " where idDireccion = " + idDireccion + ";";
              //el idPais busca con un subconsulta pero solo en la fila done idDireccion coincida
            ejecutar = conectado.prepareCall(sentenciaSQL);
            int res = ejecutar.executeUpdate();
            if (res > 0){
                JOptionPane.showMessageDialog(null, "Direccion acualizado con exito");
            }
            else {
                JOptionPane.showMessageDialog(null, "La direccion no se actualizo");
            }
            ejecutar.close();
            conectado.close();
        } catch (SQLException e) {
            System.out.println("-------" + e);
        } 
    }
    

    
    public void eliminarDireccion(int idDireccion) {
        try {
            String sentenciaSQL = "delete from direcciones where idDireccion = " + idDireccion + ";";
            //Borra la fila que coincida con ese id
            ejecutar = conectado.prepareCall(sentenciaSQL);
            int res = ejecutar.executeUpdate();
            if (res > 0){
            JOptionPane.showMessageDialog(null, "La direccion ha sido eliminado");
            }
            else {
            JOptionPane.showMessageDialog(null, "La direccion no se ha eliminado");
            }
        ejecutar.close();
        conectado.close();
        }catch (SQLException e) {
            System.out.println("------" + e);
        } 
        
    }
    
    
    public String elegirDireccion() {
    DireccionControlador dc = new DireccionControlador();
    ArrayList<String[]> ldirecciones = dc.obtenerDirecciones();
    //Trae todas las direcciones
    Object[] listaDirecciones = new Object[ldirecciones.size()];
    //Crea un arreglo vacio del mismo tamaño que la lista de direcciones.
    //Recorre cada dirección y arma un texto tipo "1 - Av. Colombia, Ibarra" 
    //(id - calle, ciudad), guardándolo en el arreglo.

    int i = 0; //contador
    for (String[] direccion : ldirecciones) {
        listaDirecciones[i] = direccion[0] + " - " + direccion[1] + ", " + direccion[2];
        i++;
    }

    String seleccion = (String) JOptionPane.showInputDialog(null,
            "Seleccione la dirección",
            "Lista de Direcciones",
            JOptionPane.QUESTION_MESSAGE,
            null,
            listaDirecciones,
            listaDirecciones[0]);

    return seleccion;
}
    
    
}
