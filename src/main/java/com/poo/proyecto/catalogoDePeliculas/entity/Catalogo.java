package com.poo.proyecto.catalogoDePeliculas.entity;

import java.util.ArrayList;
import java.util.Collections;

public class Catalogo {
    private ArrayList<Pelicula> listaPeliculas;

    public Catalogo(ArrayList<Pelicula> listaPeliculas) {
        this.listaPeliculas = listaPeliculas;
    }

    public void ordenarCatalogoDeMayorAMenor() {
        // Comparamos las peliculas de la lista (las ordenamos de mayor a menor) y
        // Collections.sort sigue ordenando de la + a -
        Collections.sort(listaPeliculas);
    }

    public void agregarPelicula(Pelicula pelicula) {
        listaPeliculas.add(pelicula);
    }

    public ArrayList<Pelicula> getListaPeliculas() {
        return listaPeliculas;
    }

    public Pelicula obtenerUnaPeliculaPorIndice(int indice) {
        return listaPeliculas.get(indice);
    }

    public double calcularPromedioDeClasificacionPeliculas() {
        if (listaPeliculas.isEmpty()) {
            throw new CatalogoVacioException("El catalogo esta vacio");
        }
        double suma = 0;
        for (Pelicula pelicula : listaPeliculas) {
            suma += pelicula.getClasificacion();
        }
        return suma / listaPeliculas.size();
    }

    public int cantidadPeliculas() {
        return listaPeliculas.size();
    }

}
