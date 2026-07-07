/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.practicaarquitecturas.modelo;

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
        
    }
}
