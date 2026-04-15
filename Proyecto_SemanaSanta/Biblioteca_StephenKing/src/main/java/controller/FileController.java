package controller;

import model.Libro;
import java.io.*;
import java.util.ArrayList;

public class FileController {

    private static final String CARPETA_RESOURCES = "src/main/resources/";
    private static final String NOMBRE_FICHERO = CARPETA_RESOURCES + "favoritos.obj";

    public void exportarFavoritos(ArrayList<Libro> listaFavs) {
        File directorio = new File(CARPETA_RESOURCES);
        if (!directorio.exists()) {
            directorio.mkdirs();
        }

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(NOMBRE_FICHERO))) {
            oos.writeObject(listaFavs);
            System.out.println("Archivo guardado en: " + NOMBRE_FICHERO);
        } catch (IOException e) {
            System.out.println("Error al exportar: " + e.getMessage());
        }
    }

    public ArrayList<Libro> importarFavoritos() {
        File file = new File(NOMBRE_FICHERO);
        if (!file.exists()) {
            System.out.println("Aviso: No existe el archivo de favoritos en " + NOMBRE_FICHERO);
            return new ArrayList<>();
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(NOMBRE_FICHERO))) {
            return (ArrayList<Libro>) ois.readObject();
        } catch (Exception e) {
            System.out.println("Error al importar favoritos: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}