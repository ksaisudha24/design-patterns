package behavioural.iterator;

import java.util.List;

public class BookIterator implements Iterator<Book> {
    private final List<Book> bookList;
    int pos;

    public BookIterator(List<Book> bookList) {
        this.bookList = bookList;
        this.pos = 0;
    }

    @Override
    public boolean hasNext() {
        return pos < bookList.size();
    }

    @Override
    public Book next() {
        if (hasNext()) {
            return bookList.get(pos++);
        }
        return null;
    }
}
