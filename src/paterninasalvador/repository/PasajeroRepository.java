package paterninasalvador.repository;

import java.util.List;
import paterninasalvador.model.Pasajero;

public interface PasajeroRepository {
    void agregar(Pasajero p);
    List<Pasajero> listarPorApellido();
    Pasajero eliminarEnPosicion(int posicion);
    int total();
}