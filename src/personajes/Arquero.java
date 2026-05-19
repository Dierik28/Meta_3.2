package personajes;

import java.util.Random;
import equipamiento.Arma;
import equipamiento.Armadura;

public class Arquero implements Personaje {
    private String nombre;
    private int nivel;
    private int vida;
    private int punteria;
    private Arma arma;
    private Armadura armadura;

    public Arquero(String nombre) {
        this.nombre = nombre;
        this.nivel = 1;
        this.vida = 100;
        this.punteria = new Random().nextInt(21) + 70;
    }

    public String getNombre() {
        return nombre;
    }

    public int getNivel() {
        return nivel;
    }

    public int getVida() {
        return vida;
    }

    public int getPunteria() {
        return punteria;
    }

    public Arma getArma() {
        return arma;
    }

    public Armadura getArmadura() {
        return armadura;
    }

    public void aumentarPunteria(int cantidad) {
        punteria += cantidad;
    }

    public void equipar(Arma arma, Armadura armadura) {
        this.arma = arma;
        this.armadura = armadura;
    }

    public int calcularDañoAtaque() {
        if (arma != null) {
            return arma.getDaño() + punteria;
        }

        return punteria;
    }

    public void recibirDaño(int daño) {
        int dañoFinal = daño;

        if (armadura != null) {
            dañoFinal -= armadura.getDefensa();
        }

        if (dañoFinal < 0) {
            dañoFinal = 0;
        }

        vida -= dañoFinal;

        if (vida < 0) {
            vida = 0;
        }

        System.out.println(nombre + " recibe " + dañoFinal + " de daño. Vida actual: " + vida);
    }

    public void atacar(Personaje objetivo) {
        int daño = calcularDañoAtaque();

        if (arma != null) {
            arma.usar(this, objetivo);
        } else {
            System.out.println(nombre + " dispara una flecha básica.");
            System.out.println("¡Disparo preciso! " + objetivo.getNombre() + " recibe " + daño + " de daño.");
            objetivo.recibirDaño(daño);
        }
    }

    public void subirNivel() {
        nivel++;
        vida += 20;
        punteria += 4;
    }

    public String getClasePersonaje() {
        return "Arquero";
    }

    public void mostrarInfo() {
        System.out.println(nombre + " el Arquero - Nivel " + nivel + " | Vida: " + vida + " | Puntería: " + punteria);
    }
}