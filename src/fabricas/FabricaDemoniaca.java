package fabricas;

import equipamiento.Arma;
import equipamiento.ArmaDemoniaca;
import equipamiento.Armadura;
import equipamiento.ArmaduraDemoniaca;

public class FabricaDemoniaca implements FabricaEquipamiento {
    public Arma crearArma() {
        return new ArmaDemoniaca();
    }

    public Armadura crearArmadura() {
        return new ArmaduraDemoniaca();
    }

    public String getTematica() {
        return "Demoníaco";
    }

    public String getBonusDescripcion() {
        return "+25 Daño mágico";
    }
}