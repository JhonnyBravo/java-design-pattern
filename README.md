# java-design-pattern

Javaのデザインパターンを、UML（クラスごとの役割とデータの流れ）から理解するためのリポジトリ。

コードを覚えることが目的ではない。クラス図で「誰が何を担い、データがどう流れるか」を見て、そのパターンが「何したいの？」に答えられるようになることを目的とする。

## 進め方

このリポジトリの作業は、次の分担で進めている。

1. **まずUMLを描く。** クラス図で役割分担とデータの流れを決める。「最終的に何したいの？」が絵で説明できないうちは、コードを書かない
2. **コードはAIが書く。** クラス図と意図を渡し、実装はAI（Muse）に任せる
3. **人がレビューして決める。** 設計意図と合っているか、境界条件、セキュリティ観点を確認し、マージするかどうかを人が決める

ブランチは `topic/<パターン名>` で作業し、レビュー後に `feature/<パターン名>` へマージ、最後に `main` へ取り込む。

フォーマットのような機械的な作業はSpotlessに任せ、人は設計とレビューに集中する。効率化は目的ではなく、この分担の副産物である。

## パターンの読み方

各パターンは、コードの前に次の観点で整理する。

- **意図** — このパターンは何のためにあるのか（「何したいの？」）
- **構造** — クラス図。クラスごとの役割と関係
- **データの流れ** — 実行時に、誰が誰を呼び、何が渡るのか
- **効く場面 / 害になる場面** — どんな時に使い、どんな時に避けるべきか
- **セキュリティ観点** — 内部状態の漏洩、不正な入力への耐性など

## 現在のサンプル

### Iterator パターン

**意図**: 集合体の内部構造（配列かリストか）を隠したまま、要素を順番に取り出せるようにする。取り出し役を分離することで、複数の走査を独立に進められる。

**構造**（クラス図）:

![Iteratorパターンのクラス図](src/test/resources/iterator/class-model_iterator.png)

業務モデル図とコンテキスト図は `src/test/resources/iterator/` に置いてある（`business-model_iterator.png`、`context-model_Iterator.png`）。

| ファイル | 役割 |
|---|---|
| `src/main/java/java_design_pattern/domain/model/iterator/Book.java` | 本。名前（`name`）だけを持つ |
| `src/main/java/java_design_pattern/domain/model/iterator/BookShelf.java` | 本の集合体。`Iterable<Book>` を実装し、`Book[]` に本を格納する |
| `src/main/java/java_design_pattern/domain/component/iterator/BookShelfIterator.java` | 走査役。`Iterator<Book>` を実装し、本棚を順番にスキャンする |
| `src/main/java/java_design_pattern/app/Main.java` | 動作確認。本を格納し、名前を順番に表示する |

データの流れ:

1. `Main` が `Book` を作り、`bookShelf.appendBook(book)` で格納する
2. `Main` が `bookShelf.iterator()` を呼ぶと、`BookShelf` が `new BookShelfIterator(this)` を作って返す
3. `Main` は `hasNext()` / `next()` で1冊ずつ受け取り、`getName()` を表示する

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

**効く場面**:

- 集合体の内部構造（配列かリストか）を隠したまま走査を提供したいとき。利用側は `hasNext()` / `next()` だけ知っていればよい
- 走査の順序や方法を差し替えたいとき。走査役を分けた分だけ、集合体を触らずに変えられる
- 複数の走査を独立に進めたいとき。`BookShelfIterator` は各自が位置を持つので、走査同士が干渉しない
- `Iterable` を実装すれば拡張for文にそのまま接続でき、利用側のコードが素直になる

**害になる場面**:

- 要素数が少なく走査も単純なら、通常のループで十分。走査役を分けるほどの複雑さが無いところでは遠回りになる
- 「n番目を直接取る」ランダムアクセスが主な用途なら不向き。Iteratorは順番に辿るための道具
- 走査中の構造変更に弱い。このサンプルは変更検知（fail-fast）を入れていない。走査中に本を追加した場合の扱いは契約として決めていない（現状の実装では追加分も走査対象になる）。必要なら検知の仕組みが別途要る
- 契約を一部しか満たさない実装は誤解を招く。このサンプルは `remove()` を実装していない（呼ぶと例外になる）。対応範囲は明示すべき

**セキュリティ観点**: `BookShelf` は内部配列を外に渡さない。要素へのアクセスは `getBookAt` 経由に限定され、走査役だけが内部を知っている。`Book` は名前を変更できない（不変）。

## ビルドと実行

- Java 8
- Gradle 4.10.2（Wrapper を使用）

```bash
./gradlew build
./gradlew run
```

Javadoc は必要な時に生成する（`build` には含めない）。

```bash
./gradlew javadoc   # build/docs/javadoc/ に出力
```

## テスト

テストは細部まで品質保証する単体テストではなく、「こんな使い方をすると、こう動いて、戻り値はコレ」という**使用例兼動作確認**として書く。読み手が使い方を掴めることを優先する。

```bash
./gradlew test
```

## コードフォーマット

Google Java Style（google-java-format）をSpotlessで適用する。既存コードは現状維持とし、`feature` ブランチから変更されたファイルだけを対象にする（`ratchetFrom`）。触ったファイルから整形していく。
