package personajes;

import java.util.Random;
import equipamiento.Arma;
import equipamiento.Armadura;

public class Guerrero implements Personaje {
    private String nombre;
    private int nivel;
    private int vida;
    private int fuerza;
    private Arma arma;
    private Armadura armadura;

    public Guerrero(String nombre) {
        this.nombre = nombre;
        this.nivel = 1;
        this.vida = 100;
        this.fuerza = new Random().nextInt(6) + 15;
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

    public int getFuerza() {
        return fuerza;
    }

    public Arma getArma() {
        return arma;
    }

    public Armadura getArmadura() {
        return armadura;
    }

    public void aumentarFuerza(int cantidad) {
        fuerza += cantidad;
    }

    public void equipar(Arma arma, Armadura armadura) {
        this.arma = arma;
        this.armadura = armadura;
    }

    public int calcularDañoAtaque() {
        if (arma != null) {
            return arma.getDaño() + fuerza;
        }

        return fuerza;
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
            System.out.println(nombre + " ataca sin arma.");
            System.out.println("¡Golpe crítico! " + objetivo.getNombre() + " recibe " + daño + " de daño.");
            objetivo.recibirDaño(daño);
        }
    }

    public void subirNivel() {
        nivel++;
        vida += 20;
        fuerza += 3;
    }

    public String getClasePersonaje() {
        return "Guerrero";
    }

    public void mostrarInfo() {
        System.out.println(nombre + " el Guerrero - Nivel " + nivel + " | Vida: " + vida + " | Fuerza: " + fuerza);
    }
}