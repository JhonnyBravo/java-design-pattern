# design-pattern

Javaのデザインパターンを、UML（クラスごとの役割とデータの流れ）に基づいて整理しながら学ぶリポジトリ。

- Java 8
- Gradle 4.10.2（Wrapper を使用）

## ビルドと実行

```bash
./gradlew build
./gradlew run
```

## テスト

JUnit 4（`src/test/java/BookShelfTest.java`）。本棚への格納順、Iterator の走査順、終端での例外、複数の Iterator の独立性などをテストする。

```bash
./gradlew test
```

## 現在のサンプル

### Iterator パターン（`src/main/java`）

送られたクラス図・業務モデル図・コンテキスト図をもとにしたサンプル。

| ファイル | 役割 |
|---|---|
| `Book.java` | 本。名前（`name`）だけを持つ |
| `BookShelf.java` | 本の集合体。`Iterable<Book>` を実装し、`Book[]` に本を格納する |
| `BookShelfIterator.java` | 走査役。`Iterator<Book>` を実装し、本棚を順番にスキャンする |
| `Main.java` | 動作確認。本を格納し、名前を順番に表示する |

データの流れ:

1. `Main` が `Book` を作り、`bookShelf.appendBook(book)` で格納する（業務モデル図の「本を格納する」）
2. `Main` が `bookShelf.iterator()` を呼ぶと、`BookShelf` が `new BookShelfIterator(this)` を作って返す
3. `Main` は `hasNext()` / `next()` で1冊ずつ受け取り、`getName()` を表示する（業務モデル図の「本の名前を順番に表示する」）

実行結果:

```
--- Iterator を使った表示 ---
坊っちゃん
こころ
銀河鉄道の夜
走れメロス
--- 拡張 for 文を使った表示 ---
坊っちゃん
こころ
銀河鉄道の夜
走れメロス
```
