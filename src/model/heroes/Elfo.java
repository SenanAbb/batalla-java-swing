package model.heroes;

import model.Peleador;
import model.bestias.Orco;

public class Elfo extends Heroe{
    public Elfo(String nombre, int vida, int armadura) {
        super(nombre, vida, armadura);
    }

    @Override
    public int atacar(Peleador enemigo) {
        int dmg = super.atacar(enemigo);
        if (enemigo instanceof Orco) dmg += 10;
        return dmg;
    }
}
