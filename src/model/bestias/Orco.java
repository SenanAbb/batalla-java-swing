package model.bestias;

import model.Peleador;

public class Orco extends Bestia {
    public Orco(String nombre, int vida, int armadura) {
        super(nombre, vida, armadura);
    }

    @Override
    public int atacar(Peleador enemigo) {
        int orgArmor = enemigo.getArmadura();
        enemigo.setArmadura((int) (orgArmor * 0.9));
        int dmg = super.atacar(enemigo);
        enemigo.setArmadura(orgArmor);
        return dmg;
    }
}
