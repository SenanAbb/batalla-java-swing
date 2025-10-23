package model.heroes;

import model.Peleador;
import model.bestias.Trasgo;

public class Hobbit extends Heroe {
    public Hobbit(String nombre, int vida, int armadura) {
        super(nombre, vida, armadura);
    }

    @Override
    public int atacar(Peleador enemigo) {
        int dmg = super.atacar(enemigo);
        if (enemigo instanceof Trasgo) dmg -= 5;
        return dmg;
    }
}
