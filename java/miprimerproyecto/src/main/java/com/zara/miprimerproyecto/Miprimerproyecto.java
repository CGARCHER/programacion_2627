/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.zara.miprimerproyecto;

import java.util.Scanner;

/**
 *
 * @author daw2
 */
public class Miprimerproyecto {

    public static void main(String[] args) {
        String nombre = "Cipriano"; // Definir nombre Como Cadena
        char letra = 'A'; //Definir letra como Carecter;
        int numero = 1; // Definir numbero como Entero;
        boolean finalizado = true;  // Definir finalizado como Logico;
        float decimal = 1.32F; //32 bits de longitud
        double decimalplus= 2.50D; // 64 bits, para números mucho más grandes que float;
       
        
        //StringBuffer o StringBuilder para concatenar  printf
        System.out.println("Hola " + nombre);
        
       
        int edad = 18;
        float nota_media = 5.25F;
        int num1 = 10;
        int num2 = 5;
        
        //%d o %i int 
        //%s cadena 
        //%f
        //%b boolean
        //%n Salto de linea
               
         System.out.printf("Su nombre es %s y su edad es %d, %n además su nota media es %f", nombre,edad, nota_media);        
         System.out.printf("La SUMA es: %d", num1+num2);
         System.out.printf("La RESTA es: %d", num1-num2);
         System.out.println("");
         System.out.printf("La MULTIPLICACION es: %d", num1*num2);
         System.out.printf("La DIVISION  es: %d", num1/num2);
         System.out.printf("El RESTO es: %d", num1%num2); // Resto de la la división
           
         //System.out.print("");
         //print no salta de linea
         
                 
 
         //Pedir por teclado  //Leer variable
         
         int numero1, numero2;
         
         Scanner teclado = new Scanner(System.in);
         System.out.println("");
         
         System.out.println("Introduzca un número1: ");
         numero1 = teclado.nextInt();
         
         System.out.println("Introduzca un número2: ");
         numero2 = teclado.nextInt();
         
         System.out.printf("El total de los 2 números es %d", calcular(numero1,numero2));
    }
    
    public static int calcular(int numero1, int numero2){
        int total = numero1+numero2;
       return total;
    }
}