# 数据库设计文档

## 数据库信息

- 数据库名：`book_db`
- 字符集：`utf8mb4`
- 排序规则：`utf8mb4_unicode_ci`

## 表结构

### users — 用户表

| 字段 | 类型 | 约束 | 说明 |
|------|------|------|------|
| id | BIGINT | PK, AUTO_INCREMENT | 用户ID |
| username | VARCHAR(50) | NOT NULL, UNIQUE | 用户名 |
| password | VARCHAR(255) | NOT NULL | 密码（BCrypt加密） |
| role | VARCHAR(20) | NOT NULL, DEFAULT 'READER' | 角色：ADMIN / READER |
| created_at | DATETIME | NOT NULL, DEFAULT CURRENT_TIMESTAMP | 创建时间 |

**索引**：
- `uk_username` UNIQUE (username)

---

### books — 图书表

| 字段 | 类型 | 约束 | 说明 |
|------|------|------|------|
| id | BIGINT | PK, AUTO_INCREMENT | 图书ID |
| title | VARCHAR(200) | NOT NULL | 书名 |
| author | VARCHAR(100) | NOT NULL | 作者 |
| isbn | VARCHAR(20) | NULLABLE | ISBN号 |
| category | VARCHAR(50) | NULLABLE | 分类 |
| publisher | VARCHAR(100) | NULLABLE | 出版社 |
| publish_date | DATE | NULLABLE | 出版日期 |
| description | TEXT | NULLABLE | 简介 |
| created_at | DATETIME | NOT NULL, DEFAULT CURRENT_TIMESTAMP | 创建时间 |
| updated_at | DATETIME | NOT NULL, DEFAULT CURRENT_TIMESTAMP ON UPDATE | 更新时间 |

**索引**：
- `idx_title` (title)
- `idx_author` (author)
- `idx_category` (category)

---

## 初始化数据

### 默认管理员
| username | password | role |
|----------|----------|------|
| admin | (BCrypt) admin123 | ADMIN |

### 示例图书（5~10 本）

| 书名 | 作者 | 分类 |
|------|------|------|
| Java编程思想 | Bruce Eckel | 计算机 |
| 深入理解Java虚拟机 | 周志明 | 计算机 |
| Spring实战 | Craig Walls | 计算机 |
| 人月神话 | Frederick Brooks | 计算机 |
| 活着 | 余华 | 文学 |
| 三体 | 刘慈欣 | 科幻 |
| 万历十五年 | 黄仁宇 | 历史 |
| 人类简史 | Yuval Noah Harari | 历史 |

---

## JPA 配置

```yaml
spring:
  jpa:
    hibernate:
      ddl-auto: update        # 开发阶段自动更新表结构
    show-sql: true            # 开发阶段显示 SQL
  sql:
    init:
      mode: always            # 每次启动执行 data.sql
```

- 生产环境应改为 `ddl-auto: validate` 或 `none`
- `data.sql` 用于初始化数据，JPA 建表后执行
