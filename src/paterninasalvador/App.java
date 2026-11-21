/*
 * Nombre: Salvador Paternina Martelo
 * C.C: 1044917204
 * Fecha: 20/11/2026
 */
package paterninasalvador;

import java.util.Scanner;
import paterninasalvador.model.Aterrizaje;
import paterninasalvador.model.Pasajero;
import paterninasalvador.model.Vuelo;
import paterninasalvador.repository.AterrizajeRepository;
import paterninasalvador.repository.CacheVuelosRepository;
import paterninasalvador.repository.CheckInRepository;
import paterninasalvador.repository.DestinoRepository;
import paterninasalvador.repository.FilaCheckInRepository;
import paterninasalvador.repository.PasajeroRepository;
import paterninasalvador.repository.RutaRepository;
import paterninasalvador.repository.VueloRepository;
import paterninasalvador.service.AterrizajeServiceImpl;
import paterninasalvador.service.CacheVuelosServiceImpl;
import paterninasalvador.service.CheckInServiceImpl;
import paterninasalvador.service.DestinoServiceImpl;
import paterninasalvador.service.FilaCheckInServiceImpl;
import paterninasalvador.service.PasajeroServiceImpl;
import paterninasalvador.service.RutaServiceImpl;
import paterninasalvador.service.VueloServiceImpl;

public class App {

    private static final Scanner sc = new Scanner(System.in);

    private static final PasajeroRepository pasajeros = new PasajeroServiceImpl();
    private static final RutaRepository ruta = new RutaServiceImpl();
    private static final CheckInRepository checkIn = new CheckInServiceImpl();
    private static final DestinoRepository destinos = new DestinoServiceImpl();
    private static final AterrizajeRepository aterrizajes = new AterrizajeServiceImpl();
    private static final FilaCheckInRepository fila = new FilaCheckInServiceImpl();
    private static final VueloRepository vuelos = new VueloServiceImpl();
    private static final CacheVuelosRepository cache = new CacheVuelosServiceImpl(vuelos, 3);

    private static long contadorLlegada = 1;

    public static void main(String[] args) {
        int opcion;
        do {
            System.out.println("\n===== AEROPUERTO =====");
            System.out.println("1. Pasajeros del vuelo        (ArrayList)");
            System.out.println("2. Ruta de escalas            (LinkedList)");
            System.out.println("3. Check-in de pasaportes     (HashSet)");
            System.out.println("4. Destinos del dia           (LinkedHashSet)");
            System.out.println("5. Aterrizajes por prioridad  (PriorityQueue)");
            System.out.println("6. Fila de check-in           (ArrayDeque)");
            System.out.println("7. Vuelos por codigo          (HashMap)");
            System.out.println("8. Cache de consultas         (LinkedHashMap)");
            System.out.println("0. Salir");
            opcion = leerEntero("Elige una opcion: ");
            switch (opcion) {
                case 1 -> menuPasajeros();
                case 2 -> menuRuta();
                case 3 -> menuCheckIn();
                case 4 -> menuDestinos();
                case 5 -> menuAterrizajes();
                case 6 -> menuFila();
                case 7 -> menuVuelos();
                case 8 -> menuCache();
                case 0 -> System.out.println("Hasta luego.");
                default -> System.out.println("Opcion no valida.");
            }
        } while (opcion != 0);
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = sc.nextLine().trim();
            try {
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.println("Aviso: debes escribir un numero.");
            }
        }
    }

    private static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return sc.nextLine().trim();
    }

    private static void menuPasajeros() {
        int op;
        do {
            System.out.println("\n--- 1. PASAJEROS DEL VUELO (ArrayList) ---");
            System.out.println("1. Agregar pasajero");
            System.out.println("2. Listar por apellido");
            System.out.println("3. Eliminar en posicion");
            System.out.println("4. Total de pasajeros");
            System.out.println("0. Volver");
            op = leerEntero("Opcion: ");
            switch (op) {
                case 1 -> {
                    String pasaporte = leerTexto("Pasaporte: ");
                    String nombre = leerTexto("Nombre: ");
                    String apellido = leerTexto("Apellido: ");
                    pasajeros.agregar(new Pasajero(pasaporte, nombre, apellido));
                    System.out.println("Pasajero agregado.");
                }
                case 2 -> System.out.println("Pasajeros por apellido: " + pasajeros.listarPorApellido());
                case 3 -> {
                    Pasajero p = pasajeros.eliminarEnPosicion(leerEntero("Posicion: "));
                    System.out.println(p == null ? "null: la posicion no existe." : "Eliminado: " + p);
                }
                case 4 -> System.out.println("Total de pasajeros: " + pasajeros.total());
                case 0 -> { }
                default -> System.out.println("Opcion no valida.");
            }
        } while (op != 0);
    }

    private static void menuRuta() {
        int op;
        do {
            System.out.println("\n--- 2. RUTA DE ESCALAS (LinkedList) ---");
            System.out.println("1. Agregar escala");
            System.out.println("2. Insertar escala despues de otra");
            System.out.println("3. Eliminar escala");
            System.out.println("4. Listar ruta");
            System.out.println("0. Volver");
            op = leerEntero("Opcion: ");
            switch (op) {
                case 1 -> {
                    ruta.agregarEscala(leerTexto("Ciudad: "));
                    System.out.println("Escala agregada al final.");
                }
                case 2 -> {
                    String existente = leerTexto("Ciudad existente: ");
                    String nueva = leerTexto("Nueva ciudad: ");
                    boolean ok = ruta.insertarEscalaDespuesDe(existente, nueva);
                    System.out.println(ok ? "true: escala insertada." : "false: la ciudad existente no esta en la ruta.");
                }
                case 3 -> {
                    boolean ok = ruta.eliminarEscala(leerTexto("Ciudad a eliminar: "));
                    System.out.println(ok ? "true: escala eliminada." : "false: la ciudad no estaba.");
                }
                case 4 -> System.out.println("Ruta: " + ruta.listarRuta());
                case 0 -> { }
                default -> System.out.println("Opcion no valida.");
            }
        } while (op != 0);
    }

    private static void menuCheckIn() {
        int op;
        do {
            System.out.println("\n--- 3. CHECK-IN DE PASAPORTES (HashSet) ---");
            System.out.println("1. Registrar pasaporte");
            System.out.println("2. Consultar si esta registrado");
            System.out.println("3. Total registrados");
            System.out.println("0. Volver");
            op = leerEntero("Opcion: ");
            switch (op) {
                case 1 -> {
                    boolean ok = checkIn.registrar(leerTexto("Pasaporte: "));
                    System.out.println(ok ? "true: check-in registrado." : "false: ese pasaporte ya estaba registrado.");
                }
                case 2 -> {
                    boolean ok = checkIn.estaRegistrado(leerTexto("Pasaporte: "));
                    System.out.println(ok ? "true: ya hizo check-in." : "false: no ha hecho check-in.");
                }
                case 3 -> System.out.println("Total registrados: " + checkIn.total());
                case 0 -> { }
                default -> System.out.println("Opcion no valida.");
            }
        } while (op != 0);
    }

    private static void menuDestinos() {
        int op;
        do {
            System.out.println("\n--- 4. DESTINOS DEL DIA (LinkedHashSet) ---");
            System.out.println("1. Registrar destino");
            System.out.println("2. Listar en orden");
            System.out.println("3. Total de destinos");
            System.out.println("0. Volver");
            op = leerEntero("Opcion: ");
            switch (op) {
                case 1 -> {
                    boolean ok = destinos.registrarDestino(leerTexto("Destino: "));
                    System.out.println(ok ? "true: destino nuevo del dia." : "false: el destino ya estaba.");
                }
                case 2 -> System.out.println("Destinos: " + destinos.listarEnOrden());
                case 3 -> System.out.println("Total de destinos: " + destinos.total());
                case 0 -> { }
                default -> System.out.println("Opcion no valida.");
            }
        } while (op != 0);
    }

    private static void menuAterrizajes() {
        int op;
        do {
            System.out.println("\n--- 5. ATERRIZAJES POR PRIORIDAD (PriorityQueue) ---");
            System.out.println("1. Solicitar aterrizaje");
            System.out.println("2. Ver siguiente");
            System.out.println("3. Autorizar siguiente");
            System.out.println("4. Pendientes");
            System.out.println("0. Volver");
            op = leerEntero("Opcion: ");
            switch (op) {
                case 1 -> {
                    String codigo = leerTexto("Codigo del vuelo: ");
                    int prioridad = leerEntero("Prioridad (1 emergencia, 2 combustible bajo, 3 normal): ");
                    if (prioridad < 1 || prioridad > 3) {
                        System.out.println("Prioridad no valida.");
                    } else {
                        aterrizajes.solicitar(new Aterrizaje(codigo, prioridad, contadorLlegada++));
                        System.out.println("Solicitud registrada.");
                    }
                }
                case 2 -> {
                    Aterrizaje a = aterrizajes.verSiguiente();
                    System.out.println(a == null ? "null: no hay solicitudes." : "Siguiente: " + a);
                }
                case 3 -> {
                    Aterrizaje a = aterrizajes.autorizarSiguiente();
                    System.out.println(a == null ? "null: no hay solicitudes." : "Autorizado: " + a);
                }
                case 4 -> System.out.println("Pendientes: " + aterrizajes.pendientes());
                case 0 -> { }
                default -> System.out.println("Opcion no valida.");
            }
        } while (op != 0);
    }

    private static void menuFila() {
        int op;
        do {
            System.out.println("\n--- 6. FILA DE CHECK-IN (ArrayDeque) ---");
            System.out.println("1. Llega pasajero");
            System.out.println("2. Atender");
            System.out.println("3. Retirar ultimo");
            System.out.println("4. Ver siguiente");
            System.out.println("5. Cantidad en fila");
            System.out.println("0. Volver");
            op = leerEntero("Opcion: ");
            switch (op) {
                case 1 -> {
                    String pasaporte = leerTexto("Pasaporte: ");
                    String nombre = leerTexto("Nombre: ");
                    String apellido = leerTexto("Apellido: ");
                    fila.llegar(new Pasajero(pasaporte, nombre, apellido));
                    System.out.println("Pasajero en la fila.");
                }
                case 2 -> {
                    Pasajero p = fila.atender();
                    System.out.println(p == null ? "null: la fila esta vacia." : "Atendido: " + p);
                }
                case 3 -> {
                    Pasajero p = fila.retirarUltimo();
                    System.out.println(p == null ? "null: la fila esta vacia." : "Abandona la fila: " + p);
                }
                case 4 -> {
                    Pasajero p = fila.verSiguiente();
                    System.out.println(p == null ? "null: la fila esta vacia." : "Siguiente: " + p);
                }
                case 5 -> System.out.println("En fila: " + fila.enFila());
                case 0 -> { }
                default -> System.out.println("Opcion no valida.");
            }
        } while (op != 0);
    }

    private static void menuVuelos() {
        int op;
        do {
            System.out.println("\n--- 7. VUELOS POR CODIGO (HashMap) ---");
            System.out.println("1. Registrar vuelo");
            System.out.println("2. Buscar vuelo");
            System.out.println("3. Eliminar vuelo");
            System.out.println("4. Listar vuelos");
            System.out.println("0. Volver");
            op = leerEntero("Opcion: ");
            switch (op) {
                case 1 -> {
                    String codigo = leerTexto("Codigo: ");
                    String destino = leerTexto("Destino: ");
                    String puerta = leerTexto("Puerta: ");
                    boolean ok = vuelos.registrar(new Vuelo(codigo, destino, puerta));
                    System.out.println(ok ? "true: vuelo registrado." : "false: ya existe un vuelo con ese codigo.");
                }
                case 2 -> {
                    Vuelo v = vuelos.buscar(leerTexto("Codigo: "));
                    System.out.println(v == null ? "null: el vuelo no existe." : "Encontrado: " + v);
                }
                case 3 -> {
                    Vuelo v = vuelos.eliminar(leerTexto("Codigo: "));
                    System.out.println(v == null ? "null: el vuelo no existia." : "Eliminado: " + v);
                }
                case 4 -> System.out.println("Vuelos: " + vuelos.listar());
                case 0 -> { }
                default -> System.out.println("Opcion no valida.");
            }
        } while (op != 0);
    }

    private static void menuCache() {
        int op;
        do {
            System.out.println("\n--- 8. CACHE DE CONSULTAS (LinkedHashMap) ---");
            System.out.println("1. Consultar vuelo");
            System.out.println("2. Codigos en cache");
            System.out.println("0. Volver");
            op = leerEntero("Opcion: ");
            switch (op) {
                case 1 -> {
                    Vuelo v = cache.consultar(leerTexto("Codigo: "));
                    System.out.println(v == null ? "null: el vuelo no existe." : "Vuelo: " + v);
                }
                case 2 -> System.out.println("Codigos en cache (menos a mas reciente): " + cache.codigosEnCache());
                case 0 -> { }
                default -> System.out.println("Opcion no valida.");
            }
        } while (op != 0);
    }
}