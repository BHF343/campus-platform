# 智慧校园服务平台后端

## 技术栈
- Spring Boot 3.3.2
- Spring Data JPA
- MySQL 8.0/9.5
- RESTful API

## 主要功能
- 公告管理（列表、详情）
- 申请管理（创建、查询、状态流转）
- 统一异常处理
- 统一响应格式 ApiResponse

## 运行要求
- JDK 21
- MySQL 8.0+

## 配置数据库
修改 `application.yml` 中的数据库连接信息

## 运行项目
```bash
mvn spring-boot:run
```

## API 测试示例
```bash
curl http://localhost:8080/api/v1/announcements
curl http://localhost:8080/api/v1/requests
```
