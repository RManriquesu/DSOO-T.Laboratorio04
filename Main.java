public class Main {
    public static void main(String[] args) {
        
        //Crear libros
        Libro libro1 = new Libro("La ciudad y lo perros", "Mario Vargas Llosa", "0001", true);
        Libro libro2 = new Libro("El túnel", "Ernesto Sábato", "0002", true);
        Libro libro3 = new Libro("El patito feo", "Ronald Manrique", "0003", false);

        //Crear usuarios
        Usuario usuario1 = new Usuario("Omar");
        Usuario usuario2 = new Usuario("Djins");

        //Lista de libros
        System.out.println("Lista de libros:");
        System.out.println(libro1);
        System.out.println(libro2);
        System.out.println(libro3);
        System.out.println();

        //Prestar libros
        System.out.println("Préstamos:");
        if (usuario1.tomarPrestado(libro1)) {
            System.out.print("Préstamo realizado.\n");
        } else {
            System.out.print("No se pudo realizar el préstamo.\n");
        }

        if (usuario2.tomarPrestado(libro3)) {
            System.out.println("Préstamo realizado.\n");
        } else {
            System.out.println("No se pudo realizar el préstamo.\n");
        }

        // Estado de los libros después del préstamo
        System.out.println("Estado de libros después de préstamos:");
        System.out.println(libro1);
        System.out.println(libro2);
        System.out.println(libro3);
        System.out.println();

        // Mostrar cantidad de libros prestados a casa usuario
        System.out.println("Libros prestados a usuarios:");
        System.out.println(usuario1);
        System.out.println(usuario2);
        System.out.println();

        // Devolución de libro
        System.out.println("Devolución:");
        if (usuario1.devolverLibro(libro1)) {
            System.out.println("Devolución realizada correctamente.\n");
        } else {
            System.out.println("No se pudo devolver el libro.\n");
        }

        // Estado final de los libros
        System.out.println("Estado final de libros:");
        System.out.println(libro1);
        System.out.println(libro2);
        System.out.println(libro3);
        System.out.println();

        //Mostrar cantidad de libros prestados a casa usuario
        System.out.println("Estado de usuarios:");
        System.out.println(usuario1);
        System.out.println(usuario2);
    }
    
}