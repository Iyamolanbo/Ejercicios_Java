/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicios_inventados.Clases;

/**
 *
 * @author bombe
 */
public class Diario {
    //Atributos //////////////////////////////////
    private String titulo;
    private String nombreAuthor;
    private int numPaginas;
    
    
    //Constructores //////////////////////////////
    public Diario(String title, String nomautor, int numpag){
        this.titulo = title;
        this.nombreAuthor = nomautor;
        this.numPaginas = numpag;
    }
    
    public Diario(String title, String nomautor){
        this(title, nomautor, 2);
    }
    
    public Diario(String title){
        this(title, "Desconocido");
    }
    
    public Diario(){
        this("Mis recuerdos");
    }
    
    
    
    //Métodos y Funciones ////////////////////////
    //getters-setters
    public String getTitulo(){
        return titulo;
    }
    
    public void setTitulo(String title){
        this.titulo = title;
    }
    
    public String getNombre(){
        return nombreAuthor;
    }
    
    public void setNombre(String nom){
        this.nombreAuthor = nom;
    }
    
    public int getPaginas(){
        return numPaginas;
    }
    
    public void setPaginas(int pag){
        this.numPaginas = pag;
    }
    
    
    //Subprogramas
    public void addPaginas(int paginas){
        this.numPaginas = this.numPaginas + paginas;
    }
    
    
    
    //Salida por consola
    @Override
    public String toString(){
        String mensaje = "Datos del diario\n";
        mensaje += "=============\n";
        mensaje += "*Título: "+titulo+"\n";
        mensaje += "*Nombre del autor: "+nombreAuthor+"\n";
        mensaje += "*Número de páginas: "+numPaginas+"\n";
        return mensaje;
    }
    
}
