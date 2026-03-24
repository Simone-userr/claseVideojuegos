package com.videojuegos.microservicio.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

@Repository
public class videojuegoRepository {
    private List<String> juegos = new ArrayList<>();

    public videojuegoRepository(){
        juegos.add("FIFA");
        juegos.add("Minecraft");
        juegos.add("Mario Kart");
        juegos.add("Mortal combat");
    }

        public List<String> obtenerjuegos(){
            return juegos;
        }
        public void agregarJuego(String nombre){
            juegos.add(nombre);
        }
        public void eliminarJuego(String nombre){
            juegos.remove(nombre);
        }
        public void modificarJuego(String antiguo, String nuevo){
            int index = juegos.indexOf(antiguo);
            if (index != 1){
                juegos.set(index, nuevo);
            }
        }
        public String BuscarJuego(String nombre){
            if(juegos.contains(nombre)){
                return nombre;
            }
            return "no encontrado";
        }
    
}
