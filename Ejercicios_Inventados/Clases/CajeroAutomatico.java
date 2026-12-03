/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicios_inventados.Clases;

/**
 *
 * @author bombe
 */
public class CajeroAutomatico {
    //Atributos //////////////////////////////////
    private String entBancaria;
    private int efeDispo;
    
    //Constructores //////////////////////////////
    public CajeroAutomatico(String banco, int efectivo){
        this.entBancaria = banco;
        this.efeDispo = efectivo;
    }
    
    public CajeroAutomatico(String banco){
        this(banco, 5);
    }
    
    public CajeroAutomatico(){
        this("La Caixa");
    }
    
    
    //Métodos y Funciones ////////////////////////
    //getters-setters
    public String getBanco(){
        return entBancaria;
    }
    
    public void setBanco(String banco){
        this.entBancaria = banco;
    }
    
    public int getEfectivo(){
        return efeDispo;
    }
    
    public void setEfectivo(int efectivo){
        this.efeDispo = efectivo;
    }
    
    //Subprogramas
    public void dispenEfectivo(int dinero){
        if(efeDispo < dinero){
            System.out.println("No dispone de saldo suficiente.");
        } else {
            efeDispo = efeDispo - dinero;
        }
    }
    
    
    
    //Salida por consola
    @Override
    public String toString(){
        String mensaje = "Datos del banco\n";
        mensaje += "===============\n";
        mensaje += "*Entidad bancaria: "+entBancaria+"\n";
        mensaje += "*Efectivo disponible: "+efeDispo+"\n";
        return mensaje;
    }
    
}
