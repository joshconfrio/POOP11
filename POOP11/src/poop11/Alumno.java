/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poop11;

/**
 *
 * @author gabri
 */
public class Alumno {
    private String nombre;
    private String apPat;
    private String apMat;
    private String numCuenta;
    private int edad;
    private int numInscripcion;

    public Alumno(String nombre, String apPat, String apMat, 
                  String numCuenta, int edad, int numInscripcion) {
        this.nombre = nombre;
        this.apPat = apPat;
        this.apMat = apMat;
        this.numCuenta = numCuenta;
        this.edad = edad;
        this.numInscripcion = numInscripcion;
    }

    public String toCSV() {
        return nombre + "," + apPat + "," + apMat + "," +
               numCuenta + "," + edad + "," + numInscripcion;
    }

    @Override
    public String toString() {
        return "Alumno{" +
                "nombre=" + nombre +
                ", apPat=" + apPat +
                ", apMat=" + apMat +
                ", numCuenta=" + numCuenta +
                ", edad=" + edad +
                ", numInscripcion=" + numInscripcion +
                '}';
    }
}