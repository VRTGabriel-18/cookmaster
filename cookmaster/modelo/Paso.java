package cookmaster.modelo;

public class Paso {
    private int numero;
    private String descripcion;

    public Paso(int numero, String descripcion) {
        this.numero = numero;
        this.descripcion = descripcion;
    }

    // Getters
    public int getNumero() { return numero; }
    public String getDescripcion() { return descripcion; }

    @Override
    public String toString() {
        return String.format("%d. %s", numero, descripcion);
    }
}