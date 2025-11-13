/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poop11;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
/**
 *
 * @author gabri
 */
public class Programa2 {

    public static void main(String[] args) {

        Alumno[] alumnosLeidos = new Alumno[10];

        try {
            BufferedReader br = new BufferedReader(new FileReader("alumnos.csv"));
            String linea;
            int i = 0;

            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");

                alumnosLeidos[i] = new Alumno(
                        datos[0], datos[1], datos[2], datos[3],
                        Integer.parseInt(datos[4]),
                        Integer.parseInt(datos[5])
                );

                i++;
            }
            br.close();

        } catch (IOException ex) {
            System.out.println("Error al leer archivo: " + ex.getMessage());
        }

        System.out.println("Alumnos leídos desde el archivo:");
        for (Alumno a : alumnosLeidos) {
            System.out.println(a);
        }
    }
}
