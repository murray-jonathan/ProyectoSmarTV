/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.appsmarttvcontrolremoto;

import java.util.Scanner;

/**
 *
 * @author Joni
 */
public class Principal {

    public static void main(String[] args) {
        
        /*Ingresar datos en Java*/
        Scanner scanner = new Scanner(System.in);
        
        //Creamos y asociamos la tv y control
        SmartTv unTv = new SmartTv("Samsung"); 
        ControlRemoto control = new ControlRemoto(unTv);
        
        int opcion;
        
        do {            
            mostrarMenu();
            System.out.println("Seleccione una opcion: ");
            
            /*validamos*/
            while(!scanner.hasNextInt()){
                System.out.println("Error: Debe ingresar un numero");
                scanner.next();
            }
            opcion = scanner.nextInt();
            
            switch(opcion){
                case 1:
                    control.presionarBotonPower();
                    break;
                case 2:
                    System.out.println("Ingrese el canal: ");
                    while(!scanner.hasNextInt()){
                        System.out.println("Error: debe ingresar un numero");
                        System.out.println("Ingrese el canal: ");
                        scanner.next();
                    }
                    int canal = scanner.nextInt();
                    control.presionarBotonCanal(canal);
                    break;
                case 3:
                    control.presionarBotonSubirVolumen();
                    break;
                case 4:
                    control.presionarBotonBajarVolumen();
                    break;
                case 5:
                    control.presionarBotonInfo();
                    break;
                case 6:
                    control.presionarBotonMutear();
                    break;
                case 0:
                    System.out.println("Apagando..");
                    break;
                default:
                    System.out.println("Opcion invalida!");
            }
            
            System.out.println("-------------------------");
            
        } while (opcion != 0);
        
        /*Tenemos que cerrar el scaner*/
        scanner.close();
    }
    
    
    public static void mostrarMenu(){
        System.out.println("CONTROL REMOTO");
        System.out.println("1. ENCENDER / APAGAR TV");
        System.out.println("2. CAMBIAR CANAL ");
        System.out.println("3. SUBIR VOLUMEN ");
        System.out.println("4. BAJAR VOLUMEN");
        System.out.println("5. MOSTRAR ESTADO TV");
        System.out.println("6. MUTEAR");
        System.out.println("0. SALIR");
    }
}
