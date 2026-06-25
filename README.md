# 图书管理系统

## 项目介绍

本项目是一个基于 Spring Boot + MyBatis 的 Web 图书管理系统，采用前后端分离架构，实现了图书管理、用户管理、借阅管理、预约管理、评论管理等核心功能。系统支持管理员和普通用户两种角色，管理员可以进行图书、用户、借阅等全面管理，普通用户可以浏览图书、借阅图书、预约图书、发表评论等。

## 技术栈

### 后端技术
- **框架**：Spring Boot 2.7.x
- **持久层**：MyBatis
- **数据库**：MySQL 8.0
- **构建工具**：Maven
- **JDK版本**：JDK 1.8

### 前端技术
- **HTML5** + **CSS3** + **JavaScript**（原生JS）
- **响应式布局**：支持PC端和移动端
- **AJAX**：异步数据交互

## 功能特性

### 管理员功能
- 📊 **数据统计**：图书总数、藏书量、借阅量、用户数等统计数据
- 📚 **图书管理**：图书的增删改查、分类管理
- 👥 **用户管理**：用户的增删改查、角色分配、状态管理
- 📖 **借阅管理**：借阅记录查询、图书归还、超期状态更新
- 📅 **预约管理**：预约记录查询、预约状态管理
- 📁 **分类管理**：图书分类的增删改查

### 普通用户功能
- 🔐 **用户注册/登录**：支持用户注册和登录
- 📚 **图书浏览**：图书列表、图书详情、分类筛选、关键词搜索
- 📖 **图书借阅**：在线借阅图书、查看借阅记录、归还图书
- 📅 **图书预约**：图书缺货时可预约，归还后优先借阅
- 💬 **图书评论**：对图书进行评分和评论
- 👤 **个人中心**：查看个人信息、修改密码、查看借阅历史

## 数据库设计

系统共设计6张数据库表：

1. **用户表 (user)**：存储用户信息，包括用户名、密码、角色、状态等
2. **图书表 (book)**：存储图书信息，包括书名、作者、ISBN、价格、库存等
3. **分类表 (category)**：存储图书分类信息，支持多级分类
4. **借阅记录表 (borrow_record)**：存储图书借阅记录，包括借阅时间、归还时间、状态等
5. **评论表 (comment)**：存储用户对图书的评论和评分
6. **预约表 (appointment)**：存储用户的图书预约记录

详细的数据库表结构请参考 `sql/init.sql` 文件。

## 项目结构

```
library-management-system/
├── src/
│   ├── main/
│   │   ├── java/com/library/
│   │   │   ├── common/          # 公共类
│   │   │   │   ├── Result.java       # 统一返回结果
│   │   │   │   ├── PageResult.java   # 分页结果封装
│   │   │   │   └── PageQuery.java    # 分页查询参数
│   │   │   ├── config/          # 配置类
│   │   │   │   └── WebConfig.java    # Web配置（拦截器、跨域等）
│   │   │   ├── controller/      # 控制层
│   │   │   │   ├── UserController.java
│   │   │   │   ├── BookController.java
│   │   │   │   ├── CategoryController.java
│   │   │   │   ├── BorrowController.java
│   │   │   │   ├── CommentController.java
│   │   │   │   ├── AppointmentController.java
│   │   │   │   └── DashboardController.java
│   │   │   ├── entity/          # 实体类
│   │   │   │   ├── User.java
│   │   │   │   ├── Book.java
│   │   │   │   ├── Category.java
│   │   │   │   ├── BorrowRecord.java
│   │   │   │   ├── Comment.java
│   │   │   │   └── Appointment.java
│   │   │   ├── interceptor/     # 拦截器
│   │   │   │   └── AuthInterceptor.java  # 登录认证拦截器
│   │   │   ├── mapper/          # 数据访问层
│   │   │   │   ├── UserMapper.java
│   │   │   │   ├── BookMapper.java
│   │   │   │   ├── CategoryMapper.java
│   │   │   │   ├── BorrowRecordMapper.java
│   │   │   │   ├── CommentMapper.java
│   │   │   │   └── AppointmentMapper.java
│   │   │   ├── service/         # 业务逻辑层
│   │   │   │   ├── UserService.java
│   │   │   │   ├── BookService.java
│   │   │   │   ├── CategoryService.java
│   │   │   │   ├── BorrowService.java
│   │   │   │   ├── CommentService.java
│   │   │   │   ├── AppointmentService.java
│   │   │   │   └── impl/             # 实现类
│   │   │   └── LibraryApplication.java   # 启动类
│   │   ├── resources/
│   │   │   ├── mapper/           # MyBatis XML映射文件
│   │   │   ├── static/           # 静态资源
│   │   │   │   ├── css/
│   │   │   │   └── js/
│   │   │   ├── templates/        # 模板文件
│   │   │   └── application.yml   # 配置文件
│   │   └── webapp/               # 前端页面
│   │       ├── admin/            # 管理后台页面
│   │       ├── login.html        # 登录页
│   │       ├── register.html     # 注册页
│   │       ├── index.html        # 首页
│   │       ├── books.html        # 图书列表页
│   │       ├── book-detail.html  # 图书详情页
│   │       └── profile.html      # 个人中心页
│   └── test/                     # 测试代码
├── sql/
│   └── init.sql                  # 数据库初始化脚本
├── pom.xml                       # Maven配置文件
└── README.md                     # 项目说明文档
```

## 部署说明

### 环境要求
- JDK 1.8+
- Maven 3.6+
- MySQL 8.0+

### 部署步骤

1. **创建数据库**
   ```sql
   CREATE DATABASE library_management DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   ```

2. **导入数据**
   ```bash
   mysql -u root -p library_management < sql/init.sql
   ```

3. **修改配置**
   
   修改 `src/main/resources/application.yml` 中的数据库连接信息：
   ```yaml
   spring:
     datasource:
       url: jdbc:mysql://localhost:3306/library_management?useUnicode=true&characterEncoding=utf8&serverTimezone=Asia/Shanghai
       username: root
       password: your_password
   ```

4. **编译打包**
   ```bash
   mvn clean package
   ```

5. **运行项目**
   ```bash
   java -jar target/library-management-system-1.0.0.jar
   ```

6. **访问系统**
   
   - 首页地址：http://localhost:8080/library/
   - 管理后台：http://localhost:8080/library/admin/index.html

### 测试账号

| 角色 | 用户名 | 密码 |
|------|--------|------|
| 管理员 | admin | 123456 |
| 普通用户 | zhangsan | 123456 |
| 普通用户 | lisi | 123456 |

## API接口文档

### 用户相关
- `POST /api/user/login` - 用户登录
- `POST /api/user/register` - 用户注册
- `POST /api/user/logout` - 用户登出
- `GET /api/user/info` - 获取当前用户信息
- `GET /api/user/list` - 分页查询用户列表
- `POST /api/user/add` - 新增用户
- `POST /api/user/update` - 更新用户信息
- `POST /api/user/delete/{id}` - 删除用户
- `POST /api/user/changePassword` - 修改密码

### 图书相关
- `GET /api/book/detail/{id}` - 查询图书详情
- `GET /api/book/list` - 分页查询图书列表
- `GET /api/book/all` - 查询所有图书
- `POST /api/book/add` - 新增图书
- `POST /api/book/update` - 更新图书信息
- `POST /api/book/delete/{id}` - 删除图书
- `GET /api/book/hot` - 查询热门图书

### 分类相关
- `GET /api/category/list` - 查询所有分类
- `GET /api/category/{id}` - 根据ID查询分类
- `POST /api/category/add` - 新增分类
- `POST /api/category/update` - 更新分类
- `POST /api/category/delete/{id}` - 删除分类

### 借阅相关
- `POST /api/borrow/borrowBook` - 借阅图书
- `POST /api/borrow/returnBook/{recordId}` - 归还图书
- `GET /api/borrow/myRecords` - 查询我的借阅记录
- `GET /api/borrow/list` - 分页查询借阅记录
- `GET /api/borrow/count` - 查询当前借阅数量
- `POST /api/borrow/updateOverdue` - 更新超期状态

### 评论相关
- `GET /api/comment/list` - 查询图书评论列表
- `POST /api/comment/add` - 新增评论
- `POST /api/comment/update` - 更新评论
- `POST /api/comment/delete/{id}` - 删除评论

### 预约相关
- `GET /api/appointment/myAppointments` - 查询我的预约
- `GET /api/appointment/list` - 分页查询预约列表
- `POST /api/appointment/add` - 新增预约
- `POST /api/appointment/cancel/{id}` - 取消预约
- `POST /api/appointment/delete/{id}` - 删除预约

## 开发说明

### 开发规范
- 遵循 RESTful API 设计规范
- 统一返回结果格式：`{code, message, data}`
- 使用事务管理保证数据一致性
- 使用拦截器进行登录认证
- 代码分层清晰，职责明确

### 注意事项
1. 借阅图书时会自动扣减库存，归还时自动增加库存
2. 图书评论会自动计算平均评分
3. 预约图书在归还后会自动通知第一个预约用户
4. 超期图书会自动更新状态为"已超期"
5. 管理员账号可以访问所有功能，普通用户只能访问用户端功能

## 版本历史

### v1.0.0 (2026-06-24)
- 初始版本发布
- 实现图书管理、用户管理、借阅管理等核心功能
- 实现管理员后台和用户端页面
- 实现评论和预约功能

## 许可证

本项目仅供学习和研究使用。
