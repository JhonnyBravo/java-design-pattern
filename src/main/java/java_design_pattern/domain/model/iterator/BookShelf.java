package java_design_pattern.domain.model.iterator;
import java.util.Iterator;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import java_design_pattern.domain.component.iterator.BookShelfIterator;

/**
 * 本棚。本の集合体（Aggregate の役割）。
 * UML: Iterable&lt;Book&gt; を実装し、Book を集約する（books: Book[]）。
 */
public class BookShelf implements Iterable<Book> {
    private final Book[] books;
    private int last = 0;

    public BookShelf(int maxSize) {
        this.books = new Book[maxSize];
    }

    public Book getBookAt(int index) {
        return books[index];
    }

    /** 業務モデル図の「本を格納する」に当たる処理。 */
    public void appendBook(Book book) {
        if (last >= books.length) {
            throw new IllegalStateException("本棚がいっぱいです");
        }
        this.books[last] = book;
        last++;
    }

    public int getLength() {
        return last;
    }

    /** 走査役の BookShelfIterator を生成して返す。 */
    @Override
    public Iterator<Book> iterator() {
        return new BookShelfIterator(this);
    }

    /**
     * 本棚を Stream として走査する。
     * 中身は Iterable の spliterator() 経由で、結局は BookShelfIterator が担う。
     */
    public Stream<Book> stream() {
        return StreamSupport.stream(spliterator(), false);
    }
}
