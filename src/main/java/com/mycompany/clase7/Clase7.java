/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.clase7;

/**
 *
 * @author USER
 */
public class Clase7 {

    public static void main(String[] args) {
        //Pedimos al usuario que ingrese una calificacion con Letra 
        System.out.println("Ingrese una calificacion (A, B, C, D o E): ");
        
        //Evaluamos la calificacion 
        int calificacion= 'E';  
        switch (calificacion) {
          case 'A': 
             System.out.println("Muy Bien");
             break;
          case 'B':
             System.out.println("Exelente"); 
             break;
          case 'C': 
             System.out.println("Sobresaliente");
             break;
          case 'D':
             System.out.println("Regular");
             break;
          case 'E':
             System.out.println("Reprobado");
             break;
             default: 
             System.out.println("Calificacion no valida. Usa solo A, B, C, D, o E.");
             break;
        }  
        
       }  
     }
             
