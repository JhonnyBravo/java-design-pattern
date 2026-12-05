package java_design_pattern.domain.model.iterator;
/**
 * 本を表すクラス。
 * UML: Book クラス、属性 name: String
 */
public class Book {
    private final String name;

    public Book(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
