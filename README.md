## 概要
株式会社CLAVES様よりいただいたエンジニア課題です。

## 課題設問
Wikipediaの「ソート」に記載されたソートから2個実装してください。<br>
それらを実装したうえで、それぞれそのソートの良かった点を述べてください。<br>
使用する言語や入出力の形式は自由です。<br>
AIは使用せず取り組んでください。<br>
https://ja.wikipedia.org/wiki/%E3%82%BD%E3%83%BC%E3%83%88

## 取り組み期間
3/6（金）～ 3/19（木）<br>
計 約15時間

## 良かった点
- バブルソートはロジックがシンプルで書きやすかった。計算時間が長いのがデメリットとあったが、今回10000件のソートでも実行における待ち時間はそこまで長くは感じなかった。
- マージソートは難しく、自力での実装は断念したが、非常に学びの多い実装だった。Wikiに乗っていたコードサンプルを真似て実行が成功した状態だが、そもそもjavaのメソッドの再帰呼び出しという新しい概念を知ることができ、もっと技術面での習得が必要だと感じた。こちらもメモリ量を消費するとあり計測を試みたが、正確に計測できていないようだった。

## 環境
- OS：Windows11
- 言語：Java 21.0.8
- IDE：IntelliJ IDEA 2025.2.2

## 進捗
- READMEにて、今回の課題の取り組み内容を記述しました。
- ソートの実装と計測の実装は、一通り試した状態です。
  - ソート：バブルは自力、マージはWikiのサンプルコードにかなり頼った形
  - メモリ計測と経過時間計測を試しましたが、上手く動作せず、まだ修正できていません。
- READMEで立てた計画のうち、仮説検証は提出期限に間に合いませんでした。
- ブランチを切り、プルリクエストを作成しました。

## 実行方法
### リポジトリのクローン
````
git clone https://github.com/anmitsu-nagaya/CLAVES_assignment_nagaya
````
### ソート実行コード
以下のmainクラスにデータ件数を入力し、実行してください。
````
public static void main(String[] args) {
      RunMeasurement runMeasurement = new RunMeasurement();
      runMeasurement.runResult(データ件数を入力);
    }
````

## ディレクトリ構成
````
.
├─ src/main/java/org/example/   
│  └─ DataGenerator/      # ランダム、昇順、降順のデータを作成
│  └─ Main/　　　　　　　　#　mainメソッド
│  └─ RunMeasurement/　　　# アルゴリズム実行の経過時間・メモリ量を計測
└─ └─ SortAlgorithms/　　　# ソートアルゴリズムを記述
````
## 検証設定
### ■ 想定アプリケーション：
#### 受講生管理システム（提出したPFより）
PFリンク：https://github.com/anmitsu-nagaya/StudentManagement<br>
サイトURL：https://app.mitsuyonagaya-dev.com/<br>
※ 就活用のためデータはダミーです

### ■ 状況：
- 一覧表示時に受講生をID順に表示したい
- 受講生の整数IDソートキーとする(本来のシステムではUUIDを識別子として使用しているが、本検証では整数IDを想定する)
- 処理タイミング
  - 初回レンダリング時や登録処理後、更新処理後、検索解除後の一覧表示
- 処理を行う場所
  - アプリケーションの業務ロジック（サービス層）<br>※本来であればDBへのSQLアクセス時に「SELECT文に`ORDER BY`句を追加する方法」が一般的だが、今回はアルゴリズムの比較検証のため、アプリケーション側で処理を行う設定とする

### ■比較項目：

| 比較指標           | データ件数                    | データ状態              | ソートキー |
|----------------|--------------------------|--------------------|-------|
| 時間計算量<br>空間計算量 | 1000件<br>5000件<br>10000件 | ランダム<br>整列済み<br>逆順 | 整数ID  |

### ■ソート2種の選択とその理由
#### ＜主要なソート一覧＞

| ソート名　　　 | 平均計算時間　    | 最悪計算時間　    | 空間計算量    | 安定性 | 手法        |
|---------|------------|------------|----------|-----|-----------|
| バブルソート  | $`n^2`$    | $`n^2`$    | 1        | 〇   | 交換        |
| 選択ソート   | $`n^2`$    | $`n^2`$    | 1        | ✕   | 交換        |
| クイックソート | $n \log n$ | $`n^2`$    | $\log n$ | ✕   | パーティショニング |
| マージソート  | $n \log n$ | $n \log n$ | n        | 〇   | マージ       |

#### ＜今回選択したソート＞
- バブルソート
- マージソート

#### ＜選択理由＞
- キーが一意なため「安定性」はソートの種類に影響されないので比較項目の対象外
- 平均計算時間・最悪計算時間・空間計算量の全てで対照的なソートを比較検証することに決定


## 仮説
- データ件数が多くなるほど
  - バブルソートの方が時間計算量が大きくなる
  - マージソートの方が空間計算量が大きくなる
- バブルソートはデータ状態が逆順の時、最も時間計算量が大きくなる（常に左の要素が右の要素より大きいため）
- マージソートはデータ状態がランダムの時、最も時間計算量が大きくなる（小さな単位に分けた際のマージ回数が多くなるため）

## 検証結果
- 以下が実行時の出力画面です。
- 仮説と結果の考察までは着手できませんでした。<br>
![resurt](https://github.com/user-attachments/assets/78dbd5d1-82c0-4589-a814-072dde5b0103)

## 参考サイトリンク
[時間計算量と空間計算量とは？アルゴリズムの性能を測る基本指標](https://qiita.com/oharu121/items/5c124e4c9eca284976b4)<br>
[ソートアルゴリズム徹底解説: 各ソートの実装と比較](https://zenn.dev/brainyblog/articles/sort-algorithms-explained)<br>
[【アルゴリズム】O記法ってなに？初心者必見、プログラムの計算時間を見積もる。](https://note.com/strictlyes/n/n82d0a3874256)<br>
[テクノロジー：SQLの基礎 ソート順序](https://www.oracle.com/jp/technical-resources/articles/sql101/o32sql.html)<br>
[JDK21 APIドキュメント クラスRuntime](https://docs.oracle.com/javase/jp/21/docs/api/java.base/java/lang/Runtime.html)<br>
[JDK21 APIドキュメント クラスSystem
currentTimeMillis()クラス](https://docs.oracle.com/javase/jp/21/docs/api/java.base/java/lang/System.html#currentTimeMillis)<br>
[JDK21 APIドキュメント クラスRandom](https://docs.oracle.com/javase/jp/21/docs/api/java.base/java/util/Random.html)
[Junitで単体テストをする。](https://qiita.com/ryuutamaehara/items/c8efb304b73cc0542e6f)
[Java のメソッドで複数の値を返す方法あれこれ (Generics, Record, Triple, Tuple, 標準ライブラリや外部ライブラリを使用)](https://qiita.com/niwasawa/items/f9ed6552e18b2fa6bcbe)
[【保存版】Gitコマンド一覧と基本的な使い方まとめ](https://qiita.com/SunSunTech/items/d4a7cb524ea55ae50986#git-status)


