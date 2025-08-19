import java.io.*;
import java.util.*;

public class DatasetReader implements BookReader {
    @Override
    public List<Book> readBooks(String filePath) {
        List<Book> books = new ArrayList<>();
        String line = "";
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            br.readLine();
            while((line = br.readLine()) != null) {
                String[] values = line.split(",");

                if(values.length == 7) {
                    String title = values[0].trim();
                    String author = values[1].trim();
                    double userRating = Double.parseDouble(values[2].trim());
                    int reviews = Integer.parseInt(values[3].trim());
                    int price = Integer.parseInt(values[4].trim());
                    int year = Integer.parseInt(values[5].trim());
                    String genre = values[6].trim();

                    Book book = new Book(title, author, userRating, reviews, price, year, genre);
                    books.add(book);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return books;
    }
}
