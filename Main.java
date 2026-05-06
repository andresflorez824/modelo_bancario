/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo_bancario;

/**
 *
 * @author Daniel Florez
 */
public class Main {
    public static void main(String[] args) {

        // crear cliente
        Cliente antonio = new Cliente("12345", "Antonio", "Martínez");

        // Crear dos cuentas para el mismo cliente
        Cuenta cuenta1 = new Cuenta("001234", antonio);
        Cuenta cuenta2 = new Cuenta("005678", antonio);

        // asignar
        Movimiento ingreso = new Movimiento("Nómina de mayo", 1500.00);
        Movimiento cargo   = new Movimiento("alquiler", -800.00);

        cuenta1.setUltimoMovimiento(ingreso);
        cuenta2.setUltimoMovimiento(cargo);

        System.out.println("=== Cuenta 1 ===");
        System.out.println("Número:  " + cuenta1.getNumero());
        System.out.println("Titular: " + cuenta1.getTitular().getNombre()
                                       + " " + cuenta1.getTitular().getApellidos());
        System.out.println("Saldo:   " + cuenta1.getSaldo() + " €");

        System.out.println("\n=== Cuenta 2 ===");
        System.out.println("Número:  " + cuenta2.getNumero());
        System.out.println("Titular: " + cuenta2.getTitular().getNombre()
                                       + " " + cuenta2.getTitular().getApellidos());
        System.out.println("Saldo:   " + cuenta2.getSaldo() + " €");
    }
}
