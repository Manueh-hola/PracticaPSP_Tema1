package es.studium.practica_psp;

import javax.swing.*;
import java.awt.*;

public class Vista extends JFrame {
    public JList<String> listaResultados;
    public JTextField campoExtension;
    public JButton botonBuscar;
    public JButton botonAbrir; 

    public Vista() {
        setTitle("Mis Ficheros");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);

        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));


        listaResultados = new JList<>();
        listaResultados.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scroll = new JScrollPane(listaResultados);
        panelPrincipal.add(scroll, BorderLayout.CENTER);


        JPanel panelInferior = new JPanel(new BorderLayout(5, 5));
        campoExtension = new JTextField();
        botonBuscar = new JButton("Buscar");

        JPanel panelBotones = new JPanel(new GridLayout(1, 2, 5, 5));
        panelBotones.add(botonBuscar);


        panelInferior.add(campoExtension, BorderLayout.CENTER);
        panelInferior.add(panelBotones, BorderLayout.EAST);

        panelPrincipal.add(panelInferior, BorderLayout.SOUTH);

        add(panelPrincipal);
    }
}
