package com.danignz.peliculas_directores.controladores;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ControladorPeliculas {

    private static HashMap<String, String> listaPeliculas = new HashMap<String, String>();

    public ControladorPeliculas() {
	listaPeliculas.put("Winnie the Pooh", "Don Hall");	
	listaPeliculas.put("El zorro y el sabueso", "Ted Berman");
	listaPeliculas.put("Tarzán", "Kevin Lima");		
	listaPeliculas.put("Mulán", "Barry Cook");
	listaPeliculas.put("Oliver", "Kevin Lima");	
	listaPeliculas.put("Big Hero 6", "Don Hall");	
   }

    @GetMapping("/peliculas")

    public HashMap<String, String> obtenerTodasLasPeliculas(){
        return listaPeliculas;
    }

    @GetMapping("/peliculas/{nombre}")

    public HashMap<String, String> obtenerPeliculaPorNombre(@PathVariable String nombre){
         HashMap<String, String> respuesta = new HashMap<>();
    if (listaPeliculas.containsKey(nombre)) {
        respuesta.put(nombre, listaPeliculas.get(nombre));
    } else {
        respuesta.put("mensaje", "La película no se encuentra en nuestra lista.");
    }
    return respuesta;
  }

  @GetMapping("/peliculas/director/{nombre}")
public HashMap<String, Object> obtenerPeliculasPorDirector(@PathVariable String nombre) {
    HashMap<String, Object> respuesta = new HashMap<>();
    ArrayList<String> peliculas = new ArrayList<>();

    for (Map.Entry<String, String> entry : listaPeliculas.entrySet()) {
        if (entry.getValue().equalsIgnoreCase(nombre)) {
            peliculas.add(entry.getKey());
        }
    }

    if (peliculas.isEmpty()) {
        respuesta.put("mensaje", "No contamos con peliculas con ese director en nuestra lista.");
    } else {
        respuesta.put("director", nombre);
        respuesta.put("peliculas", peliculas);
    }

    return respuesta;
    }

}

