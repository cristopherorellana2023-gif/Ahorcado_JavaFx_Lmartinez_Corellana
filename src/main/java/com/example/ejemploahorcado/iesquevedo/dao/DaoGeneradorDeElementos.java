package com.example.ejemploahorcado.iesquevedo.dao;

import com.example.ejemploahorcado.iesquevedo.Modelo.Elemento;

import java.util.List;

public interface DaoGeneradorDeElementos {
    public boolean isEmptyElementosList() ;
    public boolean insertarElemento(Elemento Elemento) ;
    public List<Elemento> getElementos();
    public List<Elemento> getElementosCategoria(String categoria);
    public List<Elemento> listadoOrdenado(boolean ascendente);
    public boolean modificarCategoria(int id, String categoria);
    public boolean modificarElemento(int id, String palabra);
    public void eliminarElemento(Elemento Elemento) ;
    public boolean eliminarElemento(int id) ;
    public String getPalabraAdivinar(String categoria);
}
