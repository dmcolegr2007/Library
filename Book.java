import java.util.ArrayList;
import java.util.List;

public class Book {

    private String title;
    private String author;
    private int id;
    private List<String> keywords;

    public Book() {
        title = "";
        author = "";
        id = 0;
        keywords = new ArrayList<String>();


    }

    public Book(String title, String author, int id, List<String> keywords) {

        this.title = title;
        this.author = author;
        this.id = id;
        this.keywords = new ArrayList<String>(keywords);
    }

    public String getTitle() {
        return title;
    }
    
    public String getAuthor() {
        return author;

    }

    public int getId() {
        return id;
    }

    public List<String> getKeywords() {
        return new ArrayList<String>(keywords);
    }



    public void setTitle(String title) {
        this.title = title;

    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setKeywords(List<String> keywords) {
        this.keywords = new ArrayList<String>(keywords);
    }

    public String toString() {
    return "ID: " + id
        + ", Title: " + title
        + ", Author: " + author;
    }





}