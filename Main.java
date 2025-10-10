public class Main {
    public static void main(String[] args) {
        
        Biblioteca biblioteca= new Biblioteca();

        //Inicializar datos
        biblioteca.InicializarDatos();

        //Mostrar libros y usuarios
        biblioteca.MostrarLibros();
        biblioteca.MostrarUsuarios();

        //Busqueda de libros y nombres
        Libro libro1 = biblioteca.BuscarLibroPorISBN("0001");
        Libro libro2 = biblioteca.BuscarLibroPorISBN("0002");

        Usuario usuario1 = biblioteca.BuscarUsuarioPorNombre("Djins");
        Usuario usuario2 = biblioteca.BuscarUsuarioPorNombre("Omar");

        //Prestar libros
        biblioteca.PrestarLibro(libro1 , usuario1);
        biblioteca.PrestarLibro(libro2 , usuario2);
        
        //Mostrar libros y usuarios
        biblioteca.MostrarLibros();
        biblioteca.MostrarUsuarios();

        //Devolver libros
        biblioteca.DevolverLibro(libro2, usuario2);

        //Mostrar libros y usuarios
        biblioteca.MostrarLibros();
        biblioteca.MostrarUsuarios();
    }
    
}