
package paterninasalvador.service;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import paterninasalvador.repository.RutaRepository;

public class RutaServiceImpl implements RutaRepository {

    
    private final LinkedList<String> ruta = new LinkedList<>();

    @Override
    public void agregarEscala(String ciudad) {
        ruta.addLast(ciudad); 
    }

    @Override
    public boolean insertarEscalaDespuesDe(String ciudadExistente, String nuevaCiudad) {
        ListIterator<String> it = ruta.listIterator();
        while (it.hasNext()) {
            if (it.next().equals(ciudadExistente)) {
                it.add(nuevaCiudad); 
                return true;
            }
        }
        return false; 
    }

    @Override
    public boolean eliminarEscala(String ciudad) {
        Iterator<String> it = ruta.iterator();
        while (it.hasNext()) {
            if (it.next().equals(ciudad)) {
                it.remove(); 
                return true;
            }
        }
        return false; 
    }

    @Override
    public List<String> listarRuta() {
        return new ArrayList<>(ruta); 
    }
}