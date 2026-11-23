/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.zara.miprimerproyecto;

import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author daw2
 */
public class Noviembre16 {
    public static void main(String[] args) {
        
        //sumaNumeros();
        //alumnosNotas();
        //triangulo();
        //comparar();
        contarVocales();
        //comparar();
        
        
    }
    
    public static void introArray(){
         int[] notas = {5,6,2,10,8};
        //System.out.println(notas);
        
        modificarArray(notas);
        
        for(int i=0; i < notas.length;i++){
            System.out.println(notas[i]);
        }
        
        //System.out.println(Arrays.toString(notas));
        
        String[] nombres= {"Cipriano", "Fernando", "Alberto"};
        
        Arrays.sort(nombres);
                
         for(int i=0; i < nombres.length;i++){
            System.out.println(nombres[i]);
        }
    }
    
    public static void modificarArray(int[] notas){
        //notas = new int[5];
        notas[0]=10;
        //notas[0]=10;
    }
    
    public static void sumaNumeros(){
        
        //Pedir los datos por teclado
        int[] numeros = new int[5];
        Scanner scanner = new Scanner(System.in);
        
        for(int i=0; i<numeros.length; i++){
            System.out.println("Introduzca un número: ");
            numeros[i] = scanner.nextInt();
        }
        
        int suma = 0;
        for (int j = 0; j < numeros.length; j++) {
            suma+=numeros[j];
        }
        
        double media = (double)suma / numeros.length;
        System.out.printf("La media de las notas introducidas es %.2f%n",media);
    }
    public static void alumnosNotas(){
        String[] alumnos={"Ana", "Pablo", "Lucía"};
        int[] notas={7,4,9};
        
        for(int i=0; i<alumnos.length; i++){
            //System.out.println(alumnos[i]+ " | " + notas[i]);
            System.out.printf("%-5s | %d | %s%n", 
                    alumnos[i], notas[i], obtenerEstrellas(notas[i]));            
        }
    }
    
    public static String obtenerEstrellas(int nota){
        StringBuilder cadena = new StringBuilder();
        
        for(int i=0; i<nota; i++){
            cadena.append("*");
        }
        
        return cadena.toString();
    } 
    
    public static void triangulo(){
        /*
        ------------
        *
        **
        ***
        ****
        ------------
        */
        
        //int num_capas = 4;
        for(int i=0; i<4; i++){
          //Pintar linea a linea el número de estrellas por linea
          for(int j=0; j<=i; j++){
              System.out.print("*");
          }
          System.out.println(); 
        }
    }
    
    public static void comparar(){        
        String alu1 = new String("Cipri");
        String alu2 = new String("Cipri");
       
        if(alu1 == alu2){
            System.out.println("Ambos nombre son iguales");
        } 
       
    }
    
    public static void contarVocales(){
        /*Muestra las vocales de una palabra en el orden en que aparecen y cuenta cuántas hay. Primero
               usa una palabra sin tildes. Después, amplía el programa para reconocer las vocales con tilde y la
            ü. Prueba con Murcielago, Murciélago y JAVA
         */
        
        
        String palabra = "Murcielago".toLowerCase();
                
        //"aeiou".indexOf("e") = -1
        
        int contaVocales = 0;
        for(int i=0; i< palabra.length(); i++){
            char letra = palabra.charAt(i);
            
           /* if( letra == 'a' || letra == 'e' || letra == 'i'
                    || letra == 'o' || letra == 'u'){
                System.out.println(letra);
                contaVocales++;
            } */

           if("aeiouáéíóú".indexOf(letra) >=0){
               System.out.println(letra);
               contaVocales++;
           }
        }
        System.out.println("El total de vocales es " + contaVocales);
    }
    
    public static void menu(){
        Scanner teclado = new Scanner(System.in);
        
        
        System.out.println("1. Decir Hola");
        System.out.println("2. Decir Adios");
        System.out.println("3. Decir Buenas tardes");
        System.out.println("S. Para salir de la aplicación");
        System.out.println("Introduzca una opción:");
        
        String opc = "MAdrid".toLowerCase();
        
        switch(opc){
            case "madrid":
                     break;
            case "barcelana":
                     break;
            default:
                    System.out.println("La opcion introducida no es correcta")
                    break;
            
        }
        
        


    }
}
