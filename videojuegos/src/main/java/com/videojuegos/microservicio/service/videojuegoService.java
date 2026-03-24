package com.videojuegos.microservicio.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.videojuegos.microservicio.repository.videojuegoRepository;

@Service
public class videojuegoService {
    private final videojuegoRepository repository;
    
    public videojuegoService(videojuegoRepository repository){
        this.repository = repository;
    }
    public List<String>Listar(){
        return repository.obtenerjuegos();
    }
    public void agregar(String nombre){
        repository.agregarJuego(nombre);
    }
    public void eliminar(String  nombre){
        repository.eliminarJuego(nombre);

    }
    public void modificar (String antiguo, String nuevo){
        repository.modificarJuego(antiguo, antiguo);
    }
    public String buscar(String nombre){
        return repository.BuscarJuego(nombre);
    }
}
