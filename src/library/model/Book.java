package library.model;

public class Book extends Document{
    private final String author;
    private final String isbn;

    public Book(String author, String isbn, int id, String title, int publicationYear ){
        super(id, title, publicationYear);
        this.isbn = isbn;
        this.author = author;
    }
    @Override
    public int getMaxLoanDuration(){
        int Loan = 21;
        return Loan;
    }

    public String getAuthor() {
        return author;
    }
    public String getIsbn() {
        return isbn;
    }
    @Override
    public String toString () {
        return super.toString()+" by "+author+".";
    }

}
