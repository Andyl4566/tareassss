/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ej3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Ej3 {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> numeros = new ArrayList<>();
        
        
        System.out.println("Introduce 10 números enteros:");
        for(int i = 0; i < 10; i++){
            System.out.print("Número " + (i+1) + ": ");
            int num = sc.nextInt();
            numeros.add(num);
        }
         
        Collections.sort(numeros);
        
        System.out.println("\nNúmeros ordenados:");
        for(int n : numeros){
            System.out.println(n);
        }
    }
}
