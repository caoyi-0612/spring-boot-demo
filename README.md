# 商品／订单管理系统

## 技术栈
Java 17、Spring Boot 3、MyBatis、MySQL、Redis、PageHelper、SLF4J

## 功能模块与接口
### AI
- GET /ai/chat?message=xxx 调用大模型并返回回答
- 配置项：ai.base-url / ai.model / ai.api-key（本地 application.properties，不提交）
- GET /goods/{id}/copy 利用ai根据商品信息生成营销文案并落库，后续复用

### 商品
- GET /goods/list 查询全部
- GET /goods/{id} 按 id 查（Redis 缓存）
- GET /goods/add 新增商品
- GET /goods/update 修改商品
- GET /goods/delete 删除商品
- GET /goods/page 分页查询
- GET /goods/list-with-category 商品+分类
- GET /goods/list-with-all 商品+分类+卖家
- GET /goods/by-category 按分类查询
- GET /goods/like 模糊搜索（Redis 缓存）
- GET /goods/deduct 扣库存

### 订单
- GET /orders/list-with-goods 订单+商品+分类
- GET /orders/select-buyer-name 按买家名查
- POST /orders/create 创建订单（扣库存+生成订单）
- POST /orders/{id}/cancel 取消订单（回滚库存）
- GET /orders/list-by-status 按状态筛选

## 本地启动
1. 环境准备：启动本地 MySQL 服务、Redis 服务（Redis 默认端口 6379）
2. 执行项目 sql 目录下的 init.sql 脚本，完成数据库和数据表初始化
3. 复制 src/main/resources/application.properties.example，重命名为 application.properties，填入你本地的数据库账号密码
   （注：本地真实配置文件已加入 .gitignore，不会提交到远程仓库）
4. 运行启动类 SpringBootDemo1Application，项目默认端口 8090

## 主要技术点
- 统一返回 Result + 错误码枚举 + 全局异常处理
- @Valid 参数校验
- Controller / Service / Mapper 三层分层
- @Transactional 管理事务（创建订单、取消订单）
- 条件更新防止库存超卖
- AOP 日志切面（SLF4J）
- Redis 缓存（详情 + 搜索，TTL）
- MyBatis 多表联查、动态 SQL