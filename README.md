# 车辆缺陷检测后端系统

## 项目简介

车辆缺陷检测后端系统是一个基于 Spring Boot 的微服务应用，提供车辆缺陷检测的 API 服务。系统通过 gRPC 与检测服务通信，支持用户认证、数据管理和缺陷检测等功能。

## 技术栈

- **Java 21**
- **Spring Boot 3.2.3**
- **Spring Security** - 安全认证
- **MyBatis** - 数据库 ORM 框架
- **MySQL 8.0.33** - 数据库
- **gRPC** - 微服务通信
- **JWT** - 身份验证
- **FastJSON2** - JSON 处理
- **Log4j2** - 日志框架
- **Maven** - 项目构建工具

## 功能特性

- 用户注册与登录
- JWT 身份验证
- 车辆缺陷检测（通过 gRPC 调用检测服务）
- 检测结果管理
- 数据持久化存储
- RESTful API 接口

## 项目结构

```
src/
├── main/
│   ├── java/com/
│   │   ├── VehicleDefectDetectionBackendApplication.java  # 主启动类
│   │   ├── config/                                        # 配置类
│   │   │   ├── FastJson2Config.java
│   │   │   └── WebConfig.java
│   │   ├── controller/                                    # 控制器
│   │   │   ├── DataController.java
│   │   │   ├── DetectionController.java
│   │   │   └── UserController.java
│   │   ├── interceptor/                                   # 拦截器
│   │   │   ├── AuthInterceptor.java
│   │   │   └── JwtInterceptor.java
│   │   ├── mapper/                                        # MyBatis 映射器
│   │   │   ├── DataMapper.java
│   │   │   ├── DetectionMapper.java
│   │   │   └── UserMapper.java
│   │   ├── module/                                        # 数据模型
│   │   │   ├── DetectionResult.java
│   │   │   ├── LoginResult.java
│   │   │   ├── Result.java
│   │   │   └── User.java
│   │   ├── service/                                       # 业务逻辑
│   │   │   ├── DataService.java
│   │   │   ├── DetectionGrpcClient.java
│   │   │   ├── DetectionService.java
│   │   │   └── UserService.java
│   │   └── util/                                          # 工具类
│   │       ├── JwtUtil.java
│   │       └── PasswordUtil.java
│   ├── proto/
│   │   └── detection.proto                                # gRPC 协议定义
│   └── resources/
│       ├── application.yml                                # 应用配置
│       └── log4j2.xml                                     # 日志配置
└── test/                                                  # 测试代码
```

## 快速开始

### 环境要求

- Java 21 或更高版本
- Maven 3.6 或更高版本
- MySQL 8.0 或更高版本
- gRPC 检测服务（运行在 localhost:50051）

### 数据库配置

1. 创建 MySQL 数据库：
   ```sql
   CREATE DATABASE vehicle CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   ```

2. 导入数据库结构：
   ```bash
   mysql -u username -p vehicle < SQLdump.sql
   ```

3. 修改 `src/main/resources/application.yml` 中的数据库连接信息：
   ```yaml
   spring:
     datasource:
       url: jdbc:mysql://localhost:3306/vehicle?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
       username: your_username
       password: your_password
   ```

### 运行应用

1. 克隆项目：
   ```bash
   git clone git@github.com:Soulmate404/WisdomEye.git
   cd WisdomEye
   ```

2. 编译项目：
   ```bash
   mvn clean compile
   ```

3. 启动应用：
   ```bash
   mvn spring-boot:run
   ```

   或者使用 Maven Wrapper：
   ```bash
   ./mvnw spring-boot:run
   ```

4. 应用将在 `http://localhost:6677` 启动。

### API 接口

#### 用户相关

- `POST /user/register` - 用户注册
- `POST /user/login` - 用户登录

#### 检测相关

- `POST /detection/upload` - 上传图片进行缺陷检测
- `GET /detection/history` - 获取检测历史记录
- `GET /detection/result/{id}` - 获取指定检测结果

#### 数据管理

- `GET /data/list` - 获取数据列表
- `DELETE /data/{id}` - 删除指定数据

## 配置说明

### 应用配置

主要配置文件为 `src/main/resources/application.yml`，包含：

- 数据库连接配置
- 服务器端口配置（默认 6677）
- gRPC 客户端配置（连接到 localhost:50051）
- 文件上传大小限制（10MB）

### 日志配置

日志配置文件为 `src/main/resources/log4j2.xml`，支持自定义日志级别和输出格式。

## 开发指南

### 添加新的 API

1. 在相应的 Controller 类中添加新的接口方法
2. 在 Service 层实现业务逻辑
3. 如需数据库操作，在 Mapper 中添加相应的 SQL 映射
4. 更新协议文件（如涉及 gRPC 通信）

### gRPC 协议更新

1. 修改 `src/main/proto/detection.proto` 文件
2. 运行 Maven 编译生成新的 Java 类：
   ```bash
   mvn clean compile
   ```

## 许可证

本项目采用 MIT 许可证，详见 [LICENSE](LICENSE) 文件。

## 贡献指南

欢迎提交 Issue 和 Pull Request 来改进项目。

## 联系方式

如有问题或建议，请通过 GitHub Issues 联系。