package com.poo.proyecto.catalogoDePeliculas.controller;

import com.poo.proyecto.catalogoDePeliculas.entity.Pelicula;
import com.poo.proyecto.catalogoDePeliculas.service.CatalogoPeliculasService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


//@RestController
@Controller
public class CatalogoDePeliculasController {

    @Autowired //usa el consultor implicito
    private final CatalogoPeliculasService peliculasService;

    public CatalogoDePeliculasController(CatalogoPeliculasService peliculasService) {
        this.peliculasService = peliculasService;
    }

    @GetMapping("/saludos") //SE SUBE AL INICIO SIN BARRA
    public String saludos(){
        return "Hola, como estas?";
    }

    @GetMapping("/index")
    public String saludar(Model modelo){
        modelo.addAttribute("saludo", "Hola Poo, chau Poo");
        return "index";
    }

    @GetMapping("/peliculas")
    public String listarPeliculas(Model modelo){
        modelo.addAttribute("peliculas", peliculasService.consultarPeliculas());
        return "peliculas";
    }

//    @GetMapping
//    public List<Pelicula> getListaDePeliculas(){
//        return peliculasService.consultarPeliculas();
//    }

}
