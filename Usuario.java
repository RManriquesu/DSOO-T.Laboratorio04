import java.util.*;
public class Usuario {
    private String nombre;
    private ArrayList<Libro> librosPrestados;

    public Usuario(String nombre) {
        this.nombre = nombre;
        this.librosPrestados = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public boolean tomarPrestado(Libro libro) {
        if (libro.isDisponible()) {
            libro.setDisponible(false);
            librosPrestados.add(libro);
            return true;
        }

        return false;
    }

    public boolean devolverLibro(Libro libro) {
        if (librosPrestados.contains(libro)) {
            libro.setDisponible(true);
            librosPrestados.remove(libro);
            return true;
        }
        return false;
    }

    public boolean verificarDisponibilidad(Libro libro) {
        return libro.isDisponible();
    }

    @Override
    public String toString() {
        return "Usuario: " + nombre + " | Libros prestados: " + librosPrestados.size();
    }
}
