package com.poo.proyecto.catalogoDePeliculas.service;


import com.poo.proyecto.catalogoDePeliculas.entity.Pelicula;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class CatalogoPeliculasService {
    // EL CONSTRUCTOR ESTA IMPLICITO - Si sale error poner vacio
//    public CatalogoPeliculasService() {
//    }

    private Pelicula pelicula1= new Pelicula("Operacion sombra", 3);
    private Pelicula pelicula2= new Pelicula("Titanic", 5);

    private List<Pelicula> listaDePeliculas= new ArrayList<>(Arrays.asList(pelicula1, pelicula2));

    public List<Pelicula> consultarPeliculas() {
        return listaDePeliculas;
    }
}
