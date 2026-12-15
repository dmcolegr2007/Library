/**
 * 
 * @author Devon Colegrove
 * @email dmcolegr@mtu.edu
 * 
 * the purpose of this program is to organize book information for our library. 
 * the book class tells the library class what constraintes makes a book and the 
 * libray uses 8 diffrent methods to sort books given by a .txt file.
 * 
 * date 12/11/2026
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Set;


public class Library {
    private List<Book> bookslist;

    public Library() {
        bookslist = new ArrayList<Book>();
    }

    public Library(List<Book> bookslist) {
        this.bookslist = new ArrayList<Book>(bookslist);
    }

    public void loadBooks(String filename) throws FileNotFoundException {

        bookslist.clear();

        Scanner filescanner = new Scanner(new File(filename));

        int numOfBooks = filescanner.nextInt();
        filescanner.nextLine();

        for(int i = 0; i < numOfBooks; i++) {

            int id = filescanner.nextInt();
            filescanner.nextLine();

            String title = filescanner.nextLine();
            String author = filescanner.nextLine();
            String keywordLine = filescanner.nextLine();

            String[] keywordArray = keywordLine.split(",");

            List<String> keywords = new ArrayList<String>();
            

            for(String keyword : keywordArray) {
                keywords.add(keyword);

            }
            Book book = new Book(title, author, id, keywords);
            bookslist.add(book);


        }

        filescanner.close();



    }

    public List<Book> getAllBooks() {
        return new ArrayList<Book>(bookslist);
    }

    public void removeBook(Book book) {
        bookslist.remove(book);
    }

    public Book getBookById(int id) {

        for (Book book : bookslist) {

            if (book.getId() == id) {
                return book;
            }
        }
        return null;


    }

    public List<String> getAllKeywords() {

        List<String> allkeywords = new ArrayList<String>();

        for (Book book : bookslist) {
            allkeywords.addAll(book.getKeywords());



        }
        return new ArrayList<>(Set.copyOf(allkeywords));

    
 
    }

    public List<Book> getAllBooksByAuthor(String author) {
        List<Book> authorBooks = new ArrayList<Book>();

        for(Book book : bookslist) {

            String bookAuthor = book.getAuthor().toLowerCase();
            String authorSearch = author.toLowerCase();

            if (bookAuthor.equals(authorSearch)) {

                authorBooks.add(book);
            }
        }
        return authorBooks;
    }
          
    public List<Book> getAllBooksWithKeyword(String keyword) {
        List<Book> keywordMatches = new ArrayList<Book>();

         for(Book book : bookslist) {

            boolean found = false;

            List<String> keywords = book.getKeywords();

            for (String currentKeyword : keywords ) {
                 
                String bookKeyword = currentKeyword.toLowerCase();
                String keywordSearch = keyword.toLowerCase();

                if (bookKeyword.equals(keywordSearch)) {

                found = true;
            }

        }
        if(found) {

            keywordMatches.add(book);
        }

    }
    return keywordMatches;

    }

    public List<Book> getAllBooksWithTitleLike(String searchTerm) {
        List<Book> titleMatches = new ArrayList<Book>();

        for(Book book : bookslist) {

            String bookTitle = book.getTitle().toLowerCase();
            String titleSearch = searchTerm.toLowerCase();

            if (bookTitle.contains(titleSearch)) {

                titleMatches.add(book);
            }
        }
        return titleMatches;
    }









}
