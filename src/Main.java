import jakarta.persistence.*;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("biblioteca.odb");
        LibroDAO dao = new LibroDAO(emf);

        // Scripts de inserción
        dao.insertarLibro(new Libro("Cien años de soledad", "Gabriel García Márquez", "978-8437604947", 1967, "Novela", 45.50, 5, true));
        dao.insertarLibro(new Libro("Sapiens", "Yuval Noah Harari", "978-0062316097", 2011, "Ensayo", 30.00, 12, true));
        dao.insertarLibro(new Libro("El resplandor", "Stephen King", "978-0307743657", 1977, "Terror", 22.00, 2, false));
        dao.insertarLibro(new Libro("El principito", "Antoine de Saint-Exupéry", "978-0156012195", 1943, "Infantil", 15.00, 20, true));
        dao.insertarLibro(new Libro("La ciudad de los prodigios", "Eduardo Mendoza", "978-8432205552", 1986, "Novela", 18.90, 8, false));
        dao.insertarLibro(new Libro("It", "Stephen King", "978-1501142970", 1986, "Terror", 35.00, 4, true));
        dao.insertarLibro(new Libro("Breve historia del tiempo", "Stephen Hawking", "978-0553380163", 1988, "Ensayo", 28.00, 1, false));
        dao.insertarLibro(new Libro("Harry Potter y la piedra filosofal", "J.K. Rowling", "978-8478884451", 1997, "Infantil", 40.00, 15, true));
        dao.insertarLibro(new Libro("Patria", "Fernando Aramburu", "978-8490663196", 2016, "Novela", 24.50, 10, true));
        dao.insertarLibro(new Libro("El código Da Vinci", "Dan Brown", "978-0307474278", 2003, "Novela", 12.00, 25, true));

        // 1. Operación con mismo objeto (Inserción y Borrado)
        Libro libroTemporal = new Libro("Temp", "Autor", "000", 2024, "Test", 10.0, 1, false);
        dao.insertarLibro(libroTemporal);
        System.out.println("Libro insertado con ID: " + libroTemporal.getId());
        dao.borrarLibro(libroTemporal.getId());
        System.out.println("Libro temporal borrado.");

        // 2. Ejecución de consultas requeridas
        System.out.println("Todos los libros: " + dao.obtenerTodos().size());
        System.out.println("Libros de Terror: " + dao.obtenerPorGenero("Terror").size());
        System.out.println("Libros con menos de 3 ejemplares: " + dao.obtenerPocosEjemplares().size());
        System.out.println("Publicados desde 2000: " + dao.obtenerPublicadosDesde2000().size());
        System.out.println("Autor contiene 'King': " + dao.obtenerPorAutorContiene("King").size());
        System.out.println("Top 5 caros (primero): " + dao.obtenerTop5Caros().get(0).getTitulo());
        System.out.println("Número de libros diferentes: " + dao.obtenerNumLibrosDiferentes());
        System.out.println("Precio medio: " + dao.obtenerPrecioMedio());
        System.out.println("Libro más antiguo: " + dao.obtenerMasAntiguo().getTitulo());

        System.out.println("\nAgrupados por género:");
        dao.obtenerLibrosAgrupadosGenero().forEach(arr -> System.out.println(arr[0] + ": " + arr[1]));

        System.out.println("\nPrecio medio por género:");
        dao.obtenerPrecioMedioPorGenero().forEach(arr -> System.out.println(arr[0] + ": " + arr[1]));

        System.out.println("\nGéneros con > 100 ejemplares: " + dao.obtenerGenerosMasDe100Ejemplares().size());

        emf.close();
    }
}