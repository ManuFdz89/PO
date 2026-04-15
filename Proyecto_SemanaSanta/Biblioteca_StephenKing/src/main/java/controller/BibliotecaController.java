package controller;

import model.Libro;
import java.util.ArrayList;

public class BibliotecaController {

    private ArrayList<Libro> listaLibros;

    public BibliotecaController() {
        this.listaLibros = new ArrayList<>();
    }

    public void cargarLibros(ArrayList<Libro> libros) {
        this.listaLibros = libros;
    }

    public ArrayList<Libro> getListaLibros() {
        return listaLibros;
    }

    public Libro buscarPorId(int id) {
        for (Libro l : listaLibros) {
            if (l.getId() == id) {
                return l;
            }
        }
        return null;
    }
}