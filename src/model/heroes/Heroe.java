package model.heroes;

import model.Peleador;

public abstract class Heroe extends Peleador {
    public Heroe(String nombre, int vida, int armadura) {
        super(nombre, vida, armadura);
    }

    @Override
    public int atacar(Peleador enemigo) {
        int dmg1 = (int) (Math.random() * 101);
        int dmg2 = (int) (Math.random() * 101);
        int baseDmg = Math.max(dmg1, dmg2);
        return Math.max(baseDmg - enemigo.getArmadura(), 0);
    }
}
