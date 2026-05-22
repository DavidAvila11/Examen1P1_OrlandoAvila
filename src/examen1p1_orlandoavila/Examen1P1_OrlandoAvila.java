/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package examen1p1_orlandoavila;

import java.util.Scanner;

public class Examen1P1_OrlandoAvila {


public static void main(String[] args) {
        Scanner lea = new Scanner(System.in);
        System.out.println("1. Contains sin Contains");
        System.out.println("2. La Venganza del Triángulo");
        System.out.println("3. Figuras, Figuras y más Figuras");
        System.out.println("4. Salir");
        int opcion= lea.nextInt();
        
        while (opcion !=4){
            switch(opcion){
                
                
                case 1: {
                    System.out.println("Ingrese la primera palabar: ");
                    int palabra1 = lea.nextInt();
                    System.out.println(palabra1);
                }// fin de case 1
            }// fin de switch  
        break;    
        }// fin de while 
    }// fin de public void
    public static void loContiene(){
            
    } 
}