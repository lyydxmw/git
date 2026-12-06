# Task API — 第 2 周脚手架

Spring Boot 3 个人脚手架：统一响应、全局异常、参数校验、OpenAPI 接口文档和基础测试。

## 技术栈

- Java 17 + Spring Boot 3.3
- spring-boot-starter-validation（Bean Validation）
- springdoc-openapi 2.6（Swagger UI）
- spring-boot-starter-test（JUnit 5 + MockMvc）

## 启动

```bash
mvn spring-boot:run
```

## 接口文档

启动后访问：http://localhost:8080/swagger-ui.html

## 接口示例

所有接口统一返回 `ApiResponse` 结构：`{"code": 0, "message": "success", "data": ...}`

```bash
# 新增
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{"title":"学习异常处理","description":"P46-P47"}'

# 查询单个
curl http://localhost:8080/api/tasks/1

# 列表
curl http://localhost:8080/api/tasks

# 修改
curl -X PUT http://localhost:8080/api/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{"title":"新标题","done":true}'

# 删除
curl -X DELETE http://localhost:8080/api/tasks/1
```

## 项目结构

```
src/main/java/com/example/taskapi/
├── TaskApiApplication.java        # 启动类
├── common/                        # 脚手架通用层（第 2 周任务 1）
│   ├── ApiResponse.java           # 统一响应结构
│   ├── BusinessException.java     # 业务异常
│   └── GlobalExceptionHandler.java# 全局异常处理 @RestControllerAdvice
├── config/
│   └── OpenApiConfig.java         # OpenAPI 配置（第 2 周任务 2）
└── task/
    ├── Task.java                  # 任务实体（内存版）
    ├── TaskRequest.java           # 请求 DTO，含 Bean Validation 校验
    ├── TaskService.java           # 业务逻辑层
    └── TaskController.java        # REST 接口，含 OpenAPI 注解

src/test/java/com/example/taskapi/task/
└── TaskControllerTest.java        # MockMvc 测试（第 2 周任务 3，共 7 个）
```

## 测试

```bash
mvn test
```

测试覆盖三类场景：正常请求（4 个）、参数错误（2 个）、数据不存在（1 个）。
