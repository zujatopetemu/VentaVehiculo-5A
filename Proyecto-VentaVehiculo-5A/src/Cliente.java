/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author julio
 */
public class Cliente {

    private String nombre;
    private String rfc;
    private int edad;
    private String telefono;
    private String direccion;

    // 🔹 Constructor
    public Cliente(String nombre, String rfc, int edad, String telefono, String direccion) {
        this.nombre = nombre;
        this.rfc = rfc;
        this.edad = edad;
        this.telefono = telefono;
        this.direccion = direccion;
    }

    // 🔹 Método para mostrar datos
    public void mostrarDatos() {
        System.out.println("Nombre: " + nombre);
        System.out.println("RFC: " + rfc);
        System.out.println("Edad: " + edad);
        System.out.println("Telefono: " + telefono);
        System.out.println("Direccion: " + direccion);
    }
}