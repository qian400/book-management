# API 接口规范

## 通用约定

### 请求格式
- Content-Type：`application/json`
- 认证方式：请求头携带 `Authorization: Bearer {token}`

### 响应格式

#### 成功响应
```json
{
  "code": 200,
  "message": "success",
  "data": { ... }
}
```

#### 错误响应
```json
{
  "code": 400,
  "message": "错误描述",
  "data": null
}
```

### 错误码

| code | 说明 |
|------|------|
| 200 | 成功 |
| 400 | 请求参数错误 |
| 401 | 未认证（Token 缺失或无效） |
| 403 | 无权限 |
| 404 | 资源不存在 |
| 500 | 服务器内部错误 |

---

## 认证接口

### POST /api/auth/register — 注册

**权限**：公开

**请求体**：
```json
{
  "username": "reader1",
  "password": "123456"
}
```

**成功响应** (200)：
```json
{
  "code": 200,
  "message": "注册成功",
  "data": null
}
```

**失败响应** (400)：
```json
{
  "code": 400,
  "message": "用户名已存在",
  "data": null
}
```

---

### POST /api/auth/login — 登录

**权限**：公开

**请求体**：
```json
{
  "username": "admin",
  "password": "admin123"
}
```

**成功响应** (200)：
```json
{
  "code": 200,
  "message": "登录成功",
  "data": {
    "token": "eyJhbGciOiJIUzI1NiJ9...",
    "username": "admin",
    "role": "ADMIN"
  }
}
```

**失败响应** (401)：
```json
{
  "code": 401,
  "message": "用户名或密码错误",
  "data": null
}
```

---

## 图书接口

### GET /api/books — 图书列表

**权限**：登录即可

**请求参数**（Query）：
| 参数 | 类型 | 必填 | 说明 |
|------|------|------|------|
| keyword | String | 否 | 搜索关键字（模糊匹配书名和作者） |
| page | int | 否 | 页码，默认 0 |
| size | int | 否 | 每页条数，默认 10 |

**成功响应** (200)：
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "content": [
      {
        "id": 1,
        "title": "Java编程思想",
        "author": "Bruce Eckel",
        "isbn": "978-7-111-21382-6",
        "category": "计算机",
        "publisher": "机械工业出版社",
        "publishDate": "2007-06-01",
        "description": "本书赢得了全球程序员的广泛赞誉..."
      }
    ],
    "totalElements": 25,
    "totalPages": 3,
    "number": 0,
    "size": 10
  }
}
```

---

### GET /api/books/{id} — 图书详情

**权限**：登录即可

**成功响应** (200)：
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": 1,
    "title": "Java编程思想",
    "author": "Bruce Eckel",
    "isbn": "978-7-111-21382-6",
    "category": "计算机",
    "publisher": "机械工业出版社",
    "publishDate": "2007-06-01",
    "description": "本书赢得了全球程序员的广泛赞誉...",
    "createdAt": "2026-07-16T10:00:00",
    "updatedAt": "2026-07-16T10:00:00"
  }
}
```

**失败响应** (404)：
```json
{
  "code": 404,
  "message": "图书不存在",
  "data": null
}
```

---

### POST /api/books — 新增图书

**权限**：ADMIN

**请求体**：
```json
{
  "title": "Java编程思想",
  "author": "Bruce Eckel",
  "isbn": "978-7-111-21382-6",
  "category": "计算机",
  "publisher": "机械工业出版社",
  "publishDate": "2007-06-01",
  "description": "本书赢得了全球程序员的广泛赞誉..."
}
```

**成功响应** (200)：
```json
{
  "code": 200,
  "message": "添加成功",
  "data": { "id": 1, "title": "Java编程思想", ... }
}
```

---

### PUT /api/books/{id} — 更新图书

**权限**：ADMIN

**请求体**：同 POST，所有字段可选，只更新传入的字段

**成功响应** (200)：
```json
{
  "code": 200,
  "message": "更新成功",
  "data": { "id": 1, "title": "Java编程思想(第4版)", ... }
}
```

---

### DELETE /api/books/{id} — 删除图书

**权限**：ADMIN

**成功响应** (200)：
```json
{
  "code": 200,
  "message": "删除成功",
  "data": null
}
```
