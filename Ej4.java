/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ej4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Ej4 {


    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        ArrayList<String> palabras = new ArrayList<>();
           
        System.out.println("Introduce 10 palabras:");
        for(int i = 0; i < 10; i++){
            System.out.print("Palabra " + (i+1) + ": ");
            String palabra = sc.nextLine();
            palabras.add(palabra);
        }
        
        Collections.sort(palabras);
        
        System.out.println("\nPalabras ordenadas alfabéticamente:");
        for(String p : palabras){
            System.out.println(p);
        }
    }
}

