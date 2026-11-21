
package paterninasalvador.repository;

import java.util.List;
import paterninasalvador.model.Vuelo;

public interface VueloRepository {
    boolean registrar(Vuelo v);
    Vuelo buscar(String codigo);
    Vuelo eliminar(String codigo);
    List<Vuelo> listar();
}