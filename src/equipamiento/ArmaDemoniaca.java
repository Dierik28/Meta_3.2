package equipamiento;

import personajes.Arquero;
import personajes.Guerrero;
import personajes.Mago;
import personajes.Personaje;

public class ArmaDemoniaca implements Arma {

    public int getDaño() {
        return 50;
    }

    public String getNombre() {
        return "Espada de fuego infernal";
    }

    public void usar(Personaje portador, Personaje objetivo) {
        int daño = calcularDaño(portador);

        System.out.println(portador.getNombre() + " ataca con " + getNombre() + ".");
        System.out.println("¡Llamas infernales! " + objetivo.getNombre() + " recibe " + daño + " de daño.");
        objetivo.recibirDaño(daño);
    }

    private int calcularDaño(Personaje portador) {
        if (portador instanceof Guerrero) {
            return ((Guerrero) portador).calcularDañoAtaque();
        } else if (portador instanceof Mago) {
            return ((Mago) portador).calcularDañoAtaque();
        } else if (portador instanceof Arquero) {
            return ((Arquero) portador).calcularDañoAtaque();
        }

        return getDaño();
    }
}