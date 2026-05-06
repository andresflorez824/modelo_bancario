/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo_bancario;

/**
 *
 * @author Daniel Florez
 */
public class Cuenta {
    private final String numero;   // 
    private Cliente titular;
    private Movimiento ultimoMovimiento;
    private double saldo;

    public Cuenta(String numero, Cliente titular) {
        this.numero  = numero;
        this.titular = titular;
        this.saldo   = 0.0;
        this.ultimoMovimiento = null;
    }

    public void setUltimoMovimiento(Movimiento movimiento) {
        this.ultimoMovimiento = movimiento;
        this.saldo += movimiento.getCantidad();
    }

    public String    getNumero()           { return numero; }
    public Cliente   getTitular()          { return titular; }
    public Movimiento getUltimoMovimiento(){ return ultimoMovimiento; }
    public double    getSaldo()            { return saldo; }
}
