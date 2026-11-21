package paterninasalvador.service;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;
import paterninasalvador.model.Aterrizaje;
import paterninasalvador.repository.AterrizajeRepository;

public class AterrizajeServiceImpl implements AterrizajeRepository {

    private final Queue<Aterrizaje> cola = new PriorityQueue<>(
            Comparator.comparingInt(Aterrizaje::prioridad)
                      .thenComparingLong(Aterrizaje::llegada));

    @Override
    public void solicitar(Aterrizaje a) {
        cola.offer(a);
    }

    @Override
    public Aterrizaje verSiguiente() {
        return cola.peek();
    }

    @Override
    public Aterrizaje autorizarSiguiente() {
        return cola.poll();
    }

    @Override
    public int pendientes() {
        return cola.size();
    }
}