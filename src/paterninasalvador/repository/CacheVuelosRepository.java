
package paterninasalvador.repository;

import java.util.List;
import paterninasalvador.model.Vuelo;

public interface CacheVuelosRepository {
    Vuelo consultar(String codigo);
    List<String> codigosEnCache();
}