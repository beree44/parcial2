public class Book {
    private String title;
    private String isbn;
    private String author;
    private int publicationYear;
    private boolean available;
    private int timesLoaned;
    static int contador = 0; 
    
    public Book(String title, String isbn, String author, int publicationYear) {
      
        this.title = title; 
        this.isbn = isbn;
        this.author = author;
        this.publicationYear = publicationYear;
        this.available = true;
        this.timesLoaned = 0;
    }
    
    public String getTitle() {
        return title;
    }
    
    public String getIsbn() {
        return isbn;
    }
    
    public String getAuthor() {
        return author;
    }
    
    public int getPublicationYear() {
        return publicationYear;
    }
    
   
    public boolean isAvailable() {
        return available; 
    }
    
    public int getTimesLoaned() {
        return timesLoaned;
    }
    
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    
    public void setAuthor(String author) {
        this.author = author;
    }
    
    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }
    
    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void setTimesLoaned(int timesLoaned) {
        this.timesLoaned = timesLoaned; 
    }
    
    public boolean lend() {
        if (available) {
            available = false;
            timesLoaned++;
            return true;
        }
        return false;
    }
  
    public void returnBook() {
        available = true;
    }
    
    @Override
    public String toString() {
        String status = available ? "DISPONIBLE" : "PRESTADO";
        return String.format("Título: %s, Autor: %s, ISBN: %s, Año: %d. Estado: %s. Prestado: %d veces.", 
                             this.title, this.author, this.isbn, this.publicationYear, status, this.timesLoaned);
    }
  
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Book book = (Book) obj;
        return isbn.equals(book.isbn);
    }
    @Override
    public int hashCode() {
        return isbn.hashCode();
    }
}