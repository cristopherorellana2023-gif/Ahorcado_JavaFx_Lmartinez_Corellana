package com.example.ejemploahorcado.iesquevedo.Modelo;

import com.example.ejemploahorcado.iesquevedo.Common.Constantes;


public class Elemento implements Comparable<Elemento>{
    private String palabraSecreta;
    private String categoria;

    //constructor que mete las palabras dentro del fichero, eso es lo que hace esta clase
    public Elemento(String palabra, String categoria) {
        this.palabraSecreta = palabra;
        this.categoria = categoria;
    }


    //Getter and Setters
    public String getPalabraSecreta() {
        return palabraSecreta;
    }

    public void setPalabraSecreta(String palabraSecreta) {
        this.palabraSecreta = palabraSecreta;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }




    public String toString(){
        return palabraSecreta + Constantes.PUNTOYCOMA + categoria;
    }

    @Override
    public int compareTo(Elemento o) {
        return this.palabraSecreta.compareTo(o.getPalabraSecreta());
    }
}
