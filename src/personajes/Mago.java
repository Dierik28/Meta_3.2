package personajes;

import java.util.Random;
import equipamiento.Arma;
import equipamiento.Armadura;

public class Mago implements Personaje {
    private String nombre;
    private int nivel;
    private int vida;
    private int mana;
    private int dañoMagico;
    private Arma arma;
    private Armadura armadura;

    public Mago(String nombre) {
        this.nombre = nombre;
        this.nivel = 1;
        this.vida = 100;
        this.mana = new Random().nextInt(51) + 50;
        this.dañoMagico = 20;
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

    public int getMana() {
        return mana;
    }

    public int getDañoMagico() {
        return dañoMagico;
    }

    public Arma getArma() {
        return arma;
    }

    public Armadura getArmadura() {
        return armadura;
    }

    public void aumentarDañoMagico(int cantidad) {
        dañoMagico += cantidad;
    }

    public void equipar(Arma arma, Armadura armadura) {
        this.arma = arma;
        this.armadura = armadura;
    }

    public int calcularDañoAtaque() {
        if (arma != null) {
            return arma.getDaño() + dañoMagico;
        }

        return dañoMagico;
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
            System.out.println(nombre + " lanza un hechizo básico.");
            System.out.println("¡Ataque mágico! " + objetivo.getNombre() + " recibe " + daño + " de daño.");
            objetivo.recibirDaño(daño);
        }
    }

    public void subirNivel() {
        nivel++;
        vida += 20;
        mana += 10;
        dañoMagico += 5;
    }

    public String getClasePersonaje() {
        return "Mago";
    }

    public void mostrarInfo() {
        System.out.println(nombre + " el Mago - Nivel " + nivel + " | Vida: " + vida + " | Mana: " + mana + " | Daño mágico: " + dañoMagico);
    }
}