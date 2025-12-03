public class Main {
    public static void main(String[] args) { 
        
        System.out.println("SISTEMA DE GESTIÓN DE BIBLIOTECA ");
        
      
        Library library = new Library("Biblioteca Central");
        
     
        
        Book book1 = new Book("El Quijote", "978-84-376-0494-7", "Miguel de Cervantes", 1605);
        Book book2 = new Book("Cien años de soledad", "978-84-376-0495-4", "Gabriel García Márquez", 1967);
        Book book3 = new Book("1984", "978-84-376-0496-1", "George Orwell", 1949);
        Book book4 = new Book("El amor en los tiempos del cólera", "978-84-376-0497-8", "Gabriel García Márquez", 1985);
        
        Author author1 = new Author("Miguel de Cervantes", "Español", 1547);
        Author author2 = new Author("Gabriel García Márquez", "Colombiano", 1927);
        Author author3 = new Author("George Orwell", "Británico", 1903);
        
        System.out.println("AGREGANDO LIBROS Y AUTORES:");
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);
        library.addBook(book4);
        
        library.addAuthor(author1);
        library.addAuthor(author2);
        library.addAuthor(author3);
        System.out.println("Libros y autores cargados.");
     
        
        System.out.println(" SIMULANDO PRÉSTAMOS:");
   
        if (library.registerLoan(book1.getIsbn(), "Usuario_A")) {
            System.out.println("Se presto: " + book1.getTitle());
        }
        
        if (library.registerLoan(book2.getIsbn(), "Usuario_B")) {
            System.out.println("Se presto: " + book2.getTitle());
        } 
        System.out.println("↩ Deshaciendo ultimo préstamo...");
        library.undoLastLoan(); 
     
        
        System.out.println(" BÚSQUEDA POR AUTOR ('García Márquez'):");
        LinkedList<Book> authorBooks = library.findBooksByAuthor("García Márquez");
        for (int i = 0; i < authorBooks.size(); i++) {
            System.out.println("  - " + authorBooks.get(i));
        }
        
        System.out.println("LIBROS DISPONIBLES:");
        LinkedList<Book> available = library.getAvailableBooks();
        for (int i = 0; i < available.size(); i++) {
            System.out.println("  - " + available.get(i));
        }
        
        System.out.println(" ESTADÍSTICAS FINALES:");
        System.out.println(library.getStatistics());
        
        System.out.println(" Demostración completada.");
    }
}