package fabricas;

import equipamiento.Arma;
import equipamiento.ArmaElfica;
import equipamiento.Armadura;
import equipamiento.ArmaduraElfica;

public class FabricaElfica implements FabricaEquipamiento {
    public Arma crearArma() {
        return new ArmaElfica();
    }

    public Armadura crearArmadura() {
        return new ArmaduraElfica();
    }

    public String getTematica() {
        return "Élfico";
    }

    public String getBonusDescripcion() {
        return "+20 Puntería";
    }
}