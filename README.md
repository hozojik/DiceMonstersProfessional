# DiceMonstersProfessional

## 概要

DiceMonstersは、モンスターの収集・育成・進化・配合を行いながらバトルを楽しむWebアプリケーションです。

プレイヤーはガチャでモンスターを獲得し、育成や配合によってステータス強化しながら、
独自の技構成を考え、ランダムバトルやプレイヤーバトル、
マーケットやトレードなど様々なコンテンツを楽しむことができます。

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
* 画面：JSP
* サーバー処理：Servlet
* Webサーバー：Apache Tomcat 11.0.15
* データベース：Microsoft SQL Server
* IDE：Eclipse
* ライブラリ：JSTL（jakarta.tags.core）
* バージョン管理：Git / GitHub

## 動作環境

* JDK 25以上
* Apache Tomcat 11.0.15
* Microsoft SQL Server
* Eclipse

## セットアップ手順


### 1. DB接続設定

本プロジェクトでは `db.properties` を.gitignoreに入れ、
ポート番号を各々dbと接続しているため、`db.properties`を各自で作成してください。

以下の場所に配置してください。

```text
dicemonsters/src/main/db.properties
dicemonsters/build/classes/db.properties
```

内容は各自の環境に合わせて設定してください。

```properties
db.url=jdbc:sqlserver://localhost:(ポート番号);databaseName=(データベース名);integratedSecurity=true;encrypt=true;trustServerCertificate=true;
```

またプロジェクト直下の「SQL1」からテーブルを作成し、マスタデータをインサートしてください。

### 2. アクセス

ブラウザで以下にアクセスしてください。

```text
http://localhost:8080/dicemonsters/RegisterServlet
```

## 3.使い方

1. ユーザー名、パスワード、パスワード確認を入力しユーザー登録を行う
2.ガチャ画面に進む
3. 初回10連ガチャを実行する
4. バトルで経験値やゴールドを獲得する
5. 進化や配合、強化で強力なモンスターを作成する
6. マーケットやトレードを活用する

## 4.ディレクトリ構成

```text
dicemonsters
├── .settinga
├── .build
├── SQL1 ←SQLインサート文あり。これをＳＱＬで挿入してください
│
├── src
│  └── main←ここにdb.propertiesを追加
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
├──.classpath
├──.gitignore
├──.project
├── README.md
└── 要件定義書.md
```

## 5.ドキュメント


* 要件定義書.mdを参照してください。

## 6.チームメンバー

* 寳藏寺
* 宮崎
* 山口
