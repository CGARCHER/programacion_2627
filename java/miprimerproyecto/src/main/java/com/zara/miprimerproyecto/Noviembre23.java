/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.zara.miprimerproyecto;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author daw2
 */
public class Noviembre23 {
        
    public static void main(String[] args) {
        //menuProductos();
        //miPrimerTryCatch();
        //miPrimerSplit();
        //miPrimerStringBuilder();
        miPrimeraMatriz();
        
    }
    
    
    public static void forEjemplos() {
        
        String[] productos = {"Pan", "Leche", "Huevos", "Agua"};
        
        for(int i=0; i < productos.length; i++){
            System.out.println(i+1 + "." +productos[i]);
        }
        
        for(String producto:productos){
            
            if(producto.equals(productos[1])){
                continue;
            }
            System.out.println(producto);
        }
        
        String productoABuscar = productos[2];
        
        for(int i=0; i<productos.length; i++){
      
            if(productos[i].equals(productoABuscar)){
               /* System.out.println("El producto " + productoABuscar
                + "está en la posición " + i); */
                
                System.out.printf("El producto %s está en la posición %d %n", 
                        productoABuscar, i);
            }
        }
        
    }
    
    public static void menuProductos(){
        
        /*
        Partimos de un array con productos,
        Las opciones del menu son:
        1. Buscar un producto, Se pide que se introduzca un nombre de 
            productos y se responde Encontrado o no.
        2. Mostrar todos los productos
            Se muestran todos.
        3. Añadir un productos(Pero si el array está completo, se indica
            que no se pueden añadir más, si hay espacio, se indica introduzca producto
        4. Eliminar productos
           Se pide el nombre del producto a eliminar y se devuelve 
           el resultado de la operación
        5. Salir
        */
       
        String[] lista = {"Agua","Patatas","Pan","Fanta","",null};
        Scanner scanner = new Scanner(System.in);
        int opc = 0;
        
        while(opc != 5){
            System.out.println("(1. Buscar producto | 2. Mostrar todos "
                    + "| 3. Añadir producto | 4. Borrar producto |5. Salir");
            System.out.println("Introduzca una opción a elegir: ");
            opc = scanner.nextInt();
            
            switch(opc){
                case 1:
                    buscarProducto(lista);
                    break;
                case 2:
                    mostrarProductos(lista);
                    break;
                case 3:
                    anadirProducto(lista);
                    break;
                case 4:
                    break;
                case 5:
                     break;
                default:
                        System.out.println("Opción incorrecta");
            }
        }
        
        
    }
    
    public static void mostrarProductos(String[] lista){
        int i = 1;
        for(String producto: lista){
            System.out.println(i + "." +producto);
            i++;
        }
    }
    
    public static void buscarProducto(String[] lista){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Introduzca el nombre de un producto a buscar: ");
        String productoAbuscar =  scanner.nextLine().toLowerCase();
   
        boolean encontrado = false;
        for(String producto:lista){
            if(producto.toLowerCase().equals(productoAbuscar)){
                encontrado= true;
                break;
            }
        }
        
        if(encontrado){
            System.out.println("Producto encontrado en la lista");
        }
        else{
            System.out.println("Producto no encentrado");
        }
        
    }
    
    public static void anadirProducto(String[] lista){
        
        //Comprobar si hace espacio en el array
        boolean espacio= false;
        for(int i=0; i< lista.length; i++){
            if(lista[i] == null || lista[i].equals("")){
                espacio=true;
                //pedir al usuario que introduzca el nuevo producto.
                Scanner scanner = new Scanner(System.in);
                System.out.println("Introduzca el nombre de un producto:");
                lista[i] = scanner.nextLine();
                System.out.println("Producto añadido");
                break;
            }
        }
        
        if(!espacio){
            System.out.println("No se puede añadir productor, no hay espacio libre");
        }
    }
    
    public static void miPrimerTryCatch(){
        
        try{
            Scanner scanner = new Scanner(System.in);
            System.out.println("Introduzca un número entero:");
            scanner.nextInt();
        }
        catch(InputMismatchException e){
            System.out.println("Por favor, recuerda que tiene que introducir un número");
        }
        
        
    }
    
    public static void miPrimerSplit(){
        String lista = " Agua ,leche  ,pan      ";
        lista = lista.trim();
        System.out.println(lista);
        
        String[] listado = lista.split(",");
        
        for(String p: listado){
            System.out.println(p.trim());
        }
    }
    
    public static void miPrimerStringBuilder(){
        String consolas = "xbox360," +"sega megadrive,"+"nintendo64";
        System.out.println(consolas);

        StringBuilder console = new StringBuilder();
        console.append("xbox360");
        console.append(",");
        console.append("Nintendo64");
        console.append(",");       
        console.append("Sega Megadrive");
        console.append(",");
         
        System.out.println(console.toString());
    
     
    }
    
    public static void miPrimeraMatriz(){
        
        int[][] matriz = {
            {12,8,10},
            {5,7,6},
            {3,4,9}
        };
        
        System.out.println(matriz[2][0]); //3
        System.out.println(matriz[1][2]); //6
        
        try{
            System.out.println(matriz[3][1]); //ERROR
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("La lie parda");
        }

        
        //33
        System.out.println(matriz.length);
        System.out.println(matriz[2].length);

 
        for(int fila=0; fila<matriz.length; fila++){
            for(int columna=0; columna<matriz[fila].length; columna++){
                System.out.print(matriz[fila][columna]+"|");
            }
            System.out.println("");
        }
    }
}
