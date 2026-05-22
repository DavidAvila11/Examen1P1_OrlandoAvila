/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package examen1p1_orlandoavila;

import java.util.Scanner;

public class Examen1P1_OrlandoAvila {


public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        System.out.println("1. Contains sin Contains");
        System.out.println("2. La Venganza del Triángulo");
        System.out.println("3. Figuras, Figuras y más Figuras");
        System.out.println("4. Salir");
        int opcion= leer.nextInt();

        while (opcion !=4){
            
            switch(opcion){
           
                case 1: {
                    String cadena1;
                    String cadena2;
                    System.out.println("Ingrese la primera cadena: ");
                    cadena1 = leer.next();
                    System.out.println("Ingrese la segunda cadena: ");
                    cadena2 = leer.next();
                    loContiene(cadena1, cadena2);
                }// fin de case 1
                case 3: {
                    System.out.println("Cuadrado Vacio");
                    System.out.println("Ingrese fila:");
                    int fila = leer.nextInt();
                    System.out.println("Ingrese columna: ");
                    int columna = leer.nextInt();
                    for (int i = 1; i <= fila; i++) {
                        for (int j = 1; j <= columna; j++) {
                            if (i == fila || i == 1 || j == 1 || j == columna) {
                                System.out.print("*");
                            } else {
                                System.out.print(" ");
                            } // fin del if 
                        }// fin de segundo for
                        System.out.println();
                    }// fin de primer for 
                    break;
                }// fin de case 3
            }// fin de switch  
        break;    
        }// fin de while 
    }// fin de public void
    public static void loContiene(String palabra1, String palabra2){
            Scanner lea = new Scanner(System.in);
            if (palabra1.length() >= palabra2.length()){
                for (int i = 0; i == palabra1.charAt(i); i++){
                    for (int j = 0; j== palabra2.charAt(i); j++){
                        System.out.println("La cadena: "+palabra1+" SI contiene la cadena: "+palabra2);
                    }
                }
            }else{
                System.out.println("La segunda cadena no puede ser mayor que la primera. ");
            }
            
    }
   
}