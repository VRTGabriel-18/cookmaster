package cookmaster.modelo;

import java.util.ArrayList;
import java.util.List;

public class Receta {
    private String nombre;
    private int tiempoPreparacion;
    private TipoReceta tipo;
    private List<Ingrediente> ingredientes;
    private List<Paso> pasos;
    
    // Atributos específicos por tipo
    private String nivelDulce;      // Para POSTRE
    private boolean esFrio;         // Para BEBIDA
    private boolean esPicante;      // Para PLATO_FUERTE

    // Constructor privado para usar con Builder
    private Receta() {
        this.ingredientes = new ArrayList<>();
        this.pasos = new ArrayList<>();
    }

    // Getters
    public String getNombre() { return nombre; }
    public int getTiempoPreparacion() { return tiempoPreparacion; }
    public TipoReceta getTipo() { return tipo; }
    public List<Ingrediente> getIngredientes() { return new ArrayList<>(ingredientes); }
    public List<Paso> getPasos() { return new ArrayList<>(pasos); }
    public String getNivelDulce() { return nivelDulce; }
    public boolean isEsFrio() { return esFrio; }
    public boolean isEsPicante() { return esPicante; }

    // Método para mostrar detalles completos
    public void mostrarDetalles() {
        System.out.println("\n--- Detalle de Receta ---");
        System.out.printf("Nombre: %s\n", nombre);
        System.out.printf("Tipo: %s\n", tipo);
        System.out.printf("Tiempo de preparación: %d min\n", tiempoPreparacion);
        
        System.out.printf("\nIngredientes (%d):\n", ingredientes.size());
        for (int i = 0; i < ingredientes.size(); i++) {
            System.out.printf("%d) %s\n", i + 1, ingredientes.get(i));
        }
        
        System.out.printf("\nPasos (%d):\n", pasos.size());
        for (Paso paso : pasos) {
            System.out.println(paso);
        }
        
        System.out.println("\nEtiquetas / Atributos adicionales:");
        switch (tipo) {
            case POSTRE:
                System.out.printf("- Nivel de dulce: %s\n", nivelDulce);
                break;
            case BEBIDA:
                System.out.printf("- Bebida fría: %s\n", esFrio ? "Sí" : "No");
                break;
            case PLATO_FUERTE:
                System.out.printf("- Es picante: %s\n", esPicante ? "Sí" : "No");
                break;
        }
    }

    // Builder estático interno
    public static class Builder {
        private Receta receta;

        public Builder() {
            this.receta = new Receta();
        }

        public Builder setNombre(String nombre) {
            receta.nombre = nombre;
            return this;
        }

        public Builder setTiempoPreparacion(int tiempo) {
            receta.tiempoPreparacion = tiempo;
            return this;
        }

        public Builder setTipo(TipoReceta tipo) {
            receta.tipo = tipo;
            return this;
        }

        public Builder agregarIngrediente(Ingrediente ingrediente) {
            receta.ingredientes.add(ingrediente);
            return this;
        }

        public Builder agregarPaso(Paso paso) {
            receta.pasos.add(paso);
            return this;
        }

        public Builder setNivelDulce(String nivelDulce) {
            if (receta.tipo == TipoReceta.POSTRE) {
                receta.nivelDulce = nivelDulce;
            }
            return this;
        }

        public Builder setEsFrio(boolean esFrio) {
            if (receta.tipo == TipoReceta.BEBIDA) {
                receta.esFrio = esFrio;
            }
            return this;
        }

        public Builder setEsPicante(boolean esPicante) {
            if (receta.tipo == TipoReceta.PLATO_FUERTE) {
                receta.esPicante = esPicante;
            }
            return this;
        }

        public Receta build() {
            // Validaciones básicas
            if (receta.nombre == null || receta.nombre.trim().isEmpty()) {
                throw new IllegalStateException("El nombre de la receta es obligatorio");
            }
            if (receta.tipo == null) {
                throw new IllegalStateException("El tipo de receta es obligatorio");
            }
            if (receta.ingredientes.isEmpty()) {
                throw new IllegalStateException("La receta debe tener al menos un ingrediente");
            }
            if (receta.pasos.isEmpty()) {
                throw new IllegalStateException("La receta debe tener al menos un paso");
            }
            
            return receta;
        }
    }
}