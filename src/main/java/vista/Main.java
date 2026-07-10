/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import com.mycompany.practicaarquitecturas.modelo.Direccion;
import com.mycompany.practicaarquitecturas.modelo.Direccion;
import com.mycompany.practicaarquitecturas.modelo.Estudiante;
import com.mycompany.practicaarquitecturas.modelo.Estudiante;
import com.mycompany.practicaarquitecturas.modelo.Pais;
import com.mycompany.practicaarquitecturas.modelo.Pais;
import controlador.ConexionBDD;
import javax.swing.JOptionPane;
import controlador.PaisControlador;
import java.util.ArrayList;

/**
 *
 * @author sebaa
 */
public class Main {
    public static void main(String[] args) {
//        //Obj pais
//        Pais p = new Pais();
//        p.setNombre(JOptionPane.showInputDialog("Ingrese el nombre del pais"));
//        p.setCapital(JOptionPane.showInputDialog("Ingrese el nombre de la capital"));
        
        //PaisControlador pc new = PaisControlador();
//        PaisControlador pc = new PaisControlador();
//        pc.insertarPais(p);
//        //Obj direccion
//        Direccion d = new Direccion();
//        d.setCalle("Rio blanco");
//        d.setCiudad("Ibarra");
//        d.setCodPostal(100109);
//        d.setPais(p);
//        System.out.println(d.toString()); //"ayuda a imprimir todos los metodos del clases"
//        
//        // Estudiante
//        Estudiante e = new Estudiante();
//        e.setNombre(JOptionPane.showInputDialog("Ingrese su nombres"));
//        e.setApellidos(JOptionPane.showInputDialog("Ingrese su apellidos"));
//        //e.setCedula(Integer.parseInt(JOptionPane.showInputDialog("Ingrese su Cedula")));
//        
//        
//            
//        String cedulaTexto = JOptionPane.showInputDialog("Ingrese su Cedula");
//String resultado = e.validarCedula(cedulaTexto);
//
//if (resultado.equals("Cédula válida.")) {
//    e.setCedula(Integer.parseInt(cedulaTexto));
//    JOptionPane.showMessageDialog(null, resultado);
//} else {
//    JOptionPane.showMessageDialog(null, resultado);
//    return;
//}
//
//        
//        
//        //Obj 
//        Direccion dir = new Direccion();
//        dir.setCalle(JOptionPane.showInputDialog("Ingrese su calle"));
//        dir.setCiudad(JOptionPane.showInputDialog("Ingrese la ciudad en donde vive"));
//        dir.setCodPostal(Integer.parseInt(JOptionPane.showInputDialog("Ingrese su codigo postal")));
//        dir.setPais(p);
//        e.setDireccion(dir);
//        JOptionPane.showMessageDialog(null, e.toString());
//        System.out.println(e.toString());
//        
        //TESTING DE LA CONEXXION DE BDD
        ConexionBDD prueba = new ConexionBDD();
        prueba.conectar();
        
        //Lista nombre paises
        PaisControlador pc = new PaisControlador();
        ArrayList<String[]> paises = pc.obtenerPaises();
        
        for(String[] pais : paises){ //recorre la lista paises, caja por caja
            System.out.println(pais[1]);
             //Imprime solo lo que está en la posición 1
        }
        
    }
}
