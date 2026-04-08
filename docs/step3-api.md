# 实验3过程记录

## 1. 项目初始状态
- 当前分支：group30
- 项目：javaee-experiment-3
- 小组：group30
- 所选事项：教室借用申请

## 2. 资源路径设计
| 资源 | 路径 | 方法 |
|------|------|------|
| 公告列表 | /api/v1/announcements | GET |
| 公告详情 | /api/v1/announcements/{id} | GET |
| 创建申请 | /api/v1/requests | POST |
| 申请详情 | /api/v1/requests/{id} | GET |
| 处理申请 | /api/v1/requests/{id}/process-records | POST |

## 3. curl 验证结果

### 3.1 公告列表
- 命令：`curl -X GET "http://localhost:8080/api/v1/announcements"`
- 结果：返回200，包含2条公告数据 ✅

### 3.2 公告详情
- 命令：`curl -X GET "http://localhost:8080/api/v1/announcements/ann-001"`
- 结果：返回200，返回公告详情 ✅

### 3.3 创建申请
- 命令：`curl -X POST "http://localhost:8080/api/v1/requests" -H "Content-Type: application/json; charset=utf-8" -d '{"itemType":"ClassroomBorrow","content":"毕业答辩排练借用教室","borrowDate":"2026-04-20","timeSlot":"14:00-17:00","classroomType":"多媒体教室","purpose":"毕业答辩排练","expectedParticipants":25}'`
- 结果：返回200，status=DRAFT ✅

### 3.4 提交申请 (DRAFT → SUBMITTED)
- 命令：`curl -X POST "http://localhost:8080/api/v1/requests/req-67b62c64/process-records" -H "Content-Type: application/json; charset=utf-8" -d '{"action":"SUBMIT","comment":"学生提交申请"}'`
- 结果：返回200，status=SUBMITTED ✅

### 3.5 开始处理 (SUBMITTED → PROCESSING)
- 命令：`curl -X POST "http://localhost:8080/api/v1/requests/req-67b62c64/process-records" -H "Content-Type: application/json; charset=utf-8" -d '{"action":"START_PROCESSING","comment":"工作人员开始处理"}'`
- 结果：返回200，status=PROCESSING ✅

### 3.6 审核通过 (PROCESSING → APPROVED)
- 命令：`curl -X POST "http://localhost:8080/api/v1/requests/req-67b62c64/process-records" -H "Content-Type: application/json; charset=utf-8" -d '{"action":"APPROVE","comment":"审核通过"}'`
- 结果：返回200，status=APPROVED ✅

### 3.7 资源不存在 (404)
- 命令：`curl -X GET "http://localhost:8080/api/v1/announcements/not-exist"`
- 结果：返回 RESOURCE_NOT_FOUND ✅

### 3.8 非法状态转换 (409)
- 命令：`curl -X POST "http://localhost:8080/api/v1/requests/req-67b62c64/process-records" -H "Content-Type: application/json; charset=utf-8" -d '{"action":"SUBMIT","comment":"尝试再次提交"}'`
- 结果：返回 409 Conflict ✅

## 4. 问题与修正记录
| 问题 | 解决方案 |
|------|----------|
| MINGW64 中文编码问题 | 使用 PowerShell 或全英文测试 |
| 控制器放错目录 | 移动到 interfaces/rest/ 目录 |

## 5. 实验结论
实验三所有接口开发完成，curl验证全部通过。
