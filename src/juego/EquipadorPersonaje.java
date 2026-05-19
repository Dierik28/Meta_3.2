package juego;

import equipamiento.Arma;
import equipamiento.Armadura;
import fabricas.FabricaDemoniaca;
import fabricas.FabricaElfica;
import fabricas.FabricaEquipamiento;
import fabricas.FabricaVikingo;
import personajes.Arquero;
import personajes.Guerrero;
import personajes.Mago;
import personajes.Personaje;

public class EquipadorPersonaje {
    public void equipar(Personaje personaje, FabricaEquipamiento fabrica) {
        Arma arma = fabrica.crearArma();
        Armadura armadura = fabrica.crearArmadura();

        System.out.println();
        System.out.println("--- ESTADÍSTICAS ANTES DEL EQUIPAMIENTO ---");
        personaje.mostrarInfo();

        aplicarBonus(personaje, fabrica);
        colocarEquipo(personaje, arma, armadura);

        System.out.println();
        System.out.println("--- EQUIPAMIENTO OBTENIDO ---");
        System.out.println("Arma: " + arma.getNombre() + " (Daño: " + arma.getDaño() + ")");
        System.out.println("Armadura: " + armadura.getNombre() + " (Defensa: " + armadura.getDefensa() + ")");

        System.out.println();
        System.out.println("--- " + personaje.getNombre() + " EQUIPADO ---");
        personaje.mostrarInfo();
        System.out.println("Daño de ataque: " + obtenerDaño(personaje));
    }

    private void aplicarBonus(Personaje personaje, FabricaEquipamiento fabrica) {
        if (personaje instanceof Guerrero && fabrica instanceof FabricaVikingo) {
            ((Guerrero) personaje).aumentarFuerza(15);
        } else if (personaje instanceof Arquero && fabrica instanceof FabricaElfica) {
            ((Arquero) personaje).aumentarPunteria(20);
        } else if (personaje instanceof Mago && fabrica instanceof FabricaDemoniaca) {
            ((Mago) personaje).aumentarDañoMagico(25);
        }
    }

    private void colocarEquipo(Personaje personaje, Arma arma, Armadura armadura) {
        if (personaje instanceof Guerrero) {
            ((Guerrero) personaje).equipar(arma, armadura);
        } else if (personaje instanceof Mago) {
            ((Mago) personaje).equipar(arma, armadura);
        } else if (personaje instanceof Arquero) {
            ((Arquero) personaje).equipar(arma, armadura);
        }
    }

    public int obtenerDaño(Personaje personaje) {
        if (personaje instanceof Guerrero) {
            return ((Guerrero) personaje).calcularDañoAtaque();
        } else if (personaje instanceof Mago) {
            return ((Mago) personaje).calcularDañoAtaque();
        } else if (personaje instanceof Arquero) {
            return ((Arquero) personaje).calcularDañoAtaque();
        }

        return 0;
    }
}