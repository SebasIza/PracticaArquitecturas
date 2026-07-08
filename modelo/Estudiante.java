/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.practicaarquitecturas.modelo;

/**
 *
 * @author sebaa
 */
public class Estudiante extends Persona{
    private int idEstudiante;

    public Estudiante() {
    }

    public Estudiante(int idEstudiante) {
        this.idEstudiante = idEstudiante;
    }

    public Estudiante(int idEstudiante, String nombre, String apellidos, int cedula, Direccion direccion) {
        super(nombre, apellidos, cedula, direccion);
        this.idEstudiante = idEstudiante;
    }

    public int getIdEstudiante() {
        return idEstudiante;
    }

    public void setIdEstudiante(int idEstudiante) {
        this.idEstudiante = idEstudiante;
    }

    @Override
    public String toString() {
        return "---Estudiante---" + "\n" + 
                "nombres " + getNombre() + "\n" +
                "apellidos " + getApellidos() + "\n" + 
                "Cedula " + getCedula() + "\n"
                + getDireccion();
    }

    @Override
    public void indentificacion() {
        System.out.println("Clase estudiante"); //La clase en donde esta utilizando el metodo
        //Un calculo, un ciclo depende la regla de negocio
        
    }
    
    
}
