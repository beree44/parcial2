public class Library {
    private String name;
    private LinkedList<Book> books;
    private LinkedList<Author> authors; 
    private Stack<LoanOperation> loanHistory; 
    private Queue<Book> newBooksQueue;     

    public Library(String name) {
        this.name = name;
        this.books = new LinkedList<>();
        this.authors = new LinkedList<>();
        this.loanHistory = new Stack<>();
        this.newBooksQueue = new Queue<>();
    }

    public void addAcquisition(Book book) {
        newBooksQueue.enqueue(book);
    }
    
  
    public Book peekAcquisition() {
        return newBooksQueue.peek();
    }
    
    
    public Book processNextAcquisition() {
        Book processedBook = newBooksQueue.dequeue();
        if (processedBook != null) {
            books.add(processedBook); 
        }
        return processedBook;
    }
    
    public boolean registerLoan(String isbn, String user) { 
        Book bookToLend = findBookByIsbn(isbn);
        if (bookToLend != null && bookToLend.isAvailable() && bookToLend.lend()) {
            LoanOperation newOp = new LoanOperation(isbn, user);
            loanHistory.push(newOp); 
            return true;
        }
        return false;
    }
    
    public boolean undoLastLoan() {
        LoanOperation lastOp = loanHistory.pop();
        if (lastOp != null) {
            Book bookToReturn = findBookByIsbn(lastOp.getIsbn());
            if (bookToReturn != null) {
                bookToReturn.returnBook(); 
                System.out.println("⚠️ Deshecho: Libro ISBN " + lastOp.getIsbn() + " devuelto por error en préstamo a " + lastOp.getUser());
                return true;
            }
        }
        return false;
    }
   
    public LoanOperation getLastLoan() {
        return loanHistory.peek();
    }
  
    public void addBook(Book book) {
        books.add(book);
    }

    public void addAuthor(Author author) {
        authors.add(author);
    }
  
    public Book findBookByIsbn(String isbn) {
        for (int i = 0; i < books.size(); i++) {
            Book book = books.get(i);
            if (book.getIsbn().equals(isbn)) {
                return book;
            }
        }
        return null;
    }

    public LinkedList<Book> getAvailableBooks() {
        LinkedList<Book> available = new LinkedList<>();
        for (int i = 0; i < books.size(); i++) {
            Book book = books.get(i);
            if (book.isAvailable()) {
                available.add(book);
            }
        }
        return available;
    }
  
    public LinkedList<Book> getLoanedBooks() {
        LinkedList<Book> loaned = new LinkedList<>();
        for (int i = 0; i < books.size(); i++) {
            Book book = books.get(i);
            if (!book.isAvailable()) {
                loaned.add(book);
            }
        }
        return loaned;
    }
  
    public LinkedList<Book> findBooksByTitle(String keyword) {
        LinkedList<Book> results = new LinkedList<>();
        String lowerKeyword = keyword.toLowerCase();
        for (int i = 0; i < books.size(); i++) {
            Book book = books.get(i);
            if (book.getTitle().toLowerCase().contains(lowerKeyword)) {
                results.add(book);
            }
        }
        return results;
    }

    public LinkedList<Book> findBooksByAuthor(String authorName) {
        LinkedList<Book> results = new LinkedList<>();
        String lowerAuthorName = authorName.toLowerCase();
        for (int i = 0; i < books.size(); i++) {
            Book book = books.get(i);
            if (book.getAuthor().toLowerCase().contains(lowerAuthorName)) {
                results.add(book);
            }
        }
        return results;
    }
 
    public String getStatistics() {
        return String.format("Total Libros en Stock: %d | Prestados: %d | Cola Adquisiciones: %d | Autores registrados: %d", 
                             books.size(), getLoanedBooks().size(), newBooksQueue.size(), authors.size());
    }

    @Override
    public String toString() {
        return "Gestión de Biblioteca: " + name;
    }
}