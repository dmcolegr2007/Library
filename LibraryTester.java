public class LibraryTester {

    public static void main(String[] args)
            throws Exception {

        Library library = new Library();

        library.loadBooks("librarybooks.txt");

        System.out.println(library.getAllBooks());

        System.out.println(library.getBookById(1));

        System.out.println(
                library.getAllBooksByAuthor(
                        "Frank Herbert"));

        System.out.println(
                library.getAllBooksWithKeyword(
                        "Science Fiction"));

        System.out.println(
                library.getAllBooksWithTitleLike(
                        "Harry"));

        System.out.println(
                library.getAllKeywords());
    }
}