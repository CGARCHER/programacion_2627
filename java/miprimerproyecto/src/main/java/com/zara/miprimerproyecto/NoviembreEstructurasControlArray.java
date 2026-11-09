/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.zara.miprimerproyecto;

import java.util.Scanner;

/**
 *
 * @author daw2
 */
public class NoviembreEstructurasControlArray {
 
    /**
     * Ejecucion principal
     * @param args 
     */
    public static void main(String[] args) {
        //ticketCompra();
        //operaciones();
        //comprobarNumero();
        //leerNumeros();
        comprobarNota();
    }
    
    /**
     * Impresión de un ticket de compro
     */
    public static void ticketCompra(){
        String producto = "Manzanas";
        //Me permite introducir NULL
        int cantidad=3;
        float precio=2.49F;
        
        System.out.printf("%-10s | %8s | %10s%n", "Producto", "Cantidad", "Subtotal"); 
        System.out.printf("%-10s | %8d | %10.3f%n", producto,cantidad,calcularSubtotal(cantidad, precio));
    }
    
    public static float calcularSubtotal(int quantity, float price){
        return quantity * price;
    }
    
    public static void operaciones(){
        int contador=0;
        int num1=10;
        int num2=5;
      
       /* System.out.println(contador += num1);// contador = contador + num1; 10
        System.out.println(contador -= num2); // contador = contador - num2; 5
        System.out.println(contador *= num1);// contador = contador * num1; 50
        System.out.println(contador /= num1);// contador = contador / num1; 5
        
        System.out.println(2 + 3 - 4); // * / va antes + -  */
       
      /* true && true = true;
       true && false = false;
       false && false = false;
       true || false = true;
       true || false || false = true;*/
       
      
        System.out.println(parOimpar(3));
        System.out.println(parOimpar(20));
        System.out.println(contador++); //0
        System.out.println(++contador); //2

    }
  
    public static String parOimpar(int num){
        return ((num%2==0)?"PAR": "IMPAR");
    }
    
    public static String parOimparIf(int num){
       String resultado;
       
       if(num%2==0){
           resultado = "PAR";
       }
       else{
         resultado = "IMPAR";

       }
       return resultado;   
   }
    
    public static void comprobarNumero(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Por favor introduzca un número: ");
        int valor = scanner.nextInt(); // Leer valor;
        System.out.printf("El número %d es %s%n", valor,parOimpar(valor));
    }
    
   public static void leerNumeros(){
        Scanner scanner = new Scanner("4 12 6");
        
        for(int conta=0; conta<3; conta++){
            System.out.println(scanner.nextInt());
        }
                
       /* System.out.println(scanner.nextInt());
        System.out.println(scanner.nextInt());
        System.out.println(scanner.nextInt());
        scanner.close();*/
           
   }
   
   public static void comprobarNota(){
  
       /*
          Pedir una nota por teclado, hasta que se inserte una nota valida(0 y 10)
          Si introduzco 112,12, etc vuelvo a pedir la introduccion de una nota
       */
       
        boolean valida = false;
        
            while(valida == false){

                Scanner scanner = new Scanner(System.in);
                System.out.println("Por favor introduzca un nota de examen: ");
                int nota = scanner.nextInt();
                valida = nota <= 10 && nota >= 0;

                if(valida){
                    if(nota >= 5){
                        System.out.println("Aprobado");
                    }
                    else{
                        System.out.println("Suspenso");
                    }
                }
                else{
                    System.out.println("Hay que introducir una nota entre 0 y 10");
                }
            }
       
   }
}
