/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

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
public class PaisControlador {
   //INSTANCIAR LA CONEXIÓN A LA BASE DE DATOS
    ConexionBDD conectar = new ConexionBDD();
    //CLASE QUE ME PERMITA CONECTARME DIRECTAMENTE A MYSQL
    Connection conectado = (Connection) conectar.conectar();
    //CLASE QUE ME PERMITE EJECUTAR MI SENTENCIA SQL
    PreparedStatement ejecutar;
    //OBTENER RESULTADOS DE LA CONSULTA
    ResultSet resultado;

    //MÉTODOS DE TRANSACCIONABILIDAD
    public void insertarPais(Pais p) {
        //1.- UTILIZAR EXCEPCIÓN
        try {//LANZAR TESTEAR UN CONJUNTO DE CÓDIGO 
            String sentenciaSQL = "INSERT INTO Paises(nombre,capital)values "
                    + "('" + p.getNombre() + "','" + p.getCapital() + "');";
            ejecutar = conectado.prepareCall(sentenciaSQL);
            //TODA INSERCIÓN DEVUELVE UN ESTADO >0 CUANDO FUE FAVORABLE Y MENOR A O CUANDO NO SE REALIZÓ 
            //digamos con un resultSet sacaria un forma de lista de la tabla y devuelve en columnas
            //resultSet res = get.String Cedula
            //while (res.next())
            int res = ejecutar.executeUpdate();
            if (res > 0) {
                JOptionPane.showMessageDialog(null, 
                        "País Creado con éxito");
                ejecutar.close();
            } else {
                JOptionPane.showMessageDialog(null, 
                        "El País no ha sido creado,"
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
    
    public ArrayList<String[]> obtenerPaises() {
        ArrayList<String[]> lregistros = new ArrayList<>();
        try {
            String sentenciaSQL = "select *from paises;";
            ejecutar = conectado.prepareCall(sentenciaSQL);
            ResultSet res = ejecutar.executeQuery();
            //String[] listaPaises = new String[3];
            
            while (res.next()) {
                String[] listaPaises = new String[3];
                //cada vez que el ciclo da una vuelta, se crea una caja distinta.
                listaPaises[0] = res.getInt("idPais") + "";
                listaPaises[1] = res.getString("nombre");
                listaPaises[2] = res.getString("capital");
                lregistros.add(listaPaises);
            }
            ejecutar.close();
            conectado.close();
            return lregistros;
        } catch (SQLException e) {
            System.out.println("------" + e);
        }
            return lregistros;
    }   
    
       
    public void actualizarPais(String nombre) {
        try {    
            String nuevoPais = JOptionPane.showInputDialog("Ingrese el nuevo nombre del Pais");
            String nuevaCapital = JOptionPane.showInputDialog("Ingrese el nuevo nombre de la capital");
            String sentenciaSQL = "update paises set nombre = '" + nuevoPais + "', capital = '"  + nuevaCapital + "' where nombre = '" + nombre + "' ;";    
            ejecutar = conectado.prepareCall(sentenciaSQL);
            int res = ejecutar.executeUpdate();
            if (res > 0){
                JOptionPane.showMessageDialog(null, "Pais acualizado con exito");
            }
            else {
                JOptionPane.showMessageDialog(null, "El pais no se actualizo");
            }
            ejecutar.close();
            conectado.close();
        } catch (SQLException e) {
            System.out.println("-------" + e);
        } 
    }
    

    
//    public void actualizarPais(int idPais) {
//        //el void solo hace una accion pero no devuelve nigun valor "ya hizo todo el trabajo por dentro"
//        try { //intentar hacer lo debajo y si sale algo mal salta el catch   
//            String nuevoPais = JOptionPane.showInputDialog("Ingrese el nuevo nombre del Pais");//se guarda en nuevoPais
//            String nuevaCapital = JOptionPane.showInputDialog("Ingrese el nuevo nombre de la capital");//se guarda en nuevaCapital
//            String sentenciaSQL = "update paises set nombre = '" + nuevoPais + "', capital = '"  + nuevaCapital + "' where idPais = '" + idPais + "' ;";    
//            //Update paises set nombre = 'Peru', capital 'Lima' where idPais = 3; 
//            ejecutar = conectado.prepareCall(sentenciaSQL);
//            int res = ejecutar.executeUpdate();//se guarda en el res tipo entero y revisa si el idPais ingresado existe entonces devuele 1 y si no existe devuelve 0
//            if (res > 0){ 
//                JOptionPane.showMessageDialog(null, "Pais acualizado con exito");
//            }
//            else {
//                JOptionPane.showMessageDialog(null, "El pais no se actualizo porque no existe en la base de datos");
//            }
//            ejecutar.close();
//            conectado.close();
//        } catch (SQLException e) {
//            System.out.println("-------" + e);
//        } 
//    }
    
    public void eliminarPais(Pais p) {
        try {
            String sentenciaSQL = "delete from paises where nombre = '" + p.getNombre() + "';";
            //delete from paises where nombre = 'Ecuador' esto 
            ejecutar = conectado.prepareCall(sentenciaSQL);
            int res = ejecutar.executeUpdate();
            if (res > 0){
            JOptionPane.showMessageDialog(null, "El pais ha sido eliminado");
            }
            else {
            JOptionPane.showMessageDialog(null, "El pais no se ha eliminado");
            }
        ejecutar.close();
        conectado.close();
        }catch (SQLException e) {
            System.out.println("------" + e);
        } 
        
    } 
    
    public String elegirPais() {
    ArrayList<String[]> lpaises = obtenerPaises();
    //Trae todos los países desde la base de datos.
    Object[] nombrePaises = new Object[lpaises.size()];

    int i = 0;
    for (String[] pais : lpaises) {
        nombrePaises[i] = pais[1];
        i++;
    //Crea un arreglo vacío del mismo tamaño. 
    //Recorre cada país y guarda solo su nombre (posición 1) en el arreglo.
    }

    String paisElegido = (String) JOptionPane.showInputDialog(null,
            "Seleccione el país",
            "Lista de Países",
            JOptionPane.QUESTION_MESSAGE,
            null,
            nombrePaises,
            nombrePaises[0]);

    return paisElegido;
}
    
    
    
}
