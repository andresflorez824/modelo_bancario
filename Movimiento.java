/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo_bancario;

/**
 *
 * @author Daniel Florez
 */
public class Movimiento {
    private final String concepto;
    private final double cantidad;

    public Movimiento(String concepto, double cantidad) {
        this.concepto = concepto;
        this.cantidad = cantidad;
    }

    public String getConcepto() { return concepto; }
    public double getCantidad()  { return cantidad; }
}
