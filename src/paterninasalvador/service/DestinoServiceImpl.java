
package paterninasalvador.service;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import paterninasalvador.repository.DestinoRepository;

public class DestinoServiceImpl implements DestinoRepository {

    // LinkedHashSet no repite y recuerda el orden de inserción
    private final Set<String> destinos = new LinkedHashSet<>();

    @Override
    public boolean registrarDestino(String destino) {
        return destinos.add(destino); 
    }

    @Override
    public List<String> listarEnOrden() {
        return new ArrayList<>(destinos); // en el orden en que aparecieron
    }

    @Override
    public int total() {
        return destinos.size();
    }
}