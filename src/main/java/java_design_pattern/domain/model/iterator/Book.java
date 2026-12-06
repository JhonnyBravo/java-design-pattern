package java_design_pattern.domain.model.iterator;

/**
 * 本を表すクラス。<br>
 * UML: Book クラス、属性 name: String
 */
public class Book {
  /** 本の名前 */
  private final String name;

  /**
   * 本の名前を設定する。
   *
   * @param name 書名を指定する。
   */
  public Book(String name) {
    this.name = name;
  }

  /**
   * 本の名前を取得する。
   *
   * @return name 書名を返す。
   */
  public String getName() {
    return name;
  }
}
