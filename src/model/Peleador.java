package model;

public abstract class Peleador {
    private String nombre;
    private int vida;
    private int armadura;

    public Peleador(String nombre, int vida, int armadura) {
        this.nombre = nombre;
        this.vida = vida;
        this.armadura = armadura;
    }

    public static Peleador crear() {
        return null;
    }

    public boolean estaVivo() {
        return this.vida > 0;
    }

    public void recibirDano(int dano) {
        this.vida -= dano;
        if (this.vida < 0) this.vida = 0;
    }

    public abstract int atacar(Peleador enemigo);

    public int getArmadura() {
        return armadura;
    }

    public void setArmadura(int armadura) {
        this.armadura = armadura;
    }

    public String getNombre() {
        return nombre;
    }

    public int getVida() {
        return vida;
    }

    @Override
    public String toString() {
        return nombre + " (Vida: " + vida + ", Armadura: " + armadura + ")";
    }
}
