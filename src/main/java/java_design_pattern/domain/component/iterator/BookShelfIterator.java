package java_design_pattern.domain.component.iterator;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java_design_pattern.domain.model.iterator.Book;
import java_design_pattern.domain.model.iterator.BookShelf;

/**
 * 本棚を順番にスキャンする走査役（Iterator の役割）。<br>
 * UML: Iterator&lt;Book&gt; を実装し、BookShelf を保持する（bookShelf: BookShelf）。
 */
public class BookShelfIterator implements Iterator<Book> {
  /** 本棚 */
  private final BookShelf bookShelf;

  /** 走査が今どこまで進んだかを表すカウンター */
  private int index = 0;

  /**
   * {@link Iterator} の初期化処理。
   *
   * @param bookShelf 走査対象とする本棚を指定する。
   */
  public BookShelfIterator(BookShelf bookShelf) {
    this.bookShelf = bookShelf;
  }

  /**
   * 本棚に本が残っているかを真偽値で取得する。
   *
   * @return result
   *         <ul>
   *         <li>本棚に本が残っている場合: true を返す。</li>
   *         <li>本棚に本が残っていない場合: false を返す。</li>
   *         </ul>
   */
  @Override
  public boolean hasNext() {
    return index < bookShelf.getLength();
  }

  /**
   * 本棚から本を取得した後、走査がどこまで進んだかを表すカウンターを 1 インクリメントする。
   *
   * @return book 本を返す。
   * @throws NoSuchElementException 本棚に存在しない本を取得しようとした場合に発生する。
   */
  @Override
  public Book next() {
    if (!hasNext()) {
      throw new NoSuchElementException();
    }
    final Book book = bookShelf.getBookAt(index);
    index++;
    return book;
  }
}
