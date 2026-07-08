package com.poo.proyecto.catalogoDePeliculas.entity;

public class Pelicula implements Comparable<Pelicula>{
    private String titulo;
    private int clasificacion;

    public Pelicula(String titulo, int clasificacion) {
        this.titulo = titulo;
        //this.clasificacion = clasificacion;
        setClasificacion(clasificacion); //Resolvemos el problema de que no te mande
        // la excepcion cuando colocas un nro fuera del rango del 1 al 5
    }

    public String getTitulo() {
        return titulo;
    }

    public int getClasificacion() {
        return clasificacion;
    }

    public void setClasificacion(int clasificacion) {
        if (clasificacion < 1 || clasificacion > 5) {
            throw new ClasificacionInvalidaException("La clasificacion es invalida");
        }
        this.clasificacion = clasificacion;
    }

    @Override
    public int compareTo(Pelicula o) {
        //Restamos para ordenar de mayor a menor la clasificacion.
        return o.clasificacion - this.clasificacion;
    }

    @Override
    public String toString() {
        return "Pelicula {" +
                "titulo='" + titulo + '\'' +
                ", clasificacion=" + clasificacion +
                '}' + "\n";
    }
}
