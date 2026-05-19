package equipamiento;

import personajes.Personaje;

public class ArmaduraVikinga implements Armadura {
    public int getDefensa() {
        return 30;
    }


    public String getNombre() {
        return "Armadura de cuero y metal";
    }

    public void proteger(Personaje portador, int daño) {
        int dañoFinal = daño - getDefensa();

        if (dañoFinal < 0) {
            dañoFinal = 0;
        }

        System.out.println(getNombre() + " protege a " + portador.getNombre() + ". Daño final: " + dañoFinal);
    }
}