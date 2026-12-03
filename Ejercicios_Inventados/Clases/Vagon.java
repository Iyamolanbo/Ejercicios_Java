/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicios_inventados.Clases;

/**
 *
 * @author bombe
 */
public class Vagon {
    //Atributos //////////////////////////////////
    private int pasajeros;
    private int capMax;
    private static int maxPasajeros = 4;
    
    //Constructores //////////////////////////////
    public Vagon(int passengers, int capacidad){
        this.pasajeros = passengers;
        this.capMax = capacidad;
    }
    
    public Vagon(int passengers){
        this(passengers, 320);
    }
    
    public Vagon(){
        this(0);
    }
    
    //Métodos y Funciones ////////////////////////
    //getters-setters
    public int getPasajeros() {
        return pasajeros;
    }

    public void setPasajeros(int pasajeros) {
        this.pasajeros = pasajeros;
    }
    
    public int getCapMax() {
        return capMax;
    }

    public void setCapMax(int capMax) {
        this.capMax = capMax;
    }    
    
    public int getMaxPass(){
        return maxPasajeros;
    }
    
    
    //Subprogramas
    public boolean testCapacidad(){
        boolean espacio = true;
        if(maxPasajeros > 0){
            espacio = true;
        } else {
            espacio = false;
        }
        return espacio;
    }
    
    public void subirPasa(int dato){
        if(testCapacidad() == true){
            if((maxPasajeros - dato) < 0){
                System.out.println("No hay espacio para subir a tanta gente");
            } else{
                maxPasajeros = maxPasajeros - dato;
                this.pasajeros = dato;
            }
        } else{
            System.out.println("No hay espacio.");
        }
    }

    



    
    
    
    //Salida por consola
    @Override
    public String toString(){
        String mensaje ="Datos del vagón\n";
        mensaje += "==========================\n";
        mensaje += "*Capacidad máxima: "+capMax+"\n";
        mensaje += "*Total pasajeros: "+pasajeros+"\n";
        return mensaje;
    }
    
}
