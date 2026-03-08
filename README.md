# moana 大学讲坛票务系统

---

## ⚠️ 首次运行前必须配置

**本仓库不包含可用的数据库、Redis、邮件配置。** 运行前请按以下步骤配置：

1. 在 `src/main/resources/` 目录下，将以下示例文件**复制**为正式配置并**修改为你的实际值**：
   - `jdbc.properties.example` → `jdbc.properties`（数据库连接）
   - `redis.properties.example` → `redis.properties`（Redis 连接）
   - `email.properties.example` → `email.properties`（邮件 SMTP，可选）

2. 编辑各配置文件中的占位符（示例文件中为 `0.0.0.0`、`000000` 等，请替换为你的实际值）：
   - **jdbc.properties**：数据库地址、端口、用户名、密码
   - **redis.properties**：Redis 地址、端口（本机可用 `127.0.0.1`）
   - **email.properties**：SMTP 邮箱、授权码等（不需要邮件功能可设 `email.send.enable=false`）

3. **切勿将填有真实密码的配置文件提交到版本库。** 这些文件已加入 `.gitignore`。

> **发布者说明**：若此前已将 `jdbc.properties`、`redis.properties`、`email.properties` 提交到版本库，发布前请执行 `git rm --cached src/main/resources/jdbc.properties src/main/resources/redis.properties src/main/resources/email.properties` 以停止跟踪，避免敏感信息被推送。

---

## 功能描述

1. 讲坛列表与余票实时刷新（默认每3秒）
2. 辅导员/学生注册登录（学生可填写联系邮箱用于通知）
3. 辅导员发布/编辑讲坛并指定开始抢票时间
4. 抢票开始前5分钟给所有学生发送邮件提醒
5. 抢票期间使用 Redis 原子扣减库存，支持高并发
6. 学生可打卡、提交读后感，辅导员可评分并计算学分

## 实现技术

- 前端：JSP、JavaScript、jQuery、CSS
- 后端：Spring MVC、Redis、DataNucleus JDO、Spring Mail
- 数据库：MariaDB / MySQL

---

## 本地部署步骤

### 环境要求

- JDK 8+
- Maven 3.x 或 IntelliJ IDEA
- MySQL 5.7+ 或 MariaDB
- Redis
- Tomcat 7/8（或使用 Maven 内嵌 Tomcat）

### 一、数据库准备

#### 方式 A：MySQL/MariaDB 在 Docker 中（推荐）

1. 启动 MySQL 容器（若已有）：
   ```bash
   docker ps  # 确认 mysql-server 容器在运行
   ```

2. 进入 MySQL 创建数据库和用户：
   ```bash
   docker exec -it mysql-server mysql -u root -p
   ```
   ```sql
   CREATE DATABASE IF NOT EXISTS moana CHARACTER SET utf8mb4;
   CREATE USER 'moana'@'%' IDENTIFIED BY '000000';
   GRANT ALL PRIVILEGES ON moana.* TO 'moana'@'%';
   FLUSH PRIVILEGES;
   EXIT;
   ```

3. 导入表结构（请将 `000000` 替换为你创建的数据库用户密码）：
   ```bash
   docker exec -i mysql-server mysql -u moana -p000000 moana < db/moana.sql
   ```

#### 方式 B：MySQL/MariaDB 本地安装

1. 启动 MySQL 服务
2. 登录后执行上述 SQL 创建数据库和用户
3. 执行 `mysql -u moana -p<你的密码> moana < db/moana.sql` 导入表结构

### 二、Redis 准备

- 若在 Docker：`docker start redis-server`
- 若本地安装：启动 Redis 服务，确保默认端口可用

### 三、修改配置文件

复制示例配置并填写实际值（详见上方「首次运行前必须配置」）：

```bash
cd src/main/resources
cp jdbc.properties.example jdbc.properties
cp redis.properties.example redis.properties
cp email.properties.example email.properties
# 然后编辑 jdbc.properties、redis.properties、email.properties
```

- 本机直连：数据库/Redis 的 host 填 `127.0.0.1`
- 远程/虚拟机/Docker：填对应地址

### 四、启动项目

#### 方式 A：Maven 命令行

```bash
cd 项目根目录
mvn clean package
mvn tomcat7:run
```

> **若使用 JDK 17 及以上**，`tomcat7:run` 可能报 `addServlet` 错误。可改用 Jetty：
> ```bash
> mvn jetty:run
> ```

#### 方式 B：IntelliJ IDEA

1. File → Open → 选择项目根目录
2. 等待 Maven 依赖加载完成
3. Run → Edit Configurations → + → Tomcat Server → Local
4. 配置 Tomcat 安装路径
5. Deployment → + → Artifact → 选择 `moana:war exploded`
6. Application context 设为 `/moana`
7. 运行 Tomcat

### 五、访问系统

浏览器打开：`http://localhost:8080/moana/index.jsp`（端口以实际运行为准）

---

## 云端部署步骤

### 适用场景

将项目部署到阿里云、腾讯云、华为云等云服务器，供外网访问。

### 一、云服务器准备

1. 购买一台云服务器（如 1 核 2G，Linux 系统）
2. 安全组放行：22（SSH）、80（HTTP）、8080（应用）、数据库端口（仅内网）、Redis 端口（仅内网）
3. 安装 JDK 8、Maven、Tomcat（或使用内嵌 Tomcat）

### 二、数据库与 Redis

#### 方式 A：使用云数据库

- 购买云 MySQL、云 Redis
- 记录：内网地址、端口、用户名、密码
- 在云控制台创建 `moana` 数据库，导入 `db/moana.sql`

#### 方式 B：在云服务器上自建

```bash
# 安装 MySQL/MariaDB、Redis（或使用 Docker）
# 创建 moana 用户和数据库，导入 moana.sql
# 配置 MySQL 允许远程连接（bind-address=0.0.0.0），并做好安全策略
```

### 三、修改配置文件

从 `src/main/resources/` 中的 `.example` 文件复制为正式配置，并填入云环境的连接信息：

- **jdbc.properties**：云数据库内网地址、用户名、密码
- **redis.properties**：云 Redis 内网地址
- **email.properties**：真实 SMTP 信息（可选，用于抢票提醒邮件）

### 四、打包与上传

```bash
mvn clean package
```

将生成的 `target/moana.war` 上传到云服务器。

### 五、在云服务器上部署

```bash
# 将 moana.war 放到 Tomcat 的 webapps 目录
cp moana.war /path/to/tomcat/webapps/

# 启动 Tomcat
/path/to/tomcat/bin/startup.sh
```

或使用 `java -jar` 等方式运行（需额外配置）。

### 六、访问与域名（可选）

- 直接访问：`http://<公网IP>:8080/moana/index.jsp`
- 使用 Nginx 反向代理到 80 端口，配置域名和 HTTPS

### 七、注意事项

- 数据库、Redis 建议使用内网地址，不要暴露到公网
- 生产环境请使用强密码，切勿使用示例中的占位符
- 邮件功能需配置正确的 SMTP 及授权码
- 建议配置 JVM 参数、日志路径等以适配生产环境
