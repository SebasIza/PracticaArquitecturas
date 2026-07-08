/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.practicaarquitecturas.modelo;

import javax.swing.JOptionPane;

/**
 *
 * @author sebaa
 */
public class Main {
    public static void main(String[] args) {
        //Obj pais
        Pais p = new Pais();
        p.setNombre("Ecuador");
        p.setCapital("Quito");

        //Obj direccion
        Direccion d = new Direccion();
        d.setCalle("Rio blanco");
        d.setCiudad("Ibarra");
        d.setCodPostal(100109);
        d.setPais(p);
        System.out.println(d.toString()); //"ayuda a imprimir todos los metodos del clases"
        
        // Estudiante
        Estudiante e = new Estudiante();
        e.setNombre(JOptionPane.showInputDialog("Ingrese su nombres"));
        e.setApellidos(JOptionPane.showInputDialog("Ingrese su apellidos"));
        //e.setCedula(Integer.parseInt(JOptionPane.showInputDialog("Ingrese su Cedula")));
        
        
            
        String cedulaTexto = JOptionPane.showInputDialog("Ingrese su Cedula");
        try {
            e.validarCedula(cedulaTexto);
            e.setCedula(Integer.parseInt(cedulaTexto));
            JOptionPane.showMessageDialog(null, "Cédula válida.");
        } catch (Exception ex) 
        {
           JOptionPane.showMessageDialog(null, ex.getMessage());
         return;

}
        
        
        //Obj 
        Direccion dir = new Direccion();
        dir.setCalle(JOptionPane.showInputDialog("Ingrese su calle"));
        dir.setCiudad(JOptionPane.showInputDialog("Ingrese la ciudad en donde vive"));
        dir.setCodPostal(Integer.parseInt(JOptionPane.showInputDialog("Ingrese su codigo postal")));
        dir.setPais(p);
        e.setDireccion(dir);
        JOptionPane.showMessageDialog(null, e.toString());
        System.out.println(e.toString());
        
        
    }
}
