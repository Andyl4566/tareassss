/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ej1;
import java.util.ArrayList;
/**
 *
 * @author Andy Lopez
 */
public class Ej1 {


    public static void main(String[] args) {
        
        ArrayList<String> compañeros = new ArrayList<>();
        
        compañeros.add("Andrea");
        compañeros.add("Carlos");
        compañeros.add("María");
        compañeros.add("Luis");
        compañeros.add("Sofía");
        compañeros.add("Pedro");

        System.out.println("Nombres de mis compañeros:");
        for(String nombre : compañeros){
            System.out.println(nombre);
        }
    }   
}
