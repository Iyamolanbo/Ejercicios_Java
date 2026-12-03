/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicios_inventados.Clases;

/**
 *
 * @author bombe
 */
public class Tren {
    //Atributos //////////////////////////////////
    private Vagon[] vagones;
    
    //Constructores //////////////////////////////
    public Tren(Vagon vag1, Vagon vag2){
        this.vagones = new Vagon[2];
        this.vagones[0] = vag1;
        this.vagones[1] = vag2;
    }
    
    public Tren(){
    }
    
    //Métodos y Funciones ////////////////////////
    //getters-setters
    public Vagon[] getVagones() {
        return vagones;
    }

    public void setVagones(Vagon[] vagones) {
        this.vagones = vagones;
    }
    
    //Subprogramas

    
    
    //Salida por consola
    @Override
    public String toString(){
        String mensaje ="Datos del tren\n";
        mensaje += "=+=+=+=+=+=+=+=\n";
        mensaje += ">Vagon 1: "+vagones[0]+"\n";
        mensaje += ">Vagon 2: "+vagones[1]+"\n";
        return mensaje;
    }
    
}
