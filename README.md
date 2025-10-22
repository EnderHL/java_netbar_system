# 网吧管理系统

## 项目简介
这是一个基于JavaEE和Vue.js开发的现代化网吧管理系统，提供用户管理、电脑管理、分区管理和预订管理等功能，帮助网吧实现信息化管理，提高运营效率。

## 技术栈

### 后端技术
- JavaEE
- Spring Boot
- MyBatis
- MySQL

### 前端技术
- Vue.js 3
- Vue Router
- Element Plus
- Axios
- ECharts (数据可视化)
- Vite (构建工具)

## 功能模块

### 用户模块
- 用户注册、登录
- 用户信息管理
- 余额充值

### 电脑模块
- 电脑信息管理
- 电脑状态监控
- 分区管理

### 预订模块
- 电脑预订
- 预订管理
- 预订状态更新

### 管理员模块
- 用户管理
- 电脑管理
- 分区管理
- 预订管理
- 数据统计与分析

## 项目结构

### 后端结构
```
src/main/java/com/example/netbar/
├── controller/     # 控制器层
├── service/        # 服务层接口
├── service/impl/   # 服务层实现
├── mapper/         # MyBatis映射器
├── entity/         # 实体类
├── dto/            # 数据传输对象
├── config/         # 配置类
└── util/           # 工具类
```

### 前端结构
```
src/main/resources/static/
├── src/                   # 源代码目录
│   ├── assets/            # 静态资源
│   ├── components/        # 公共组件
│   ├── router/            # 路由配置
│   ├── views/             # 页面组件
│   │   └── admin/         # 管理员页面
│   ├── App.vue            # 根组件
│   └── main.js            # 入口文件
├── index.html             # HTML入口
├── package.json           # 项目配置
└── vite.config.js         # Vite配置
```

## 快速开始

### 环境要求
- JDK 1.8+ 或 JDK 11+
- Node.js 14+ 和 npm 6+
- MySQL 5.7+ 或 8.0+

### 后端部署
1. 克隆项目代码
2. 配置数据库连接信息（修改application.properties或application.yml）
3. 构建项目：`mvn clean package`
4. 运行项目：`java -jar target/netbar-system.jar`

### 前端部署
1. 进入前端目录：`cd src/main/resources/static`
2. 安装依赖：`npm install`
3. 开发模式：`npm run dev`
4. 构建生产版本：`npm run build`

## 系统功能说明

### 用户端功能
- **登录/注册**：用户可以通过注册账号或登录已有账号使用系统
- **首页**：查看分区和热门电脑信息
- **电脑预订**：选择分区、时间和电脑进行预订
- **我的预订**：查看和管理个人预订记录

### 管理端功能
- **仪表盘**：查看系统统计数据和趋势图表
- **用户管理**：添加、编辑、禁用用户，以及用户余额充值
- **电脑管理**：添加、编辑电脑，设置电脑状态
- **分区管理**：添加、编辑、删除分区
- **预订管理**：查看所有预订记录，更新预订状态

## 接口说明
系统提供RESTful API接口，主要包括：

### 用户接口
- POST /api/auth/login - 用户登录
- POST /api/auth/register - 用户注册
- GET /api/users/current - 获取当前用户信息
- PUT /api/users/profile - 更新用户资料
- PUT /api/users/password - 修改密码

### 分区接口
- GET /api/zones - 获取所有分区
- GET /api/zones/{id} - 获取单个分区

### 电脑接口
- GET /api/computers - 获取所有电脑
- GET /api/computers/available - 获取可用电脑
- GET /api/computers/zone/{zoneId} - 按分区获取电脑

### 预订接口
- GET /api/reservations - 获取用户预订
- POST /api/reservations - 创建预订
- POST /api/reservations/{id}/cancel - 取消预订
- POST /api/reservations/check - 检查电脑可用性

### 管理员接口
- POST /api/admin/login - 管理员登录
- GET /api/admin/dashboard/stats - 获取仪表盘统计数据
- GET /api/admin/users - 获取用户列表
- GET /api/admin/computers - 获取电脑列表
- GET /api/admin/zones - 获取分区列表
- GET /api/admin/reservations - 获取所有预订

## 注意事项
1. 确保数据库连接正确配置
2. 首次运行时可能需要创建数据库表（如果使用了自动建表功能）
3. 开发环境下前端通过代理访问后端API，确保代理配置正确
4. 生产环境中需要调整相关配置以确保系统安全和性能

## License
[MIT](LICENSE)