# 技术规范

## 技术栈

### 后端

| 技术 | 版本 | 说明 |
|------|------|------|
| JDK | 24.0.2 | Java 开发工具包 |
| Spring Boot | 3.4.1 | 基础框架 |
| Spring Security | 6.x（随 Boot） | 认证与授权 |
| Spring Data JPA | 3.x（随 Boot） | ORM 框架 |
| JJWT | 0.12.6 | JWT Token 生成与验证 |
| Lombok | 1.18.36 | 简化 POJO 代码 |
| MySQL Connector | 8.x（随 Boot） | 数据库驱动 |
| Maven | 3.9+ | 项目构建 |

### 前端

| 技术 | 版本 | 说明 |
|------|------|------|
| Node.js | 20 LTS | JavaScript 运行时 |
| Vue | 3.5+ | 前端框架 |
| Vite | 6.x | 构建工具 |
| Vue Router | 4.x | 前端路由 |
| Axios | 1.x | HTTP 请求库 |
| Element Plus | 2.x | UI 组件库 |

## 环境要求

### 开发环境
- Windows 11 / macOS / Linux
- JDK 24.0.2
- MySQL 8.0.30（端口 3306）
- Maven 3.9+ 或使用 Maven Wrapper
- Node.js 20 LTS

### 数据库
- 数据库名：`book_db`
- 字符集：UTF-8（utf8mb4）
- 时区：Asia/Shanghai（UTC+8）

### 服务端口
- 后端：`8080`
- 前端开发服务器：`5173`

## 架构决策

### AD1. 前后端分离
- 后端只提供 RESTful API，返回 JSON 数据
- 前端独立开发部署，开发时通过 Vite 代理解决跨域
- 生产环境可通过 Nginx 反向代理合并为同域

### AD2. JWT 无状态认证
- 用户登录成功后，后端签发 JWT Token
- 前端将 Token 存储在 localStorage
- 每次请求通过 Axios 拦截器自动在 Header 中携带 Token
- Token 有效期：24 小时

### AD3. 密码安全
- 使用 BCrypt 算法加密存储密码
- 不在任何接口响应中返回密码

### AD4. 分层架构
- Controller → Service → Repository → Entity
- Controller：接收 HTTP 请求，参数校验，调用 Service
- Service：业务逻辑处理
- Repository：数据访问（JPA）
- Entity：数据库表映射

## IDE 推荐
- IntelliJ IDEA Community Edition（后端）
- VS Code（前端）
