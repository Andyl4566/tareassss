/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ej5;

import java.util.ArrayList;
import java.util.Collections;

public class Ej5 {

    public static void main(String[] args) {
        
        ArrayList<Carta> baraja = new ArrayList<>();
        

        String[] palos = {"Oros", "Copas", "Espadas", "Bastos"};
  
        String[] valores = {"1", "2", "3", "4", "5", "6", "7", "10", "11", "12"};
        
        for(String palo : palos){
            for(String valor : valores){
                baraja.add(new Carta(valor, palo));
            }
        }
        
        Collections.shuffle(baraja);
        
        System.out.println("10 cartas escogidas al azar:");
        for(int i = 0; i < 10; i++){
            System.out.println(baraja.get(i));
        }
    }
}

