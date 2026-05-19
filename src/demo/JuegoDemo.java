package demo;

import java.util.Scanner;
import fabricas.FabricaEquipamiento;
import juego.EquipadorPersonaje;
import juego.MenuJugador;
import personajes.Personaje;

public class JuegoDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        MenuJugador menu = new MenuJugador(scanner);
        EquipadorPersonaje equipador = new EquipadorPersonaje();

        Personaje personaje = menu.seleccionarPersonaje();

        FabricaEquipamiento fabricaEquipamiento = menu.seleccionarEquipamiento();

        equipador.equipar(personaje, fabricaEquipamiento);

        simularCombate(personaje, equipador);

        scanner.close();
    }

    private static void simularCombate(Personaje personaje, EquipadorPersonaje equipador) {
        int vidaGoblin = 70;
        int daño = equipador.obtenerDaño(personaje);

        System.out.println();
        System.out.println("¡COMBATE DE PRUEBA!");
        System.out.println(personaje.getNombre() + " ataca a un Goblin...");
        System.out.println("¡Golpe crítico! Goblin recibe " + daño + " de daño.");

        vidaGoblin -= daño;

        if (vidaGoblin <= 0) {
            System.out.println("Goblin ha sido derrotado.");
        } else {
            System.out.println("Goblin sigue de pie con " + vidaGoblin + " puntos de vida.");
        }
    }
}