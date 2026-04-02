# 第2章实验架构说明

## 模块边界规则
1. `announcement` 模块不得直接依赖 `request` 模块中的实现类。
2. `request` 模块不得直接依赖 `announcement` 模块中的实现类。
3. 真正需要跨模块复用的类型，应优先放入 `shared`；不能因为“可能以后会复用”就提前公共化。

## 当前阶段目录组织策略
当前工程采用“模块优先、层次次之”的组织方式。每个业务模块内部再按 `domain`、`application`、`interfaces`、`infrastructure` 分层。

## 申请域聚合判断
当前阶段以 `ServiceRequest` 作为申请域聚合根。`Attachment` 与 `ProcessRecord` 围绕申请聚合存在，状态推进由 `ServiceRequest` 在领域层触发与约束。

## 当前阶段状态约束
- 合法转换：`DRAFT -> SUBMITTED`
- 合法转换：`SUBMITTED -> PROCESSING`
- 合法转换：`PROCESSING -> RETURNED`
- 合法转换：`RETURNED -> SUBMITTED`
- 合法转换：`PROCESSING -> APPROVED`
- 非法转换：`APPROVED -> SUBMITTED`
- 非法转换：`DRAFT -> APPROVED`

