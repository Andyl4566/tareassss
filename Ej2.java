/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ej2;

import java.util.ArrayList;
import java.util.Random;
public class Ej2 {

    public static void main(String[] args) {
        
        ArrayList<Integer> numeros = new ArrayList<>();
        Random rand = new Random();
        
        int tamaño = rand.nextInt(11) + 10;
        
        for(int i = 0; i < tamaño; i++){
            int num = rand.nextInt(101);
            numeros.add(num);
        }
        
        System.out.println("Números en la lista: " + numeros);
        
        int suma = 0;
        int max = numeros.get(0);
        int min = numeros.get(0);
        
        for(int n : numeros){
            suma += n;
            if(n > max){
                max = n;
            }
            if(n < min){
                min = n;
            }
        }
        
        double media = (double) suma / numeros.size();
        
        System.out.println("Suma: " + suma);
        System.out.println("Media: " + media);
        System.out.println("Máximo: " + max);
        System.out.println("Mínimo: " + min);
    }
}
