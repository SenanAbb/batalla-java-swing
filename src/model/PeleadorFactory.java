package model;

import model.bestias.Orco;
import model.bestias.Trasgo;
import model.heroes.Elfo;
import model.heroes.Hobbit;
import model.heroes.Humano;

public class PeleadorFactory {
    public static Peleador crear(String tipo, String nombre, int vida, int armadura) {
        return switch (tipo.toLowerCase()) {
            case "elfo" -> new Elfo(nombre, vida, armadura);
            case "hobbit" -> new Hobbit(nombre, vida, armadura);
            case "humano" -> new Humano(nombre, vida, armadura);
            case "orco" -> new Orco(nombre, vida, armadura);
            case "trasgo" -> new Trasgo(nombre, vida, armadura);
            default -> throw new IllegalArgumentException("Tipo de peleador desconocido: " + tipo);
        };
    }
}
