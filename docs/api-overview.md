# API 接口说明文档

## 公告接口
- GET /api/v1/announcements - 公告列表
- GET /api/v1/announcements/{id} - 公告详情

## 申请接口
- POST /api/v1/requests - 创建申请
- GET /api/v1/requests/{id} - 申请详情
- POST /api/v1/requests/{id}/process-records - 处理申请

## 错误码
- 404: RESOURCE_NOT_FOUND
- 409: BUSINESS_CONFLICT
