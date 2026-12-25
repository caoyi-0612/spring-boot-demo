# 商品／订单管理系统

## 技术栈
Java 17、Spring Boot 3、MyBatis、MySQL、Redis、PageHelper、SLF4J

## 功能模块与接口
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

### 订单
- GET /orders/list-with-goods 订单+商品+分类
- GET /orders/select-buyer-name 按买家名查
- POST /orders/create 创建订单（扣库存+生成订单）
- POST /orders/{id}/cancel 取消订单（回滚库存）
- GET /orders/list-by-status 按状态筛选

## 本地启动
1. MySQL 建库并执行建表 SQL（4 张表）
2. 启动 Redis（默认 6379）
3. 在本地配置 src/main/resources/application.properties
4. 运行 SpringBootDemo1Application（端口 8090）

## 主要技术点
- 统一返回 Result + 错误码枚举 + 全局异常处理
- @Valid 参数校验
- Controller / Service / Mapper 三层分层
- @Transactional 管理事务（创建订单、取消订单）
- 条件更新防止库存超卖
- AOP 日志切面（SLF4J）
- Redis 缓存（详情 + 搜索，TTL）
- MyBatis 多表联查、动态 SQL