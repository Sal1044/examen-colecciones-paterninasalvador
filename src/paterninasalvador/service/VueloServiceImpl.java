package paterninasalvador.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import paterninasalvador.model.Vuelo;
import paterninasalvador.repository.VueloRepository;

public class VueloServiceImpl implements VueloRepository {

    // Clave = código del vuelo, valor = el vuelo
    private final Map<String, Vuelo> vuelos = new HashMap<>();

    @Override
    public boolean registrar(Vuelo v) {
        // putIfAbsent solo guarda si la clave NO existe; devuelve null cuando sí guardó
        return vuelos.putIfAbsent(v.codigo(), v) == null;
    }

    @Override
    public Vuelo buscar(String codigo) {
        return vuelos.get(codigo); // null si no existe
    }

    @Override
    public Vuelo eliminar(String codigo) {
        return vuelos.remove(codigo); // devuelve el eliminado o null
    }

    @Override
    public List<Vuelo> listar() {
        return new ArrayList<>(vuelos.values()); // lista nueva: modificarla no altera el mapa
    }
}