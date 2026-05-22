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
                    break;
                }// fin de case 1
                case 2:{
                    int num =0;
                    int n;
                    int r; 
                    double fact = combinatorio(num);
                    System.out.println(fact);
                    break;
                }   
                case 3: {
                    System.out.println("Ingrese tamaño:");
                    int tamaño = leer.nextInt();
                    for (int i = 0; i < tamaño; i++) {
                        for (int j = 1; j <= i; j++) {
                            System.out.print("*");
                        }// fin de segundo for
                        System.out.println();
                    }// fin de primer for
                    for (int i = 1; i <= tamaño; i++) {
                        for (int j = 1; j <= tamaño; j++) {
                            if (i == tamaño || i == 1 || j == 1 || j == tamaño) {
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
            String acum = "";
            if (palabra1.length() >= palabra2.length()){
                for (int i = 0; i < palabra1.length() - palabra2.length() ; i++){
                    for (int j = 0; j<= palabra2.length(); j++){
                        acum += i;
                    }
                    acum.equals(palabra2);
                    System.out.println("La cadena: "+ palabra1 +" SI contiene la cadena: "+ acum);
                }
            }else{
               System.out.println("La cadena: "+ palabra1 +" NO contiene la cadena: "+ acum);
            }    
    }
    public static double combinatorio(int num){
        double resultado =1;
        Scanner leer = new Scanner(System.in);
        System.out.println("Ingrese n: ");
        double formula1=leer.nextDouble();
        double fact1 = CALCULARFACTORIAL(formula1);
        System.out.println("Ingrese r: ");
        double formula2 = leer.nextDouble();
        double fact2 = CALCULARFACTORIAL(formula2);
        double formula3 = (formula1 - formula2);
        double fact3 = CALCULARFACTORIAL(formula3);
        resultado = (fact1 / (fact2*fact3) );
        return resultado;   
    }
    public static double CALCULARFACTORIAL(double num){
        double resultado=1;
        for (int i =1; i < num; i++){
            resultado = (resultado * i);
            
        }
        return resultado;
        
    }
}