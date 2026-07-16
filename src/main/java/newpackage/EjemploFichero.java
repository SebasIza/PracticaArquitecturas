/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package newpackage;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 *
 * @author sebaa
 */
public class EjemploFichero {
    public static void main(String[] args) {
//        try {
              //Archivos fuera del proyecto
//            FileWriter writer = new FileWriter("mi archivo S.I.txt"); //creando el objeto writer
//            writer.write("Hola Mundo"); //escribir el texto
//            writer.close();
//            
//            FileReader reader=new FileReader("mi archivo S.I.txt");
//            BufferedReader bufferedReader=new BufferedReader(reader);
//            String linea;
//            while((linea=bufferedReader.readLine())!=null){ //cada vez que encuentre una linea siga
//                System.out.println(linea);
//            }
              //Espacio en memoria para recorrer archivo externos en merio RAM
//            bufferedReader.close();
//            reader.close();
//        } catch (IOException e) {
//            System.out.println("Error al manejar el fichero"+e.getMessage());
//        }
       PDF pdf = new PDF();
       pdf.btnPDFActionPerformed("Mi primer PDF cread");
        
    }
}
