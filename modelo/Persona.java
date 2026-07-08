/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.practicaarquitecturas.modelo;

/**
 *
 * @author sebaa
 */
public class Persona implements Humano{
    private String nombre;
    private String apellidos;
    private int cedula;
    private Direccion direccion;

    public Persona() {
    }

    public Persona(String nombre, String apellidos, int cedula, Direccion direccion) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.cedula = cedula;
        this.direccion = direccion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public int getCedula() {
        return cedula;
    }

    public void setCedula(int cedula) {
        this.cedula = cedula;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    @Override
    public String toString() {
        return "Persona{" + "nombre=" + nombre + ", apellidos=" + apellidos + ", cedula=" + cedula + ", direccion=" + direccion + '}';
    }
    
    

    @Override
    public void indentificacion() {
        System.out.println("Clase Persona"); //Bloque de codigo personalizado.
    }
    
    
    
    public void validarCedula(String cedula) throws Exception {

        // 1. Revisar que solo tenga números
        if (!cedula.matches("[0-9]+")) {
            throw new Exception("Solo se permiten números.");
        }

        // 2. Revisar que tenga 10 dígitos
        if (cedula.length() != 10) {
            throw new Exception("La cédula debe tener 10 dígitos.");
        }

        
        int suma = 0;
        for (int i = 0; i < 9; i++) {
            int digito = Character.getNumericValue(cedula.charAt(i));

            
            if (i % 2 == 0) {
                digito = digito * 2;
                if (digito > 9) {
                    digito = digito - 9;
                }
            }
            suma = suma + digito;
        }

        int verificador = 10 - (suma % 10);
        if (verificador == 10) {
            verificador = 0;
        }

        int ultimoDigito = Character.getNumericValue(cedula.charAt(9));

        // 4. Comparar el resultado con el último dígito de la cédula
        if (verificador != ultimoDigito) {
            throw new Exception("La cédula ingresada no es válida.");
        }
    }
    
    
    
}
