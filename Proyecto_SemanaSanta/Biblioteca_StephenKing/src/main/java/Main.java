import controller.APIController;
import controller.BibliotecaController;
import controller.FileController;
import model.Libro;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        APIController api = new APIController();
        BibliotecaController biblioCtrl = new BibliotecaController();
        FileController fileCtrl = new FileController();

        ArrayList<Libro> listaFavoritos = new ArrayList<>();

        int opcion;

        do {
            System.out.println("\n====================================");
            System.out.println("   BIBLIOTECA DE STEPHEN KING");
            System.out.println("====================================");
            System.out.println("1. Importar libros (API)");
            System.out.println("2. Buscar información libro (ID)");
            System.out.println("3. Seleccionar favorito (ID)");
            System.out.println("4. Exportar favoritos");
            System.out.println("5. Importar favoritos");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            try {
                opcion = teclado.nextInt();
            } catch (Exception e) {
                System.out.println("¡Error! Debes introducir un número.");
                teclado.nextLine();
                opcion = -1;
                continue;
            }

            switch (opcion) {
                case 1 -> {
                    System.out.println("Importando catálogo completo...");
                    ArrayList<Libro> libros = api.obtenerLibros();
                    biblioCtrl.cargarLibros(libros);
                    System.out.println("--- LISTA DE LIBROS DISPONIBLES ---");
                    for (Libro l : libros) {
                        System.out.printf("ID: [%d] - Título: %s%n", l.getId(), l.getTitle());
                    }
                    System.out.println("-----------------------------------");
                    System.out.println("Total: " + libros.size() + " libros importados.");
                }
                case 2 -> {
                    System.out.print("Introduce el ID del libro para consultar en la API: ");
                    int id = teclado.nextInt();
                    Libro l = api.buscarLibroPorID(id);
                    if (l != null) {
                        System.out.println("DATOS DESDE LA API:");
                        System.out.println(l);
                    }
                }

                case 3 -> {
                    System.out.print("Introduce el ID del libro para añadir a FAVORITOS: ");
                    int idFav = teclado.nextInt();
                    Libro libroFav = biblioCtrl.buscarPorId(idFav);
                    if (libroFav != null) {
                        listaFavoritos.add(libroFav);
                        System.out.println("'" + libroFav.getTitle() + "' añadido a tu lista de favoritos.");
                    } else {
                        System.out.println("ID no válido. Asegúrate de haber importado los libros primero.");
                    }
                }

                case 4 -> {
                    if (listaFavoritos.isEmpty()) {
                        System.out.println("Tu lista de favoritos está vacía. Añade alguno antes de exportar.");
                    } else {
                        fileCtrl.exportarFavoritos(listaFavoritos);
                    }
                }

                case 5 -> {
                    System.out.println("Cargando favoritos desde el archivo...");
                    listaFavoritos = fileCtrl.importarFavoritos();
                    if (listaFavoritos.isEmpty()) {
                        System.out.println("No hay favoritos guardados o el archivo está vacío.");
                    } else {
                        System.out.println("--- TUS LIBROS FAVORITOS ---");
                        for (Libro fav : listaFavoritos) {
                            System.out.println(fav);
                        }
                    }
                }

                case 0 -> System.out.println("Saliendo del sistema...");

                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);

        teclado.close();
    }
}