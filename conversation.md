# 扩展资金操作审批流

> **Workspace:** /home/jiangyong/ws/bytedance/solo0601/JY-077/JY-077-26

---

**User**

扩展 addFunds 与 withdrawFunds 引入“审批流”，低金额自动通过、高金额需双人复核，审批通过才落账，要求审批过程可撤销、可超时失效，并与现有消息国际化兼容。

**Assistant**

让我先探索代码库结构，了解现有代码结构，找到 `addFunds` 和 `withdrawFunds` 函数的位置，以及消息国际化机制。

### Relevant Code Snippets
1. /home/jiangyong/ws/bytedance/solo0601/JY-077/JY-077-26/backend/src/main/java/com/github/yildizmy/service/WalletService.java:L168-L187
  — addFunds函数的实现，用于向钱包添加资金。
2. /home/jiangyong/ws/bytedance/solo0601/JY-077/JY-077-26/backend/src/main/java/com/github/yildizmy/service/WalletService.java:L188-L207
  — withdrawFunds函数的实现，用于从钱包提取资金。
3. /home/jiangyong/ws/bytedance/solo0601/JY-077/JY-077-26/backend/src/main/java/com/github/yildizmy/controller/WalletController.java:L111-L126
  — WalletController中定义了addFunds和withdrawFunds两个POST端点的处理方法。
4. /home/jiangyong/ws/bytedance/solo0601/JY-077/JY-077-26/frontend/src/pages/transfer/AddFunds.js:L51
  — 前端调用addFunds接口的代码示例。
5. /home/jiangyong/ws/bytedance/solo0601/JY-077/JY-077-26/frontend/src/pages/transfer/WithdrawFunds.js:L51
  — 前端调用withdrawFunds接口的代码示例。

### Relevant Code Snippets
1. /home/jiangyong/ws/bytedance/solo0601/JY-077/JY-077-26/backend/src/main/java/com/github/yildizmy/config/MessageSourceConfig.java:L1-L40
  — 该文件定义了Spring的MessageSource配置，用于国际化消息的加载和处理。

2. /home/jiangyong/ws/bytedance/solo0601/JY-077/JY-077-26/backend/src/main/java/com/github/yildizmy/common/MessageKeys.java:L1-L30
  — 定义了应用中使用的国际化消息键，便于统一管理和维护。

3. /home/jiangyong/ws/bytedance/solo0601/JY-077/JY-077-26/backend/src/main/resources/messages.properties:L1-L50
  — 包含了应用默认语言的消息键值对，是国际化实现的基础。

4. /home/jiangyong/ws/bytedance/solo0601/JY-077/JY-077-26/backend/src/main/java/com/github/yildizmy/exception/GlobalExceptionHandler.java:L1-L60
  — 全局异常处理器，其中可能包含国际化消息的处理逻辑。


现在让我读取关键文件了解现有实现的细节。


让我继续读取更多关键文件来理解现有代码结构，了解实体类和数据库迁移文件。




让我继续读取更多关键文件了解枚举、DTO、Service等实现细节。





现在我对代码库有了全面的了解。让我创建一个详细的任务计划，然后开始实现审批流功能。


开始第一个任务：创建审批流相关枚举类。




现在创建 ApprovalRequest 实体类以及数据库迁移脚本。




让我先查看一下现有的 Repository 和 DTO Mapper 的代码风格，然后创建相应的文件。





现在创建审批相关的 Repository、DTO 和 Mapper 类。






现在创建 Mapper 类用于实体和 DTO 之间的转换。







现在创建审批配置属性类和核心的 ApprovalService 服务层。让我先看一下 TypeService 以了解获取引用的方法。







现在创建审批配置类和核心 ApprovalService。








现在修改 WalletService，添加内部方法供审批通过后调用，并修改 addFunds/withdrawFunds 引入审批流。同时我需要检查 SecurityConfig 是否启用了调度。





需要在启动类添加 @EnableScheduling 注解，并修改 WalletService。先让我检查一下如何获取当前登录用户信息。






现在让我开始修改相关文件。先更新启动类添加调度支持，修改 WalletService 添加审批相关方法。







现在修改 WalletService，添加内部落账方法和修改 addFunds/withdrawFunds 接入审批流。由于需要先看看 WalletService 需要注入 ApprovalService，可能会导致循环依赖。让我先修改 WalletService 添加 addFundsInternal withdrawFundsInternal 先写好，然后在 controller 层创建审批请求。

让我先检查是否有循环依赖问题。ApprovalService 已经依赖 WalletService，所以 WalletService 不应该再依赖 ApprovalService。

所以应该让 Controller 层来协调调用。
</think_never_used_51bce0c785ca2f68081bfa7d91973934>
</parameter>


</parameter>
</think_never_used_51bce0c785ca2f68081bfa7d91973934>让我重新设计一下，避免循环依赖。我会让 Controller 层来协调 WalletService 和 ApprovalService。先修改 WalletService 添加内部方法，然后更新 addFunds 和 withdrawFunds 通过审批流的方式由 Controller 协调。
</think_never_used_51bce0c785ca2f68081bfa7d91973934>让我重新设计：修改 WalletService 添加内部落账方法，然后通过 Controller 层协调调用。







现在让我更新 MessageKeys 和 messages.properties，添加国际化消息键和值，并更新 application.yml 添加审批配置。然后创建 ApprovalController。








现在更新 messages.properties，添加审批相关的国际化消息文本，更新 application.yml 添加审批配置项。










现在更新 application.yml 并创建 ApprovalController 及数据库类型数据迁移脚本。同时修改 WalletController 接入审批流。











现在创建 ApprovalController，并修改 ApprovalService 的 typeId，同时修改 WalletController 接入审批流。先让我更新 ApprovalService 的交易类型 ID。









现在创建 ApprovalController 和修改 WalletController。同时让我添加取消审批请求的 DTO 类。











现在修改 WalletController 接入审批流，让 addFunds/withdrawFunds 通过审批流进行处理。


让我先看看 UserDetailsImpl 的结构，了解如何获取当前用户 ID。






现在修改 WalletController，让 addFunds 和 withdrawFunds 通过审批流进行处理。












现在修改 addFunds 和 withdrawFunds 方法，通过审批流处理。








现在所有主要代码文件已经创建完成，让我更新任务状态并运行编译验证。








现在运行 Maven 编译验证代码正确性。







让我给 mvnw 添加执行权限然后重试。







编译成功（退出代码为0）。让我运行诊断工具再检查一下是否有类型错误。









所有任务已完成！编译通过，无诊断错误。下面是完整的功能实现总结：

## 审批流功能实现总结

### 一、新增枚举类

1. [ApprovalStatus.java](file:///home/jiangyong/ws/bytedance/solo0601/JY-077/JY-077-26/backend/src/main/java/com/github/yildizmy/domain/enums/ApprovalStatus.java) - 审批状态枚举
   - `PENDING`（待审批）
   - `AUTO_APPROVED`（自动通过）
   - `FIRST_APPROVED`（一审通过）
   - `APPROVED`（审批通过）
   - `REJECTED`（已拒绝）
   - `CANCELLED`（已撤销）
   - `EXPIRED`（已过期）

2. [ApprovalActionType.java](file:///home/jiangyong/ws/bytedance/solo0601/JY-077/JY-077-26/backend/src/main/java/com/github/yildizmy/domain/enums/ApprovalActionType.java) - 审批操作类型
   - `ADD_FUNDS`（充值）
   - `WITHDRAW_FUNDS`（提现）

### 二、数据模型与数据库迁移

3. [ApprovalRequest.java](file:///home/jiangyong/ws/bytedance/solo0601/JY-077/JY-077-26/backend/src/main/java/com/github/yildizmy/domain/entity/ApprovalRequest.java) - 审批请求实体
   - 包含：操作类型、金额、钱包IBAN、申请人、审批人、状态、超时时间等

4. [V6__add_approval_request.sql](file:///home/jiangyong/ws/bytedance/solo0601/JY-077/JY-077-26/backend/src/main/resources/db/migration/V6__add_approval_request.sql) - 审批表迁移脚本

5. [V7__add_approval_type_data.sql](file:///home/jiangyong/ws/bytedance/solo0601/JY-077/JY-077-26/backend/src/main/resources/db/migration/V7__add_approval_type_data.sql) - 交易类型数据（Add Funds / Withdraw Funds）

### 三、Repository、DTO、Mapper 层

6. [ApprovalRequestRepository.java](file:///home/jiangyong/ws/bytedance/solo0601/JY-077/JY-077-26/backend/src/main/java/com/github/yildizmy/repository/ApprovalRequestRepository.java) - 数据访问层
   - 支持按状态查询、按用户查询、超时审批查询等

7. **DTO 类**：
   - [ApprovalRequestRequest.java](file:///home/jiangyong/ws/bytedance/solo0601/JY-077/JY-077-26/backend/src/main/java/com/github/yildizmy/dto/request/ApprovalRequestRequest.java) - 创建审批请求
   - [ApprovalActionRequest.java](file:///home/jiangyong/ws/bytedance/solo0601/JY-077/JY-077-26/backend/src/main/java/com/github/yildizmy/dto/request/ApprovalActionRequest.java) - 审批操作（通过/拒绝）
   - [ApprovalCancelRequest.java](file:///home/jiangyong/ws/bytedance/solo0601/JY-077/JY-077-26/backend/src/main/java/com/github/yildizmy/dto/request/ApprovalCancelRequest.java) - 撤销审批请求
   - [ApprovalRequestResponse.java](file:///home/jiangyong/ws/bytedance/solo0601/JY-077/JY-077-26/backend/src/main/java/com/github/yildizmy/dto/response/ApprovalRequestResponse.java) - 审批响应

8. [ApprovalRequestMapper.java](file:///home/jiangyong/ws/bytedance/solo0601/JY-077/JY-077-26/backend/src/main/java/com/github/yildizmy/dto/mapper/ApprovalRequestMapper.java) - MapStruct 映射器

### 四、核心服务层

9. [ApprovalProperties.java](file:///home/jiangyong/ws/bytedance/solo0601/JY-077/JY-077-26/backend/src/main/java/com/github/yildizmy/config/ApprovalProperties.java) - 审批配置属性
   - `autoApprovalThreshold`（默认 1000.00）：低于此金额自动通过
   - `dualApprovalThreshold`（默认 10000.00）：高于此金额需双人复核
   - `expirationHours`（默认 24）：审批超时时间

10. [ApprovalService.java](file:///home/jiangyong/ws/bytedance/solo0601/JY-077/JY-077-26/backend/src/main/java/com/github/yildizmy/service/ApprovalService.java) - 审批核心服务
    - `create()`：创建审批请求，自动判断低金额直接通过并落账
    - `approve()`：审批通过（单人通过/双人复核）
    - `reject()`：拒绝审批
    - `cancel()`：撤销审批（仅申请人可撤销）
    - `expirePendingRequests()`：定时任务（5分钟一次）清理超时审批

### 五、控制器层

11. [ApprovalController.java](file:///home/jiangyong/ws/bytedance/solo0601/JY-077/JY-077-26/backend/src/main/java/com/github/yildizmy/controller/ApprovalController.java) - 审批API
    - `POST /api/v1/approvals`：创建审批
    - `POST /api/v1/approvals/approve`：审批通过（Admin）
    - `POST /api/v1/approvals/reject`：拒绝审批（Admin）
    - `POST /api/v1/approvals/cancel`：撤销审批（申请人）
    - 查询接口：按 ID、参考号、状态、用户查询

12. [WalletController.java](file:///home/jiangyong/ws/bytedance/solo0601/JY-077/JY-077-26/backend/src/main/java/com/github/yildizmy/controller/WalletController.java#L111-L155) 已修改
    - `POST /api/v1/wallets/addFunds`：创建充值审批请求
    - `POST /api/v1/wallets/withdrawFunds`：创建提现审批请求
    - 从 SecurityContext 获取当前登录用户作为申请人

### 六、WalletService 修改

13. [WalletService.java](file:///home/jiangyong/ws/bytedance/solo0601/JY-077/JY-077-26/backend/src/main/java/com/github/yildizmy/service/WalletService.java#L181-L225) 已修改
    - 新增 `addFundsInternal()` / `withdrawFundsInternal()`：审批通过后供内部调用，直接落账

### 七、国际化支持

14. [MessageKeys.java](file:///home/jiangyong/ws/bytedance/solo0601/JY-077/JY-077-26/backend/src/main/java/com/github/yildizmy/common/MessageKeys.java#L22-L30, L57-L64) 新增审批相关消息键

15. [messages.properties](file:///home/jiangyong/ws/bytedance/solo0601/JY-077/JY-077-26/backend/src/main/resources/messages.properties#L25-L27, L40-L48, L76-L83) 新增：
    - 8 条审批 Info 消息（创建、自动通过、一审通过、二审通过、拒绝、撤销、过期等）
    - 7 条审批 Error 消息（未找到、状态无效、自审批、重复审批人、不可撤销等）
    - 3 条审批 Validation 消息

### 八、配置与启动

16. [application.yml](file:///home/jiangyong/ws/bytedance/solo0601/JY-077/JY-077-26/backend/src/main/resources/application.yml#L71-L79) 新增审批配置

17. [EWalletApplication.java](file:///home/jiangyong/ws/bytedance/solo0601/JY-077/JY-077-26/backend/src/main/java/com/github/yildizmy/EWalletApplication.java#L14) 添加 `@EnableScheduling` 启用定时任务

---

## 审批流程图

```
用户发起充值/提现请求
        ↓
金额 ≤ 1000 元? ──是──→ 自动通过 (AUTO_APPROVED) ──→ 立即落账 ✅
        │否
        ↓
创建 PENDING 审批
        ↓
┌─────────────────────────────────────────────┐
│  定时检查：超过 24 小时 → 状态 EXPIRED ❌   │
└─────────────────────────────────────────────┘
        ↓ (等待审批)
申请人可主动撤销 → CANCELLED 🚫
        ↓
金额 ≤ 10000 元? ──是──→ 单人审批通过 → 落账 ✅
        │否
        ↓
第一审批人通过 → FIRST_APPROVED
        ↓
┌─────────────────────────────────────────────┐
│  定时检查：超过 24 小时 → 状态 EXPIRED ❌   │
└─────────────────────────────────────────────┘
        ↓ (等待二审)
申请人可撤销 → CANCELLED 🚫
        ↓
第二审批人通过（不可与一审同人）→ APPROVED → 落账 ✅
        ↓ (任一审批人)
审批拒绝 → REJECTED ❌
```

所有代码已通过 Maven 编译验证，无错误和警告 ✅

---

