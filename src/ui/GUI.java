package ui;

import model.Batalla;
import model.Peleador;
import model.PeleadorFactory;
import model.bestias.Bestia;
import model.heroes.Heroe;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class GUI extends JFrame {
    private Batalla batalla;
    private List<Heroe> heroes = new ArrayList<>();
    private List<Bestia> bestias = new ArrayList<>();

    // Paneles principales
    private JPanel panelHeroes, panelBestias, panelLucha;
    private JTextField nombreHeroe, vidaHeroe, armaduraHeroe;
    private JComboBox<String> tipoHeroe;
    private JButton btnAgregarHeroe;

    private JTextField nombreBestia, vidaBestia, armaduraBestia;
    private JComboBox<String> tipoBestia;
    private JButton btnAgregarBestia;

    private JList<String> listaHeroes, listaBestias;
    private DefaultListModel<String> modeloHeroes, modeloBestias;
    private JButton btnSubirHeroe, btnBajarHeroe, btnEliminarHeroe;
    private JButton btnSubirBestia, btnBajarBestia, btnEliminarBestia;
    private JButton btnLucha;
    private JTextArea areaResultado;

    public GUI() {
        setTitle("Batalla por la Tierra Media");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLayout(new BorderLayout());

        initComponentes();
        initEventListeners();

        setVisible(true);
    }

    private void initComponentes() {
        // --- Panel de Heroes ---
        panelHeroes = new JPanel();
        panelHeroes.setBorder(BorderFactory.createTitledBorder("Heroes"));
        panelHeroes.setLayout(new GridLayout(5, 2, 5, 5));

        panelHeroes.add(new JLabel("Nombre:"));
        nombreHeroe = new JTextField();
        panelHeroes.add(nombreHeroe);

        panelHeroes.add(new JLabel("Tipo:"));
        tipoHeroe = new JComboBox<>(new String[]{"Elfo", "Humano", "Hobbit"});
        panelHeroes.add(tipoHeroe);

        panelHeroes.add(new JLabel("Vida:"));
        vidaHeroe = new JTextField();
        panelHeroes.add(vidaHeroe);

        panelHeroes.add(new JLabel("Armadura:"));
        armaduraHeroe = new JTextField();
        panelHeroes.add(armaduraHeroe);

        btnAgregarHeroe = new JButton("Añadir");
        panelHeroes.add(btnAgregarHeroe);

        // --- Panel de Bestias ---
        panelBestias = new JPanel();
        panelBestias.setBorder(BorderFactory.createTitledBorder("Bestias"));
        panelBestias.setLayout(new GridLayout(5, 2, 5, 5));

        panelBestias.add(new JLabel("Nombre:"));
        nombreBestia = new JTextField();
        panelBestias.add(nombreBestia);

        panelBestias.add(new JLabel("Tipo:"));
        tipoBestia = new JComboBox<>(new String[]{"Orco", "Trasgo"});
        panelBestias.add(tipoBestia);

        panelBestias.add(new JLabel("Vida:"));
        vidaBestia = new JTextField();
        panelBestias.add(vidaBestia);

        panelBestias.add(new JLabel("Armadura:"));
        armaduraBestia = new JTextField();
        panelBestias.add(armaduraBestia);

        btnAgregarBestia = new JButton("Añadir");
        panelBestias.add(btnAgregarBestia);

        // --- Panel de lucha ---
        panelLucha = new JPanel();
        panelLucha.setLayout(new BorderLayout());

        // Listas
        modeloHeroes = new DefaultListModel<>();
        listaHeroes = new JList<>(modeloHeroes);
        JScrollPane scrollHeroes = new JScrollPane(listaHeroes);

        modeloBestias = new DefaultListModel<>();
        listaBestias = new JList<>(modeloBestias);
        JScrollPane scrollBestias = new JScrollPane(listaBestias);

        // Paneles de botones para cada lista
        JPanel panelBotonesHeroes = new JPanel(new FlowLayout());
        btnSubirHeroe = new JButton("Subir");
        btnBajarHeroe = new JButton("Bajar");
        btnEliminarHeroe = new JButton("Eliminar");
        panelBotonesHeroes.add(btnSubirHeroe);
        panelBotonesHeroes.add(btnBajarHeroe);
        panelBotonesHeroes.add(btnEliminarHeroe);

        JPanel panelBotonesBestias = new JPanel(new FlowLayout());
        btnSubirBestia = new JButton("Subir");
        btnBajarBestia = new JButton("Bajar");
        btnEliminarBestia = new JButton("Eliminar");
        panelBotonesBestias.add(btnSubirBestia);
        panelBotonesBestias.add(btnBajarBestia);
        panelBotonesBestias.add(btnEliminarBestia);

        // Paneles internos para listas + botones
        JPanel panelListaHeroes = new JPanel(new BorderLayout());
        panelListaHeroes.add(scrollHeroes, BorderLayout.CENTER);
        panelListaHeroes.add(panelBotonesHeroes, BorderLayout.SOUTH); // botones abajo

        JPanel panelListaBestias = new JPanel(new BorderLayout());
        panelListaBestias.add(scrollBestias, BorderLayout.CENTER);
        panelListaBestias.add(panelBotonesBestias, BorderLayout.SOUTH); // botones abajo

        panelLucha.add(panelListaHeroes, BorderLayout.WEST);
        panelLucha.add(panelListaBestias, BorderLayout.EAST);

        // Botón de lucha y área de resultados
        btnLucha = new JButton("¡LUCHA!");
        areaResultado = new JTextArea(10, 50);
        areaResultado.setEditable(false);
        JScrollPane scrollResultados = new JScrollPane(areaResultado);

        JPanel panelSur = new JPanel(new BorderLayout());
        panelSur.add(btnLucha, BorderLayout.NORTH);
        panelSur.add(scrollResultados, BorderLayout.CENTER);

        // --- Agregar todo al JFrame ---
        JPanel panelSuperior = new JPanel(new GridLayout(1, 2));
        panelSuperior.add(panelHeroes);
        panelSuperior.add(panelBestias);

        add(panelSuperior, BorderLayout.NORTH);
        add(panelLucha, BorderLayout.CENTER);
        add(panelSur, BorderLayout.SOUTH);
    }

    private void initEventListeners() {
        btnAgregarHeroe.addActionListener(e -> {
            try {
                String nombre = nombreHeroe.getText().trim();
                String tipo = (String) tipoHeroe.getSelectedItem();
                int vida = Integer.parseInt(vidaHeroe.getText().trim());
                int armadura = Integer.parseInt(armaduraHeroe.getText().trim());

                if (nombre.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "El nombre no puede estar vacío");
                    return;
                }

                Peleador heroe = PeleadorFactory.crear(tipo, nombre, vida, armadura);
                heroes.add((Heroe) heroe);

                modeloHeroes.addElement(nombre + " - " + tipo + " (" + vida + ", " + armadura + ")");

                nombreHeroe.setText("");
                vidaHeroe.setText("");
                armaduraHeroe.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Vida y Armadura deben ser números enteros");
            }
        });
        btnAgregarBestia.addActionListener(e -> {
            try {
                String nombre = nombreBestia.getText().trim();
                String tipo = (String) tipoBestia.getSelectedItem();
                int vida = Integer.parseInt(vidaBestia.getText().trim());
                int armadura = Integer.parseInt(armaduraBestia.getText().trim());

                if (nombre.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "El nombre no puede estar vacío");
                    return;
                }

                Peleador bestia = PeleadorFactory.crear(tipo, nombre, vida, armadura);
                bestias.add((Bestia) bestia);

                modeloBestias.addElement(nombre + " - " + tipo + " (" + vida + ", " + armadura + ")");

                nombreBestia.setText("");
                vidaBestia.setText("");
                armaduraBestia.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Vida y Armadura deben ser números enteros");
            }
        });

        // Botones SUBIR/BAJAR/ELIMINAR heroe
        btnSubirHeroe.addActionListener(e -> {
            int index = listaHeroes.getSelectedIndex();
            if (index > 0) { // no es el primero
                String heroeActual = modeloHeroes.getElementAt(index);
                String heroeAnterior = modeloHeroes.getElementAt(index - 1);

                // Intercambiar posiciones
                modeloHeroes.set(index - 1, heroeActual);
                modeloHeroes.set(index, heroeAnterior);

                // Mantener la selección en el héroe movido
                listaHeroes.setSelectedIndex(index - 1);
            }
        });
        btnBajarHeroe.addActionListener(e -> {
            int index = listaHeroes.getSelectedIndex();
            if (index < heroes.size()) { // no es el ultimo
                String heroeActual = modeloHeroes.getElementAt(index);
                String heroePosterior = modeloHeroes.getElementAt(index + 1);

                // Intercambiar posiciones
                modeloHeroes.set(index + 1, heroeActual);
                modeloHeroes.set(index, heroePosterior);

                // Mantener la selección en el héroe movido
                listaHeroes.setSelectedIndex(index + 1);
            }
        });
        btnEliminarHeroe.addActionListener(e -> {
            int index = listaHeroes.getSelectedIndex();
            if (index != -1) {
                heroes.remove(index);
                modeloHeroes.remove(index);
            } else {
                JOptionPane.showMessageDialog(this, "Selecciona un héroe para eliminar.");
            }
        });

        // Botones SUBIR/BAJAR/ELIMINAR bestia
        btnSubirBestia.addActionListener(e -> {
            int index = listaBestias.getSelectedIndex();
            if (index > 0) { // no es el primero
                String bestiaActual = modeloBestias.getElementAt(index);
                String bestiaAnterior = modeloBestias.getElementAt(index - 1);

                // Intercambiar posiciones
                modeloBestias.set(index - 1, bestiaActual);
                modeloBestias.set(index, bestiaAnterior);

                // Mantener la selección en el héroe movido
                listaBestias.setSelectedIndex(index - 1);
            }
        });
        btnBajarBestia.addActionListener(e -> {
            int index = listaBestias.getSelectedIndex();
            if (index < bestias.size()) { // no es el ultimo
                String bestiaActual = modeloBestias.getElementAt(index);
                String bestiaPosterior = modeloBestias.getElementAt(index + 1);

                // Intercambiar posiciones
                modeloBestias.set(index + 1, bestiaActual);
                modeloBestias.set(index, bestiaPosterior);

                // Mantener la selección en el héroe movido
                listaBestias.setSelectedIndex(index + 1);
            }
        });
        btnEliminarBestia.addActionListener(e -> {
            int index = listaBestias.getSelectedIndex();
            if (index != -1) {
                bestias.remove(index);
                modeloBestias.remove(index);
            } else {
                JOptionPane.showMessageDialog(this, "Selecciona una bestia para eliminar.");
            }
        });

        // Botón LUCHA
        btnLucha.addActionListener(e -> {
            if (heroes.isEmpty() || bestias.isEmpty()) {
                areaResultado.append("⚠️ Debes añadir al menos un héroe y una bestia antes de luchar.\n");
                return;
            }

            Batalla batalla = new Batalla(heroes, bestias, mensaje -> {
                areaResultado.append(mensaje + "\n");
                areaResultado.setCaretPosition(areaResultado.getDocument().getLength());
            });

            // Iniciar batalla en un hilo separado para no congelar la UI
            new Thread(batalla::iniciar).start();
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(GUI::new);
    }
}
