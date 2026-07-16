# CLAUDE.md — AI 助手指引

> 这是图书管理系统的 AI 助手指引文件。每次 AI 开始工作时，应首先阅读本文件了解项目规范和当前状态。

---

## 项目概览

基于 Spring Boot + Vue 3 的图书管理系统，前后端分离架构。
- 后端：Java 24 + Spring Boot 3.4 + Maven
- 前端：Vue 3 + Vite + Element Plus
- 数据库：MySQL 8.0.30

---

## 标准文档索引

在开始任何开发工作前，请先查阅对应的标准文档：

| 文档 | 路径 | 何时查阅 |
|------|------|----------|
| 需求规格 | [docs/requirements.md](docs/requirements.md) | 不清楚功能细节时 |
| 技术规范 | [docs/tech-spec.md](docs/tech-spec.md) | 环境配置、技术选型时 |
| UI 设计规范 | [docs/design-spec.md](docs/design-spec.md) | 编写前端页面和组件时 |
| 执行计划 | [docs/execution-plan.md](docs/execution-plan.md) | 每天开始工作前 |
| API 规范 | [docs/api-spec.md](docs/api-spec.md) | 编写后端接口或前端 API 调用时 |
| 数据库设计 | [docs/database-schema.md](docs/database-schema.md) | 编写实体类或修改表结构时 |

---

## 开发日志

每天开始工作时，查看当天的开发日志文件：

```
dev-logs/YYYY-MM-DD.md
```

每天结束工作时，在日志中记录：
- ✅ 已完成的事项
- 📋 待办事项
- ⚠️ 遇到的问题和解决方案

---

## 工作流程

1. **开始**：阅读 `docs/execution-plan.md`，确认当前处于哪个阶段
2. **查阅**：根据阶段任务，查阅对应的标准文档
3. **开发**：按照阶段任务清单逐项完成
4. **验证**：每完成一项任务，按照验证标准检查
5. **记录**：在当日 `dev-logs/` 中更新进度

---

## 项目目录结构

```
book-management/
├── CLAUDE.md               # ← 本文件
├── docs/                   # 项目标准文档
│   ├── requirements.md
│   ├── tech-spec.md
│   ├── design-spec.md
│   ├── execution-plan.md
│   ├── api-spec.md
│   └── database-schema.md
├── dev-logs/               # 每日开发日志
├── backend/                # Spring Boot 后端
│   ├── pom.xml
│   └── src/
│       ├── main/java/com/bookmgmt/
│       │   ├── config/         # 配置类
│       │   ├── controller/     # REST 控制器
│       │   ├── service/        # 业务逻辑
│       │   ├── repository/     # 数据访问
│       │   ├── entity/         # JPA 实体
│       │   ├── dto/            # 数据传输对象
│       │   ├── security/       # JWT 与安全
│       │   └── exception/      # 全局异常处理
│       └── main/resources/
│           ├── application.yml
│           └── data.sql
└── frontend/               # Vue 3 前端
    └── src/
        ├── api/            # HTTP API 封装
        ├── views/          # 页面组件
        ├── components/     # 公共组件
        └── router/         # 路由配置
```

---

## 开发规范

### 后端
- 使用 Lombok 简化 Getter/Setter/构造器
- Controller 只做参数接收和校验，业务逻辑放 Service
- 接口层使用 DTO，不直接暴露 Entity
- 统一响应格式：`{ code, message, data }`

### 前端
- 使用 Vue 3 Composition API（`<script setup>`）
- Element Plus 组件统一使用中文
- API 调用通过 `api/` 目录下的模块封装
- 所有页面保持淡蓝色主题风格
