<div align="center">

<img src=".github/icon.png" width="96" height="96" alt="">

# ServerTransfer

メニューで選んだ別のサーバーへ、プロキシなしで移動する（Minecraft プラグイン、Paper / Purpur）

[![build](https://img.shields.io/github/actions/workflow/status/AxAce67/ServerTransfer/ci.yml?branch=main&label=build)](https://github.com/AxAce67/ServerTransfer/actions/workflows/ci.yml) [![release](https://img.shields.io/github/v/release/AxAce67/ServerTransfer?include_prereleases&label=release)](https://github.com/AxAce67/ServerTransfer/releases) [![license](https://img.shields.io/github/license/AxAce67/ServerTransfer)](LICENSE)<br>
![Minecraft](https://img.shields.io/badge/Minecraft-1.20.5%E2%80%9326.3-62B47A) ![server](https://img.shields.io/badge/server-Paper%20%7C%20Purpur-1E88E5) ![Java](https://img.shields.io/badge/Java-21%2B-E76F00)

[English](README.md) | **日本語**

</div>

ダウンロード: [CraftShelf](https://shelf.aki.sh/p/servertransfer) · [GitHub Releases](https://github.com/AxAce67/ServerTransfer/releases)

`/st` で行き先を選ぶと、Minecraft の転送機能で別のサーバーへ移動できます。Minecraft 1.20.5 以降で使え、BungeeCord や Velocity は不要です。

<img src=".github/images/ja/menu.jpg" width="100%" alt="サーバーを選ぶメニュー">

## できること

- メニューに、サーバーごとのオンライン状態と人数が出ます。`/st list` では、応答時間も見られます
- 移動の前に 3 秒のカウントダウンがあります。動いたりダメージを受けたりすると中止します
- 応答のないサーバーへは移動させません
- `/st <サーバー>` でメニューを開かずに移動できます。`/st send` を使えば、NPC やコマンドブロックからも移動させられます
- サーバーの追加、削除、並べ替えはゲームの中でできます
- メニューを開くアイテムをホットバーに配れます（初期設定はオフ）
- 権限を付けたサーバーは、その権限がない人のメニューに出ません

## はじめ方

**移動先のサーバーは、どれも `server.properties` に `accepts-transfers=true` が必要です。** これがないと、プレイヤーはエラーで切断されます。このプラグインを入れる側のサーバーには不要です。

1. jar を `plugins/` に入れてサーバーを起動します。
2. アイコンにしたいアイテムを手に持って、`/st add lobby lobby.example.com` のように打ちます。ポートは `ホスト:ポート` の形で書けます。
3. `/st` でメニューを開きます。並べ替えは `/st edit` です。名前や説明は `plugins/ServerTransfer/config.yml` で変え、`/st reload` で反映します。

移動先には新しく接続するので、持ち物や位置は移動先のサーバーのものになります。

### 移動の取り消しを試す

初期設定では、行き先を選んでから 3 秒以内に隣のブロックまで歩くかジャンプすると、元のサーバーに残ります。すぐに移動したい場合は `transfer.countdown-seconds` を `0` にします。

![移動の取り消しを試す](docs/images/cancel-ja.gif)

### 村のサーバーへ移動する

`/st` を開き、オンラインの `Village` を選びます。初期設定では 3 秒間その場で待つと接続先が切り替わります。行き先の名前と人数は `/st list` でも確認できます。

撮影ではローカルの Paper サーバー 2 台を使い、接続後に村を見渡せる位置へカメラを移しました。実際の到着地点は移動先のサーバーが決めます。

<details>
<summary>実演を見る　村のサーバーへ移動する</summary>

![エメラルドを選び、3秒待って別サーバーの村へ移動](docs/images/travel-ja.gif)

</details>

### ロビーに移動できるか確かめる

1. `/st list` で登録した `lobby` の応答を確認します。
2. `/st lobby` で移動します。初期設定では、カウントダウンが終わるまでその場に立ってください。
3. 一覧ではオンラインなのに移動すると切断される場合は、ロビー側の `server.properties` で `accepts-transfers=true` を確認します。

## コマンドと権限

`/st` は `/servertransfer` の省略形です。

| コマンド | 権限 | 内容 |
|---|---|---|
| `/st` | `servertransfer.use` | メニューを開く |
| `/st <サーバー>` | `servertransfer.use` | サーバーへ移動 |
| `/st list` | `servertransfer.use` | サーバーの一覧と状態（クリックで移動） |
| `/st send <プレイヤー\|@a> <サーバー>` | `servertransfer.admin` | プレイヤーを移動させる（カウントダウンなし） |
| `/st add <ID> <アドレス> [スロット]` | `servertransfer.admin` | サーバーを追加（アイコンは手に持ったアイテム） |
| `/st remove <サーバー>` | `servertransfer.admin` | サーバーを削除 |
| `/st edit [行数]` | `servertransfer.admin` | アイコンをドラッグで並べ、閉じると保存 |
| `/st reload` | `servertransfer.admin` | 設定とメッセージを再読み込み |

`servertransfer.use` は全員、`servertransfer.admin` は OP に付きます。
`servertransfer.bypass`（初期設定では誰にも付きません）があると、カウントダウンと待ち時間がなくなります。
`permission` を設定したサーバーは、その権限がないプレイヤーには表示されません。

## 設定

`plugins/ServerTransfer/config.yml` にあります。ファイルの中に英語の説明も付いています。

| 項目 | 初期設定 | 内容 |
|---|---|---|
| `language` | `auto` | メッセージの言語。`auto` はプレイヤーのゲームの言語 |
| `update-check` | `true` | 新しい版が出たことを、管理者とコンソールに知らせる |
| `menu.title` | | メニューの題名。空なら、それぞれの人の言語で表示 |
| `menu.rows` | `1` | メニューの行数（1〜6）。入りきらないときは自動で増える |
| `menu.filler` | なし | 空いたマスを埋めるアイテム。例: `GRAY_STAINED_GLASS_PANE` |
| `menu.show-status`、`menu.show-players` | `true` | オンライン状態と人数を出す |
| `status.refresh-seconds` | `5` | 調べた状態を使い回す秒数 |
| `status.timeout-ms` | `1500` | 応答を待つ時間（ミリ秒） |
| `transfer.countdown-seconds` | `3` | 移動までの秒数。`0` ならすぐ |
| `transfer.cancel-on-move`、`transfer.cancel-on-damage` | `true` | 動いたとき、ダメージを受けたときに中止する |
| `transfer.check-online` | `true` | 先に応答を確かめ、なければ移動させない |
| `transfer.cooldown-seconds` | `3` | 次に移動できるまでの秒数 |
| `join-item.enabled` | `false` | メニューを開くアイテムを配る。種類、場所、名前も `join-item` で変えられる |
| `servers.<ID>` | | `address`、`name`、`icon`、`slot`、`lore`、`permission` |

サーバーは次のように書きます。名前と説明では `{online}`（人数）、`{max}`（最大人数）、`{ping}`（応答時間）が使えます。

```yaml
servers:
  lobby:
    address: "lobby.example.com"
    name: "<green>Lobby"
    icon: GRASS_BLOCK
    slot: 0
    lore:
      - "<gray>人数: {online}/{max}"
    permission: ""        # 書くと、この権限がない人には見えない
```

メッセージを変えるには、`plugins/ServerTransfer/lang/messages_ja.properties` を作り、変えたいものだけを書きます。
一覧は [messages_ja.properties](src/main/resources/lang/messages_ja.properties) にあります。

## アドレスとプロキシ

アドレスは、書いたとおりにプレイヤーへ送ります。SRV レコードはプレイヤーの Minecraft が調べるので、ホスト名で振り分けるプロキシや
ホスティングでも動きます。状態を調べるときも、同じ方法で SRV レコードを見ます。

移動先はプロキシでもかまいません。Velocity なら `accepts-transfers = true` にします。

## 1.x からの更新

jar を入れ替えるだけです。古い `config.yml` は最初の起動で変換し、元のファイルは `config-1.x.yml` として残します。

## 動作環境

- Paper 1.20.5〜26.3、または Purpur などの派生版。Spigot と Folia では動きません
- Java 21 以降
- メッセージは日本語と英語。プレイヤーのゲームの言語に合わせます
- サーバーのバージョンや人数などの統計を、匿名で [bStats](https://bstats.org) に送ります。止めるには `plugins/bStats/config.yml` で `enabled: false` にします
- 新しい版があるかを、1 日 2 回 [CraftShelf](https://shelf.aki.sh) に問い合わせます。送るのは、このプラグインと Minecraft のバージョンだけです。止めるには `config.yml` で `update-check: false` にします

## ビルド

```bash
./gradlew build                     # build/libs に jar を作成し、単体テストを実行
./gradlew runServer                 # テスト用サーバー
scripts/smoke-test.sh 1.20.5 26.3   # バージョンごとに実サーバーで確認
```

## ライセンス

[MIT](LICENSE)
