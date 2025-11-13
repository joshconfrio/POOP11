/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poop11;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
/**
 *
 * @author gabri
 */
public class Programa1 {

    public static void main(String[] args) {

        Alumno[] alumnos = new Alumno[10];

        alumnos[0] = new Alumno("Gabriel", "Hernandez", "Callado", "321067498", 20, 1);
        alumnos[1] = new Alumno("Andrea", "Becerril", "Aguilar", "312868903", 19, 2);
        alumnos[2] = new Alumno("Joshua", "Vargas", "Arreaga", "322045389", 20, 3);
        alumnos[3] = new Alumno("Sergio", "Perez", "Mendoza", "319845213", 24, 4);
        alumnos[4] = new Alumno("Gilberto", "Espinoza", "Lopez", "356738201", 20, 5);
        alumnos[5] = new Alumno("Alejandro", "Lopez", "Gutierre", "290493219", 24, 6);
        alumnos[6] = new Alumno("Ethan", "Melendez", "Lopez", "324568523", 20, 7);
        alumnos[7] = new Alumno("Fernando", "Alonso", "Diaz", "258967354", 26, 8);
        alumnos[8] = new Alumno("Alejandro", "Diaz", "Duran", "348957621", 20, 9);
        alumnos[9] = new Alumno("Ricardo", "Garcia", "Valle", "28833939", 20, 10);

        // Crear archivo CSV
        try {
            FileWriter fw = new FileWriter("alumnos.csv");
            BufferedWriter bw = new BufferedWriter(fw);
            PrintWriter pw = new PrintWriter(bw);

            for (Alumno a : alumnos) {
                pw.println(a.toCSV());
            }

            pw.close();
            System.out.println("Archivo alumnos.csv creado correctamente.");

        } catch (IOException ex) {
            System.out.println("Error al escribir archivo: " + ex.getMessage());
        }
    }
}