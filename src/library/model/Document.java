package library.model;

public abstract class Document {
    private final int id;
    private final String title;
    private final int publicationYear;
    private boolean available;
    public Document(int id, String title, int publicationYear){
        this.id = id;
        this.title = title;
        this.publicationYear = publicationYear;
        this.available = true;
    }
    public abstract int getMaxLoanDuration();
    public int getId(){
        return id;
    }
    public String getTitle(){
        return title;
    }
    public int getPublicationYear(){
        return publicationYear;
    }
    public boolean isAvailable(){
        return available;
    }
    public void setAvailable(boolean available){
        this.available = available;
    }
    @Override
    public String toString(){
        return "["+id+"] "+title+" ("+publicationYear+")";
    }

}
