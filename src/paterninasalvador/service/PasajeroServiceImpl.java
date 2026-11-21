
package paterninasalvador.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import paterninasalvador.model.Pasajero;
import paterninasalvador.repository.PasajeroRepository;

public class PasajeroServiceImpl implements PasajeroRepository {

    // Colección privada: ArrayList guarda el orden en que se agregan
    private final List<Pasajero> pasajeros = new ArrayList<>();

    @Override
    public void agregar(Pasajero p) {
        pasajeros.add(p); // add() agrega al final de la lista
    }

    @Override
    public List<Pasajero> listarPorApellido() {
        List<Pasajero> copia = new ArrayList<>(pasajeros); // copia: la original no se toca
        copia.sort(Comparator.comparing(Pasajero::apellido)); // ordena por apellido
        return copia;
    }

    @Override
    public Pasajero eliminarEnPosicion(int posicion) {
        if (posicion < 0 || posicion >= pasajeros.size()) {
            return null; // posición inválida: no existe
        }
        return pasajeros.remove(posicion); // remove(int) elimina y devuelve el pasajero
    }

    @Override
    public int total() {
        return pasajeros.size();
    }
}