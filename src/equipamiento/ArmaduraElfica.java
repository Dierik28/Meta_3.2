package equipamiento;

import personajes.Personaje;

public class ArmaduraElfica implements Armadura {
    public int getDefensa() {
        return 20;
    }

    public String getNombre() {
        return "Túnica de hojas de árbol";
    }


    public void proteger(Personaje portador, int daño) {
        int dañoFinal = daño - getDefensa();

        if (dañoFinal < 0) {
            dañoFinal = 0;
        }

        System.out.println(getNombre() + " protege a " + portador.getNombre() + ". Daño final: " + dañoFinal);
    }
}