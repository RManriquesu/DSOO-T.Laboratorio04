import java.util.*;
public class Usuario{
    private String nombre;
    private ArrayList<Libro> librosPrestados;
    
    //Constructor por defecto
    public Usuario(String nombre){
        this.nombre = nombre;
        this.librosPrestados = new ArrayList<>();
    }

    //getters y setters
    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public ArrayList<Libro> getLibros(){
        return librosPrestados;
    }

    //Metodo tomar prestado
    public boolean tomarPrestado(Libro libro){
        if (libro.isDisponible()) {
            libro.setDisponible(false);
            librosPrestados.add(libro);
            return true;
        }

        return false;
    }

    //Metodo devolver libro
    public boolean devolverLibro(Libro libro) {
        if (librosPrestados.contains(libro)) {
            libro.setDisponible(true);
            librosPrestados.remove(libro);
            return true;
        }
        return false;
    }
    
    //Verificar la disponibilidad
    public boolean verificarDisponibilidad(Libro libro) {
        return libro.isDisponible();
    }

    //ToString 
    @Override
    public String toString() {
        return "Usuario: " + nombre + " | Libros prestados: " + librosPrestados.size()+"\n";
    }
}
