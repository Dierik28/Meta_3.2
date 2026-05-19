package juego;

import java.util.Scanner;
import fabricas.FabricaArquero;
import fabricas.FabricaDemoniaca;
import fabricas.FabricaElfica;
import fabricas.FabricaEquipamiento;
import fabricas.FabricaGuerrero;
import fabricas.FabricaMago;
import fabricas.FabricaPersonajes;
import fabricas.FabricaVikingo;
import personajes.Personaje;

public class MenuJugador {
    private Scanner scanner;

    public MenuJugador(Scanner scanner) {
        this.scanner = scanner;
    }

    public Personaje seleccionarPersonaje() {
        System.out.println("=== GUILD QUEST STUDIOS - CREADOR DE PERSONAJES ===");
        System.out.println("Selecciona tu clase:");
        System.out.println("1. Guerrero (Fuerza bruta)");
        System.out.println("2. Mago (Poder arcano)");
        System.out.println("3. Arquero (Precisión letal)");

        int opcion = leerOpcion(1, 3);

        FabricaPersonajes fabrica;
        String clase;

        if (opcion == 1) {
            fabrica = new FabricaGuerrero();
            clase = "guerrero";
        } else if (opcion == 2) {
            fabrica = new FabricaMago();
            clase = "mago";
        } else {
            fabrica = new FabricaArquero();
            clase = "arquero";
        }

        System.out.print("Ingresa el nombre de tu " + clase + ": ");
        String nombre = scanner.nextLine();

        while (nombre.trim().isEmpty()) {
            System.out.print("El nombre no puede estar vacío. Ingresa el nombre de tu " + clase + ": ");
            nombre = scanner.nextLine();
        }

        Personaje personaje = fabrica.crearPersonaje(nombre);

        System.out.println();
        System.out.println("--- Personaje CREADO ---");
        personaje.mostrarInfo();

        return personaje;
    }

    public FabricaEquipamiento seleccionarEquipamiento() {
        System.out.println();
        System.out.println("Selecciona tu estilo de equipamiento:");
        System.out.println("1. Vikingo (+15 Fuerza)");
        System.out.println("2. Élfico (+20 Puntería)");
        System.out.println("3. Demoníaco (+25 Daño mágico)");

        int opcion = leerOpcion(1, 3);

        if (opcion == 1) {
            return new FabricaVikingo();
        } else if (opcion == 2) {
            return new FabricaElfica();
        } else {
            return new FabricaDemoniaca();
        }
    }

    private int leerOpcion(int minimo, int maximo) {
        int opcion = 0;
        boolean valida = false;

        while (!valida) {
            System.out.print("Opción: ");

            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine();

                if (opcion >= minimo && opcion <= maximo) {
                    valida = true;
                } else {
                    System.out.println("Opción fuera de rango. Intenta nuevamente.");
                }
            } else {
                System.out.println("Entrada inválida. Debes ingresar un número.");
                scanner.nextLine();
            }
        }

        return opcion;
    }
}