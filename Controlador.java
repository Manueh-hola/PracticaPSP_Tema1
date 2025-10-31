package es.studium.practica_psp;

import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;

public class Controlador implements ActionListener {
    private Vista vista;
    private Modelo modelo;

    public Controlador(Vista vista, Modelo modelo) {
        this.vista = vista;
        this.modelo = modelo;

        vista.botonBuscar.addActionListener(this);



        vista.listaResultados.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) { 
                    abrirArchivo(); 
                }
            }
        });
    }

    private void buscarArchivos() {
        String extension = vista.campoExtension.getText();

        ArrayList<String> archivos = modelo.buscarArchivos(extension);

        String[] resultados = new String[archivos.size()];
        for (int i = 0; i < archivos.size(); i++) {
            resultados[i] = archivos.get(i);
        }

        vista.listaResultados.setListData(resultados);
    }

    private void abrirArchivo() {
        String archivo = vista.listaResultados.getSelectedValue();
        if (archivo != null && archivo.endsWith(".exe")) {
            try {
                Runtime.getRuntime().exec(archivo);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.botonBuscar) {
            buscarArchivos();
        }
    }
}
