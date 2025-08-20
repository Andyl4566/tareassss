/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ej5;

/**
 *
 * @author Andy Lopez
 */
public class Carta {
    private String palo;
    private String valor;
    
    public Carta(String valor, String palo) {
        this.valor = valor;
        this.palo = palo;
    }
    
    @Override
    public String toString() {
        return valor + " de " + palo;
    }
}
