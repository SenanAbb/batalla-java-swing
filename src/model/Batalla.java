package model;

import model.bestias.Bestia;
import model.bestias.Orco;
import model.bestias.Trasgo;
import model.heroes.Elfo;
import model.heroes.Heroe;
import model.heroes.Hobbit;
import model.heroes.Humano;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

import java.util.List;
import java.util.function.Consumer;

public class Batalla {
    private List<Heroe> heroes;
    private List<Bestia> bestias;
    private Consumer<String> log;

    public Batalla(List<Heroe> heroes, List<Bestia> bestias, Consumer<String> log) {
        this.heroes = heroes;
        this.bestias = bestias;
        this.log = log;
    }

    private void log(String mensaje) {
        log.accept(mensaje + "\n");
    }

    public void iniciar() {
        int turno = 1;
        log("\n🔥 ¡Comienza la batalla!");

        while (!heroes.isEmpty() && !bestias.isEmpty()) {
            log("\n--- Turno " + turno + " ---");
            mostrarEstado();

            int size = Math.min(heroes.size(), bestias.size());
            for (int i = 0; i < size; i++) {
                Heroe heroe = heroes.get(i);
                Bestia bestia = bestias.get(i);

                if (heroe.estaVivo() && bestia.estaVivo()) {
                    pelear(heroe, bestia);
                }
            }

            heroes.removeIf(heroe -> !heroe.estaVivo());
            bestias.removeIf(bestia -> !bestia.estaVivo());
            turno++;
        }

        if (heroes.isEmpty()) log("\n💀 Las Bestias han ganado.");
        else log("\n🏆 Los Héroes han triunfado.");
    }

    private void pelear(Peleador a, Peleador b) {
        int dmgA = a.atacar(b);
        b.recibirDano(dmgA);

        int dmgB = 0;
        if (b.estaVivo()) {
            dmgB = b.atacar(a);
            a.recibirDano(dmgB);
        }

        String claseA = a.getClass().getSimpleName();
        String claseB = b.getClass().getSimpleName();

        String efectoA = "";
        String efectoB = "";

        if (a instanceof Elfo && b instanceof Orco) efectoA = "(Rabia +5 daño)";
        if (a instanceof Hobbit && b instanceof Trasgo) efectoA = "(Miedo -5 daño)";
        if (b instanceof Orco) efectoB = "(Raja armadura enemigo -10%)";

        log("[" + claseA + "] " + a.getNombre() + " ataca con " + dmgA + " " + efectoA + " → Vida de [" + claseB + "] " + b.getNombre() + ": " + b.getVida());

        if (b.estaVivo()) {
            log("[" + claseB + "] " + b.getNombre() + " ataca con " + dmgB + " " + efectoB + " → Vida de [" + claseA + "] " + a.getNombre() + ": " + a.getVida());
        } else {
            log("[" + claseB + "] " + b.getNombre() + " ha sido derrotado y no puede atacar.");
        }
    }

    private void mostrarEstado() {
        log("\n📊 Estado de los peleadores:");

        log("Héroes:");
        for (Heroe h : heroes) {
            log(" - " + h.getNombre() + " | Vida: " + h.getVida() + " | Armadura: " + h.getArmadura());
        }

        log("Bestias:");
        for (Bestia b : bestias) {
            log(" - " + b.getNombre() + " | Vida: " + b.getVida() + " | Armadura: " + b.getArmadura());
        }

        log("\n");
    }
}

