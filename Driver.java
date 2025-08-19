import java.util.*;

public class Driver {
    public static void main(String[] args) {
        String filePath = "bestsellers with categories.csv";

        BookReader datasetReader = new DatasetReader();
        List<Book> books = datasetReader.readBooks(filePath);

        for (Book book : books) {
            book.printDetails();
            System.out.println("------------------------------");
        }

        // Example operations
        System.out.println("\n1. Total books by George Orwell: " + countBooksByAuthor(books, "George Orwell"));
        System.out.println("\n2. All authors: " + getAllAuthors(books));
        System.out.println("\n3. Books by George Orwell: " + getBooksByAuthor(books, "George Orwell"));
        System.out.println("\n4. Books with rating 4.7: " + getBooksByRating(books, 4.7));
        System.out.println("\n5. Price of books by George R. R. Martin: " + getBooksAndPricesByAuthor(books, "George R. R. Martin"));
    }

    public static int countBooksByAuthor(List<Book> books, String author) {
        int count = 0;
        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(author)) {
                count++;
            }
        }
        return count;
    }

    public static Set<String> getAllAuthors(List<Book> books) {
        Set<String> authors = new HashSet<>();
        for (Book book : books) {
            authors.add(book.getAuthor());
        }
        return authors;
    }

    public static List<String> getBooksByAuthor(List<Book> books, String author) {
        List<String> titles = new ArrayList<>();
        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(author)) {
                titles.add(book.getTitle());
            }
        }
        return titles;
    }

    public static List<String> getBooksByRating(List<Book> books, double rating) {
        List<String> titles = new ArrayList<>();
        for (Book book : books) {
            if (book.getUserRating() == rating) {
                titles.add(book.getTitle());
            }
        }
        return titles;
    }

    public static Map<String, Integer> getBooksAndPricesByAuthor(List<Book> books, String author) {
        Map<String, Integer> result = new HashMap<>();
        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(author)) {
                result.put(book.getTitle(), book.getPrice());
            }
        }
        return result;
    }
}
