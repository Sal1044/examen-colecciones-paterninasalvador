
package paterninasalvador.service;

import java.util.HashSet;
import java.util.Set;
import paterninasalvador.repository.CheckInRepository;

public class CheckInServiceImpl implements CheckInRepository {

    // HashSet no permite repetidos: ideal para pasaportes únicos
    private final Set<String> pasaportes = new HashSet<>();

    @Override
    public boolean registrar(String pasaporte) {
        return pasaportes.add(pasaporte); 
    }

    @Override
    public boolean estaRegistrado(String pasaporte) {
        return pasaportes.contains(pasaporte);
    }

    @Override
    public int total() {
        return pasaportes.size();
    }
}