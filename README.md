# movable-finance-spring-cloud

一个围绕**动产融资**场景搭建的 Spring Cloud 示例项目。

## 模块结构

- `discovery-server`：Eureka 注册中心（`8761`）
- `movable-finance-service`：动产融资核心业务服务（`8081`）
- `api-gateway`：Spring Cloud Gateway 网关（`8080`）

## 核心业务能力（示例）

- 创建融资申请
- 录入动产质押物
- 审批融资申请（有质押物才允许审批）
- 查询融资申请详情 / 列表

## 关键 API

- `POST /api/v1/financing-applications`：创建申请
- `POST /api/v1/financing-applications/{applicationId}/collateral`：录入质押物
- `POST /api/v1/financing-applications/{applicationId}/review`：审批
- `GET /api/v1/financing-applications/{applicationId}`：详情
- `GET /api/v1/financing-applications`：列表

## 启动顺序

1. 启动 `discovery-server`
2. 启动 `movable-finance-service`
3. 启动 `api-gateway`

## 测试

```bash
mvn clean test
```
