# docker-practice-api

Docker Compose を使った Spring Boot API + PostgreSQL のサンプルプロジェクトです。

## 必要な環境

- **Docker** と **Docker Compose**
- 指定したポート使用可能であること

## セットアップ・起動

```bash
# コンテナのビルドと起動
docker compose up --build

# バックグラウンドで起動する場合
docker compose up -d --build
```

## アクセス

| サービス   | URL                   | 説明                         |
| ---------- | --------------------- | ---------------------------- |
| API        | http://localhost:8080 | Spring Boot API              |
| PostgreSQL | localhost:5435        | DB（ホストから接続する場合） |

### API エンドポイント

```
GET /api/hello?lang={言語コード}
```

例: `http://localhost:8080/api/hello?lang=ja`

## プロジェクト構成

```
.
├── api/                 # Spring Boot アプリケーション
│   ├── src/
│   └── Dockerfile
├── db/
│   └── initdb/          # DB 初期化スクリプト
└── docker-compose.yml
```

## 技術スタック

- **API**: Spring Boot 4.x, Java 17, Spring Data JPA
- **DB**: PostgreSQL 15
- **ビルド**: Gradle
