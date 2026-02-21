/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author julio
 */
public class Main {

    public static void main(String[] args) {

        Cliente cliente1 = new Cliente(
                "Maria Sanchez",
                "MASR010203",
                22,
                "3111234567",
                "Av. Mexico 123"
        );

        Cliente cliente2 = new Cliente(
                "Pedro Martinez",
                "PEMR990101",
                30,
                "3117654321",
                "Calle Juarez 45"
        );

        cliente1.mostrarDatos();
        cliente2.mostrarDatos();
    }
}
