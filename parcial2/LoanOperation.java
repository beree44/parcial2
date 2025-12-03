public class LoanOperation {
    private String isbn;
    private String user;
    
    public LoanOperation(String isbn, String user) {
        this.isbn = isbn;
        this.user = user;
    }
    
    public String getIsbn() { return isbn; }
    public String getUser() { return user; }
    
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        LoanOperation op = (LoanOperation) obj;
        return isbn.equals(op.isbn) && user.equals(op.user);
    }
    @Override
    public String toString() {
        return "Préstamo: ISBN=" + isbn + ", Usuario=" + user;
    }
}