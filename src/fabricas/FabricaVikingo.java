package fabricas;

import equipamiento.Arma;
import equipamiento.ArmaVikinga;
import equipamiento.Armadura;
import equipamiento.ArmaduraVikinga;

public class FabricaVikingo implements FabricaEquipamiento {
    public Arma crearArma() {
        return new ArmaVikinga();
    }

    public Armadura crearArmadura() {
        return new ArmaduraVikinga();
    }

    public String getTematica() {
        return "Vikingo";
    }

    public String getBonusDescripcion() {
        return "+15 Fuerza";
    }
}