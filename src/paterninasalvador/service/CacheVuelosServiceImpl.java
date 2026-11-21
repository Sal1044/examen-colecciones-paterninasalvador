package paterninasalvador.service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import paterninasalvador.model.Vuelo;
import paterninasalvador.repository.CacheVuelosRepository;
import paterninasalvador.repository.VueloRepository;

public class CacheVuelosServiceImpl implements CacheVuelosRepository {

    private final VueloRepository vuelos;
    private final Map<String, Vuelo> cache;

    public CacheVuelosServiceImpl(VueloRepository vuelos, int capacidad) {
        this.vuelos = vuelos;
        this.cache = new LinkedHashMap<>(16, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<String, Vuelo> eldest) {
                return size() > capacidad;
            }
        };
    }

    @Override
    public Vuelo consultar(String codigo) {
        Vuelo v = cache.get(codigo);
        if (v != null) {
            return v;
        }
        v = vuelos.buscar(codigo);
        if (v != null) {
            cache.put(codigo, v);
        }
        return v;
    }

    @Override
    public List<String> codigosEnCache() {
        return new ArrayList<>(cache.keySet());
    }
}