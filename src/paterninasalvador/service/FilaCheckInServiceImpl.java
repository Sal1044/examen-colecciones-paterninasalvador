
package paterninasalvador.service;

import java.util.ArrayDeque;
import java.util.Deque;
import paterninasalvador.model.Pasajero;
import paterninasalvador.repository.FilaCheckInRepository;

public class FilaCheckInServiceImpl implements FilaCheckInRepository {

    // ArrayDeque cola de doble extremo (se puede sacar por el inicio o por el final)
    private final Deque<Pasajero> fila = new ArrayDeque<>();

    @Override
    public void llegar(Pasajero p) {
        fila.offerLast(p); // entra por el final
    }

    @Override
    public Pasajero atender() {
        return fila.pollFirst(); 
    }

    @Override
    public Pasajero retirarUltimo() {
        return fila.pollLast(); 
    }

    @Override
    public Pasajero verSiguiente() {
        return fila.peekFirst(); 
    }

    @Override
    public int enFila() {
        return fila.size();
    }
}