package es.studium.practica_psp;

import java.io.File;
import java.util.ArrayList;

public class Modelo {

    public ArrayList<String> buscarArchivos(String extension) {
        ArrayList<String> resultados = new ArrayList<>();
        File carpeta = new File("C:\\Users\\");
        buscarEnCarpeta(carpeta, extension.toLowerCase(), resultados);
        return resultados;
    }

    private void buscarEnCarpeta(File carpeta, String extension, ArrayList<String> resultados) {

        try {
          File[]  archivos = carpeta.listFiles();
          
          if (archivos != null) {
              for (File archivo : archivos) {
                  if (archivo.isDirectory()) {
                      buscarEnCarpeta(archivo, extension, resultados);
                  } else {
                      String nombre = archivo.getName().toLowerCase();
                      if (nombre.endsWith("." + extension)) {
                          resultados.add(archivo.getAbsolutePath());
                      }
                  }
              }
          }
        } catch (SecurityException e) {
            return;
        }  
    }
}
