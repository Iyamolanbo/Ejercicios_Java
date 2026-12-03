/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicios_inventados.Clases;

/**
 *
 * @author bombe
 */
public class Televisor {
    //Atributos //////////////////////////////////
    private String marca;
    private int volumenActual;
    private static boolean encendido = true;
    
    
    //Constructores //////////////////////////////
    public Televisor(){
    }
    
    public Televisor(String marca, int volAct, boolean encendido){
        this.marca = marca;
        this.volumenActual = volAct;
        this.encendido = encendido;
    }
    
    
    
    //Métodos y Funciones ////////////////////////
    //getters-setters
    public String getMarca(){
        return marca;
    }
    
    public void setMarca(String marca){
        this.marca = marca;
    }
    
    public int getVolument(){
        return volumenActual;
    }
    
    public void setVolument(int volAct){
        this.volumenActual = volAct;
    }
    
    public boolean getEncendido(){
        return encendido;
    }
    
    public void setEncendido(boolean encen){
        this.encendido = encen;
    }
    
    
    //Subprogramas
    public void subirvol(int dato){
        this.volumenActual = volumenActual+dato;
    }
    
    public void bajarrvol(int dato){
        this.volumenActual = volumenActual-dato;
    }
    
    
    
    //Salida por consola
    @Override
    public String toString(){
        String mensaje = "Datos del televisor: \n";
        mensaje += "=====================\n";
        mensaje += "*Marca: "+marca+"\n";
        mensaje += "*Volumen actual: "+volumenActual+"\n";
        mensaje += "*Encendido: "+encendido+"\n";     
        return mensaje;
    }
}
