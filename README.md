# webapp-knowledge

FE-BE の知見共有用に切り出した最小構成のサンプルです。

## 構成

- `frontend`
  - ログイン画面
  - TOP画面
  - `AuthContext` でログイン状態 / ユーザー情報を保持
  - SWR で TOP API を取得
  - Snackbar で API 成功/失敗メッセージを表示
- `api`
  - `@LoginRequired` + `Aspect` による認証
  - Cookie に保存した JWT の発行/検証
  - `BusinessException` / `GlobalExceptionHandler`
  - ログイン API / ログインユーザー取得 API / TOP API

## Docker で起動

```bash
cd webapp-knowledge
docker compose up --build
```

- Frontend: `http://localhost:3000`
- API: `http://localhost:8080`

停止:

```bash
docker compose down
```

## フロント起動

```bash
cd webapp-knowledge/frontend
npm install
npm run dev
```

`NEXT_PUBLIC_API_BASE_URL` を未指定の場合は `http://localhost:8080` を参照します。

## API 起動

```bash
cd webapp-knowledge/api
mvn spring-boot:run
```

## サンプルログイン情報

- email: `demo@example.com`
- password: `password123`

## 補足

- API は DB ではなく `InMemoryUserRepository` を使っています。
- JWT はログイン時に HttpOnly Cookie へ保存します。
- 実案件で使う場合は、永続化・リフレッシュトークン・CSRF 方針・鍵管理を別途検討してください。
