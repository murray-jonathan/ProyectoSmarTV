/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.appsmarttvcontrolremoto;

/**
 *
 * @author Joni
 */
public class SmartTv {
    private String marca;
    private boolean encendido;
    private int canalActual;
    private int volumenActual;
    private int volumenAnterior;
    
    public SmartTv(String marca){
        this.marca = marca;
        this.encendido = false;
        this.canalActual = 1;
        this.volumenActual = 10;
        this.volumenAnterior = 10;
    }
    
    public void encender(){
        if (!encendido){
            encendido = true;
            System.out.println("Se encendio el tv");
        }else{
            System.out.println("Ya esta encendido");
        }
    }
    
    public void apagar(){
        if (encendido){
            encendido = false;
            System.out.println("Se apago el tv");
        }else{
            System.out.println("Ya esta apagado");
        }
    }
    
    public void subirVolumen(){
        if(encendido){
            if(volumenActual < 100){
                volumenActual++;
                System.out.println("volumen " + volumenActual);
            }else{
            System.out.println("Volumen maximo");
            }
        }else{
            System.out.println("Tv apagado, no se puede subir el volumen");
        }
    }
    
    public void bajarVolumen(){
        if(encendido){
            if(volumenActual > 0){
                volumenActual--;
                System.out.println("volumen " + volumenActual);
            }else{
            System.out.println("Volumen minimo");
            }
        }else{
            System.out.println("Tv apagado, no se puede bajar el volumen");
        }
    }
    
    public void cambiarCanal(int nuevoCanal){
        if(encendido){
            if(nuevoCanal >= 1 && nuevoCanal <= 999){
                canalActual = nuevoCanal;
                System.out.println("canal: " + canalActual);
            }else{
                System.out.println("Canal invalido");
            }
        }else{
            System.out.println("No se puede cambiar el canal, esta apagado");
        }
    }
    
    public void mostrarEstado(){
        System.out.println(" -- INFO --");
        System.out.println("Marca: " + marca);
        System.out.println("Canal Actual: " + canalActual);
        System.out.println("Volumen Actual: " + volumenActual);
        System.out.println("Encendido: " + encendido);
    }
    
    public boolean estaEncendido(){
        return encendido;
    }
    
    public void mutear(){
        if(encendido){
            if(volumenActual != 0){
            volumenAnterior = volumenActual;
            volumenActual = 0;
            System.out.println("Muted: " + volumenActual);
            }else{
                volumenActual = volumenAnterior;
            }
            System.out.println("Smart tv volumen:  " + volumenActual);
        }else{
            System.out.println("Tv apagado, no se puede mutear");
        }
    }
}
      
    

