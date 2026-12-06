package java_design_pattern.domain.model.iterator;

import java.util.Iterator;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import java_design_pattern.domain.component.iterator.BookShelfIterator;

/**
 * 本棚。本の集合体（Aggregate の役割）。<br>
 * UML: Iterable&lt;Book&gt; を実装し、Book を集約する（books: Book[]）。
 */
public class BookShelf implements Iterable<Book> {
  /** 本の集合体 */
  private final Book[] books;
  /** 本棚に格納されている本が現在何冊あるかを表すカウンター */
  private int last = 0;

  /**
   * 最大何冊まで本を格納できるか設定する。
   *
   * @param maxSize 本棚の最大サイズを指定する。
   */
  public BookShelf(int maxSize) {
    books = new Book[maxSize];
  }

  /**
   * 本棚から指定の本を取得する。
   *
   * @param index 何冊目の本を取得するか指定する。
   * @return book index に指定に該当する本を返す。
   */
  public Book getBookAt(int index) {
    return books[index];
  }

  /**
   * 業務モデル図の「本を格納する」に該当する処理。<br>
   * 一冊格納する毎に、現在何冊本が格納されているかを表すカウンターを 1 インクリメントする。
   *
   * @param book 格納対象とする本を指定する。
   * @throws IllegalStateException 本棚に格納できる冊数を超えて本を格納しようとした場合に発生する。
   */
  public void appendBook(Book book) {
    if (last >= books.length) {
      throw new IllegalStateException("本棚がいっぱいです");
    }
    books[last] = book;
    last++;
  }

  /**
   * 現在何冊の本が格納されているかを数値で取得する。
   *
   * @return last 現在本棚に格納されている本の冊数を返す。
   */
  public int getLength() {
    return last;
  }

  /**
   * 走査役の BookShelfIterator を生成して返す。
   *
   * @return iterator {@link BookShelfIterator} を返す。
   */
  @Override
  public Iterator<Book> iterator() {
    return new BookShelfIterator(this);
  }

  /**
   * 本棚を Stream として走査する。<br>
   * 実処理は {@link Iterable#spliterator()} 経由で {@link BookShelfIterator} が担う。
   *
   * @return stream {@link Book} の {@link Stream} を返す。
   */
  public Stream<Book> stream() {
    return StreamSupport.stream(spliterator(), false);
  }
}
