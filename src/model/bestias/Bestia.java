package model.bestias;

import model.Peleador;

public abstract class Bestia extends Peleador {
    public Bestia(String nombre, int vida, int armadura) {
        super(nombre, vida, armadura);
    }

    @Override
    public int atacar(Peleador enemigo) {
        int dmg = (int) (Math.random() * 91);
        return Math.max(dmg - enemigo.getArmadura(), 0);
    }
}
