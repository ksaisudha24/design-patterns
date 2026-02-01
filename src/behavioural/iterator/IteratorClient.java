package behavioural.iterator;

import java.util.ArrayList;
import java.util.List;

public class IteratorClient {
    public static void main(String[] args) {
        Book book1 = new Book("book1", 200);
        Book book2 = new Book("book2", 300);
        List<Book> bookList = new ArrayList<>();
        bookList.add(book1);
        bookList.add(book2);

        BookIterator bookIterator = new BookIterator(bookList);
        while (bookIterator.hasNext()) {
            System.out.println(bookIterator.next());
        }

    }
}
