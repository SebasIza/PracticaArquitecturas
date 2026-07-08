/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.practicaarquitecturas.modelo;

/**
 *
 * @author sebaa
 */
public class Direccion {
    private String calle;
    private String ciudad;
    private int codPostal;
    private Pais pais; //"dependencia de país se crea una clase"

    public Direccion() {
    }

    public Direccion(String calle, String ciudad, int codPostal, Pais pais) {
        this.calle = calle;
        this.ciudad = ciudad;
        this.codPostal = codPostal;
        this.pais = pais;
    }

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public int getCodPostal() {
        return codPostal;
    }

    public void setCodPostal(int codPostal) {
        this.codPostal = codPostal;
    }

    public Pais getPais() {
        return pais;
    }

    public void setPais(Pais pais) {
        this.pais = pais;
    }

    @Override
    public String toString() {
        return "\n"+"Direccion" + "\n" + 
                "calle = " 
                + calle + ", ciudad = " + ciudad + ", codPostal = " + codPostal + ", pais = " + pais.getNombre();
    }

    
    
    
    
    
}
