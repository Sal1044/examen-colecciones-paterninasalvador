package paterninasalvador.repository;

import paterninasalvador.model.Aterrizaje;

public interface AterrizajeRepository {
    void solicitar(Aterrizaje a);
    Aterrizaje verSiguiente();
    Aterrizaje autorizarSiguiente();
    int pendientes();
}