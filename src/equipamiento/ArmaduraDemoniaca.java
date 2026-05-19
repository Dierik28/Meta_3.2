package equipamiento;

import personajes.Personaje;

public class ArmaduraDemoniaca implements Armadura {
    public int getDefensa() {
        return 35;
    }

    public String getNombre() {
        return "Armadura de escamas de dragón";
    }


    public void proteger(Personaje portador, int daño) {
        int dañoFinal = daño - getDefensa();

        if (dañoFinal < 0) {
            dañoFinal = 0;
        }
        System.out.println(getNombre() + " protege a " + portador.getNombre() + ". Daño final: " + dañoFinal);
    }
}