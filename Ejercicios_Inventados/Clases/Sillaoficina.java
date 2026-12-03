/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicios_inventados.Clases;

/**
 *
 * @author bombe
 */
public class Sillaoficina {
    //Atributos /////////////////////
    private String modelo;
    private String color;
    private int altura;
    
    
    //Constructores /////////////////////
    public Sillaoficina(){
    }
    
    public Sillaoficina(String modelo, String color, int altura){
        this.modelo = modelo;
        this.color = color;
        this.altura = altura;
    }
    
    //Métodos y Funciones ///////////////////// 
    //getters-setters
    public String getModelo(){
        return modelo;
    }
    
    public void setModelo(String modelo){
        this.modelo = modelo;
    }
    
    public String getColor(){
        return color;
    }
    
    public void setColor(String color){
        this.color = color;
    }
    
    public int getAltura(){
        return altura;
    }
    
    public void setAltura(int altura){
        this.altura = altura;
    }
    
    
    //Subprogramas
    public void subirasiento(int valor){
        this.altura = this.altura+valor;
    }
    
    public void bajarasiento(int valor){
        this.altura = this.altura-valor;
    }
    
    
    
    //Salida por consola
    @Override
    public String toString(){
        String mensaje = "Datos de la silla:\n";
        mensaje += "==================\n";
        mensaje += "*Modelo: "+ modelo+"\n";
        mensaje += "*Color: "+color+"\n";
        mensaje += "*Altura: "+altura+"\n";
        return mensaje;
    }
    
}
