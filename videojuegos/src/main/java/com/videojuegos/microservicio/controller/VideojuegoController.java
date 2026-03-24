package com.videojuegos.microservicio.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.videojuegos.microservicio.service.videojuegoService;

@RestController
@RequestMapping("/juegos")
public class VideojuegoController {
    private final videojuegoService service;

    public VideojuegoController(videojuegoService service){
        this.service = service;

    }
    @GetMapping("/Listar")
    public List<String> listar(){
        return service.Listar();
    }
    @PostMapping("/agregar")
    public String agregar(@RequestBody java.util.Map<String,String> body){
        String nombre = body.get("nombre");
        service.agregar(nombre);
        return "juego agregado";
    }
    @DeleteMapping("/eliminar/{nombre}")
    public String eliminar(@PathVariable String nombre){
        service.eliminar(nombre);
        return "juego eliminado";
    }
    @PutMapping("/modificar")
    public String modificar(@RequestBody Map<String,String>body){
        String antiguo = body.get("antiguo");
        String nuevo = body.get("nuevo");

        service.modificar(antiguo, nuevo);
        return "juego modificado";
    }
    @GetMapping("/buscar/{nombre}")
    public String buscar(@PathVariable String nombre){
        return service.buscar(nombre);
    }
}

