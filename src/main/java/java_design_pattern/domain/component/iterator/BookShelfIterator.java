package java_design_pattern.domain.component.iterator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java_design_pattern.domain.model.iterator.Book;
import java_design_pattern.domain.model.iterator.BookShelf;

/**
 * 本棚を順番にスキャンする走査役（Iterator の役割）。
 * UML: Iterator&lt;Book&gt; を実装し、BookShelf を保持する（bookShelf: BookShelf）。
 */
public class BookShelfIterator implements Iterator<Book> {
    private final BookShelf bookShelf;

    // UML には描かれていないが、走査には「今どこまで進んだか」が必要なため持つ。
    private int index = 0;

    public BookShelfIterator(BookShelf bookShelf) {
        this.bookShelf = bookShelf;
    }

    @Override
    public boolean hasNext() {
        return index < bookShelf.getLength();
    }

    @Override
    public Book next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Book book = bookShelf.getBookAt(index);
        index++;
        return book;
    }
}
