import java.util.*;
public class Biblioteca {
    
    private ArrayList<Usuario> listaUsuarios;
    private ArrayList<Libro> listaLibros;

    //Constructor
    public Biblioteca(){
        listaLibros= new ArrayList<>();
        listaUsuarios= new  ArrayList<>();
    }

    //Metodos para agregar libros y usuarios
    public void AgregarLibro(Libro libro){
        listaLibros.add(libro);
    }

    public void AgregarUsuario(Usuario usuario){
        listaUsuarios.add(usuario);
    }

    //Metodos para mostrar datos
    public void MostrarLibros(){
        for(Libro libro: listaLibros){
            System.out.println(libro);
        }
    }

    public void MostrarUsuarios(){
        for(Usuario usuario: listaUsuarios){
            System.out.println(usuario);
        }
    }

    //Metodo para inicializar datos
    public void InicializarDatos(){
        //Crear libros
        AgregarLibro(new Libro("La ciudad y los perros", "Mario Vargas Llosa", "0001", true));
        AgregarLibro(new Libro("El túnel", "Ernesto Sábato", "0002", true));
        AgregarLibro(new Libro("El patito feo", "Ronald Manrique", "0003", false));

        //Crear usuarios
        AgregarUsuario(new Usuario("Omar"));
        AgregarUsuario(new Usuario("Djins"));

    }

    //Metodos para buscar en las listas
    public Libro BuscarLibroPorISBN(String isbn){
        for(Libro libro:listaLibros){
            if(libro.getISBN().equals(isbn)){
                return libro;
            }
        }
        return null;
    }

    public Usuario BuscarUsuarioPorNombre(String nombre){
        for(Usuario usuario:listaUsuarios){
            if(usuario.getNombre().equals(nombre)){
                return usuario;
            }
        }
        return null;
    }

    //Metodo para prestar libro
    public void PrestarLibro(Libro libro, Usuario usuario){
        if (usuario.tomarPrestado(libro)) {
            System.out.print("Préstamo realizado.\n\n");
        }else{
            System.out.print("No se pudo realizar el préstamo.\n\n");
        }
    }

    //Metodo para devolver libro
    public void DevolverLibro(Libro libro, Usuario usuario){
        if (usuario.devolverLibro(libro)) {
            System.out.println("Devolución realizada correctamente.\n\n");
        }else{
            System.out.println("No se pudo devolver el libro.\n\n");
        }
    }
}
