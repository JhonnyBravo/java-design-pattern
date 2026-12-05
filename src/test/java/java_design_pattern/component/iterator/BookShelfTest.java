package java_design_pattern.component.iterator;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

import org.junit.Before;
import org.junit.Test;
import java_design_pattern.domain.model.iterator.Book;
import java_design_pattern.domain.model.iterator.BookShelf;

/**
 * Iterator パターンのテスト。
 * BookShelf（集合体）と BookShelfIterator（走査役）の振る舞いを確認する。
 */
public class BookShelfTest {

    private BookShelf bookShelf;

    @Before
    public void setUp() {
        bookShelf = new BookShelf(4);
        bookShelf.appendBook(new Book("坊っちゃん"));
        bookShelf.appendBook(new Book("こころ"));
        bookShelf.appendBook(new Book("銀河鉄道の夜"));
    }

    @Test
    public void testBookReturnsItsName() {
        assertEquals("坊っちゃん", new Book("坊っちゃん").getName());
    }

    @Test
    public void testAppendBookStoresBooksInOrder() {
        assertEquals(3, bookShelf.getLength());
        assertEquals("坊っちゃん", bookShelf.getBookAt(0).getName());
        assertEquals("こころ", bookShelf.getBookAt(1).getName());
        assertEquals("銀河鉄道の夜", bookShelf.getBookAt(2).getName());
    }

    @Test
    public void testIteratorReturnsBooksInInsertionOrder() {
        List<String> names = new ArrayList<String>();
        Iterator<Book> it = bookShelf.iterator();
        while (it.hasNext()) {
            names.add(it.next().getName());
        }
        assertEquals(3, names.size());
        assertEquals("坊っちゃん", names.get(0));
        assertEquals("こころ", names.get(1));
        assertEquals("銀河鉄道の夜", names.get(2));
    }

    @Test
    public void testHasNextIsFalseForEmptyShelf() {
        BookShelf emptyShelf = new BookShelf(4);
        assertFalse(emptyShelf.iterator().hasNext());
    }

    @Test
    public void testHasNextIsFalseAfterLastBook() {
        Iterator<Book> it = bookShelf.iterator();
        it.next();
        it.next();
        it.next();
        assertFalse(it.hasNext());
    }

    @Test(expected = NoSuchElementException.class)
    public void testNextThrowsExceptionWhenNoMoreElements() {
        Iterator<Book> it = bookShelf.iterator();
        it.next();
        it.next();
        it.next();
        it.next(); // 4冊目はないので例外になるはず
    }

    @Test
    public void testEnhancedForLoopIteratesAllBooks() {
        List<String> names = new ArrayList<String>();
        for (Book book : bookShelf) {
            names.add(book.getName());
        }
        assertEquals(3, names.size());
        assertEquals("坊っちゃん", names.get(0));
        assertEquals("銀河鉄道の夜", names.get(2));
    }

    @Test
    public void testIteratorsAreIndependent() {
        Iterator<Book> first = bookShelf.iterator();
        Iterator<Book> second = bookShelf.iterator();

        first.next();
        first.next();

        // 1つ目を進めても、2つ目は先頭から始まる
        assertTrue(second.hasNext());
        assertEquals("坊っちゃん", second.next().getName());
        // 1つ目は続きから読める
        assertEquals("銀河鉄道の夜", first.next().getName());
    }

    @Test
    public void testStreamReturnsBooksInInsertionOrder() {
        List<String> names = bookShelf.stream()
                .map(Book::getName)
                .collect(Collectors.toList());
        assertEquals(Arrays.asList("坊っちゃん", "こころ", "銀河鉄道の夜"), names);
    }

    @Test
    public void testStreamCanFilterBooks() {
        long count = bookShelf.stream()
                .filter(book -> book.getName().contains("の"))
                .count();
        assertEquals(1, count);
    }

    @Test
    public void testStreamOfEmptyShelfIsEmpty() {
        assertEquals(0, new BookShelf(4).stream().count());
    }

    @Test(expected = IllegalStateException.class)
    public void testAppendBookThrowsExceptionWhenShelfIsFull() {
        bookShelf.appendBook(new Book("走れメロス"));
        bookShelf.appendBook(new Book("あふれるはずの本"));
    }
}
