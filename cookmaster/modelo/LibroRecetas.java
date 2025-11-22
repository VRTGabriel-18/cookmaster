package cookmaster.modelo;

import java.util.ArrayList;
import java.util.List;

public class LibroRecetas {
    private static LibroRecetas instance;
    private List<Receta> recetas;

    // Constructor privado para Singleton
    private LibroRecetas() {
        this.recetas = new ArrayList<>();
    }

    // Método estático para obtener la instancia única
    public static LibroRecetas getInstance() {
        if (instance == null) {
            instance = new LibroRecetas();
        }
        return instance;
    }

    // Métodos de gestión de recetas
    public void agregarReceta(Receta receta) {
        recetas.add(receta);
        System.out.printf("→ Receta creada: %s\n", receta.getNombre());
        System.out.printf("→ Ingredientes añadidos: %d\n", receta.getIngredientes().size());
        System.out.printf("→ Pasos añadidos: %d\n", receta.getPasos().size());
        System.out.println("Receta guardada en el Libro de Recetas.\n");
    }

    public List<Receta> getRecetas() {
        return new ArrayList<>(recetas);
    }

    public Receta buscarPorNombre(String nombre) {
        return recetas.stream()
                .filter(receta -> receta.getNombre().equalsIgnoreCase(nombre))
                .findFirst()
                .orElse(null);
    }

    public int getTotalRecetas() {
        return recetas.size();
    }

    public void mostrarRecetasRegistradas() {
        System.out.println("Listado de recetas registradas:");
        for (int i = 0; i < recetas.size(); i++) {
            Receta receta = recetas.get(i);
            System.out.printf("%d. %s (%s) – Tiempo: %d min\n", 
                i + 1, receta.getNombre(), receta.getTipo(), receta.getTiempoPreparacion());
        }
    }

    public void mostrarDetallesLibro() {
        System.out.println("\nDetalles del Libro de Recetas:");
        System.out.printf("Total recetas almacenadas: %d\n", getTotalRecetas());
        System.out.println("Instancia del libro: OK (Singleton activo)");
    }
}