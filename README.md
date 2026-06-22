# DiceMonstersProfessional

## 概要

DiceMonstersは、モンスターの収集・育成・進化・配合を行いながら、バトルを楽しむWebアプリケーションです。

プレイヤーはガチャでモンスターを獲得し、育成・進化・配合・強化によってモンスターを成長させます。

モンスターごとの技構成を考えながら、ランダムバトル、プレイヤーバトル、マーケット、トレードなどのコンテンツを楽しめます。

## 主な機能

* ユーザー登録・ログイン
* ランダムバトル
* プレイヤーバトル
* モンスターボックス
* モンスター育成
* モンスター進化
* モンスター配合
* ダイモン図鑑
* モンスターガチャ
* 装備ガチャ
* ショップ
* マーケット
* モンスタートレード
* インベントリ
* マイページ
* ランキング

## 技術スタック

* 言語：Java 25
* 画面：JSP / HTML / CSS / JavaScript
* サーバー処理：Jakarta Servlet
* ライブラリ：JSTL（`jakarta.tags.core`）
* Webサーバー：Apache Tomcat 11.0.15
* データベース：Microsoft SQL Server
* IDE：Eclipse
* バージョン管理：Git / GitHub

## 動作確認環境

* OS：Windows 11
* JDK：25
* Apache Tomcat：11.0.15
* Microsoft SQL Server
* Eclipse

## セットアップ手順

### 1. GitHubからプロジェクトをインポートする

Eclipseを起動し、以下の順番に進みます。

```text
ファイル
→ インポート
→ Git
→ Gitからプロジェクト
→ 次へ
```

インポート元として、以下を選択します。

```text
URIのクローン
```

リポジトリのURIに、以下を入力します。

```text
https://github.com/hozojik/DiceMonstersProfessional.git
```

必要に応じて、GitHubの認証情報を入力してください。

GitHubでは通常のログインパスワードではなく、Personal Access Tokenを使用する場合があります。

次に、クローンするブランチとして以下を選択します。

```text
main
```

ローカルへの保存先を指定して、クローンを実行します。

プロジェクトのインポート方法を選択する画面では、以下を選択してください。

```text
既存Eclipseプロジェクトのインポート
```

プロジェクト一覧に `DiceMonstersProfessional` が表示されたことを確認し、チェックを入れて「完了」を押します。

### 2. データベースを作成する

Microsoft SQL Serverで、本プロジェクト用のデータベースを作成します。

プロジェクト直下の `SQL1` フォルダーに、テーブル作成およびマスターデータ登録用のSQLファイルがあります。

以下の順番でSQLを実行してください。

1. テーブル作成用SQLを実行する
2. マスターデータ登録用SQLを実行する

SQLファイルに実行順が記載されている場合は、その順番に従ってください。

## 3. DB接続設定を行う

DB接続情報を記載する `db.properties` は、`.gitignore` の対象となっているため、GitHubには含まれていません。

各自の環境に合わせて、以下の場所に `db.properties` を作成してください。

```text
DiceMonstersProfessional/src/main/db.properties
```

設定例は以下のとおりです。

```properties
db.url=jdbc:sqlserver://localhost:ポート番号;databaseName=データベース名;integratedSecurity=true;encrypt=true;trustServerCertificate=true;
```

例：

```properties
db.url=jdbc:sqlserver://localhost:1433;databaseName=DiceMonsters;integratedSecurity=true;encrypt=true;trustServerCertificate=true;
```

ポート番号とデータベース名は、各自のSQL Server環境に合わせて変更してください。

`db.properties` には接続情報が含まれるため、Gitへコミットしないでください。

Eclipseでプロジェクトをビルドすると、以下の場所へコピーされる場合があります。

```text
DiceMonstersProfessional/build/classes/db.properties
```

通常は `build/classes` 側を直接編集せず、`src/main/db.properties` を編集してください。

### 4. Apache Tomcatを設定する

Eclipseの「サーバー」ビューから、Apache Tomcat 11を登録します。

Tomcatを登録した後、`DiceMonstersProfessional` プロジェクトをサーバーへ追加してください。

Tomcatを起動し、Eclipseのコンソールに以下のようなメッセージが表示されることを確認します。

```text
プロトコルハンドラー ["http-nio-8080"] を開始しました。
サーバーの起動
```

### 5. アプリケーションへアクセスする

Tomcatを起動後、以下のURLへアクセスしてください。

```text
http://localhost:8080/DiceMonstersProfessional/TopServlet
```

初めて利用する場合は、以下のユーザー登録画面からアカウントを作成できます。

```text
http://localhost:8080/DiceMonstersProfessional/RegisterServlet
```

本プロジェクトのコンテキストパスは、以下のとおりです。

```text
DiceMonstersProfessional
```

## 使い方

1. ユーザー名、パスワード、確認用パスワードを入力して、ユーザー登録を行います。
2. 登録したアカウントでログインします。
3. ガチャ画面へ移動します。
4. 初回10連ガチャを実行し、モンスターを獲得します。
5. バトルで経験値やゴールドを獲得します。
6. 育成・進化・配合・強化によって、モンスターを成長させます。
7. マーケットやトレードを利用します。

## ディレクトリ構成

```text
DiceMonstersProfessional
├── .settings
├── build
├── SQL1
│   └── SQLファイル
├── src
│   └── main
│       ├── db.properties
│       ├── java
│       │   ├── dao
│       │   ├── filter
│       │   ├── model
│       │   ├── servlet
│       │   └── util
│       └── webapp
│           ├── css
│           ├── equipment
│           ├── gacha
│           ├── images
│           ├── player
│           ├── shop
│           ├── trade
│           ├── video
│           ├── META-INF
│           ├── WEB-INF
│           ├── login.jsp
│           └── register.jsp
├── .classpath
├── .gitignore
├── .project
├── README.md
└── 要件定義書.md
```

※ `db.properties` は各自で作成するファイルであり、GitHubには含まれていません。

## ドキュメント

詳しい仕様については、プロジェクト直下の以下のファイルを参照してください。

```text
要件定義書.md
```

## チームメンバー

* 寳藏寺
* 宮崎
* 山口
