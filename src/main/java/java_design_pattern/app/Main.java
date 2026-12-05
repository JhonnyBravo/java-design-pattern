package java_design_pattern.app;
import java.util.Iterator;
import java_design_pattern.domain.model.iterator.Book;
import java_design_pattern.domain.model.iterator.BookShelf;

/**
 * 動作確認用クラス。
 * 業務モデル図の流れ: 本を格納する -> 本の名前を順番に表示する
 */
public class Main {
    public static void main(String[] args) {
        // 1. 本を格納する
        BookShelf bookShelf = new BookShelf(4);
        bookShelf.appendBook(new Book("坊っちゃん"));
        bookShelf.appendBook(new Book("こころ"));
        bookShelf.appendBook(new Book("銀河鉄道の夜"));
        bookShelf.appendBook(new Book("走れメロス"));

        // 2. 本の名前を順番に表示する（Iterator を明示的に使う）
        System.out.println("--- Iterator を使った表示 ---");
        Iterator<Book> it = bookShelf.iterator();
        while (it.hasNext()) {
            Book book = it.next();
            System.out.println(book.getName());
        }

        // 3. 拡張 for 文でも書ける。
        //    BookShelf が Iterable<Book> を実装しているためで、
        //    内部では同じ Iterator が使われる。
        System.out.println("--- 拡張 for 文を使った表示 ---");
        for (Book book : bookShelf) {
            System.out.println(book.getName());
        }
    }
}
