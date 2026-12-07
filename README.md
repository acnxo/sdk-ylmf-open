# sdk-ylmf-open

115网盘开放平台 OpenAPI 软件开发工具包。

## 技术栈

- Java 21
- Maven（groupId: `io.github.acnxo` / artifactId: `sdk-ylmf-open`）
- JUnit 6（junit-jupiter）
- Jackson 3（`tools.jackson.core:jackson-databind`）+ Jackson 2 注解（DTO 映射）
- Lombok（DTO / 请求响应对象样板代码）
- 基础工具库：[autil-core](https://github.com/ACANX/AUtil)（`com.acanx.util:autil-core:1.3.1`）、`json-core` / `json-jackson`（`com.acanx.util:json-*:1.3.1`）

## 功能模块

根包：`io.github.acnxo.sdk.ylmf.open`

| 包 | 职责 |
|----|------|
| `c` | 常量与 API 端点（`YlmfConst`、`YlmfEndpoint`） |
| `common` | OSS 回调解析（`CallbackResolver`） |
| `context` | 客户端配置与上传会话上下文 |
| `dto` | 数据传输对象（`OSSClientCredential`、`PendingFileMeta` 等） |
| `exception` | 异常与错误码（`YlmfClientException`、`YlmfErrorCode`） |
| `model` | 响应模型（`ProApiResponse`、`PassportApiResponse`、`YlmfToken` 等） |
| `rio` | 各接口的请求 / 响应对象（`*Ri` / `*Ro`） |
| `service.impl` | REST 服务实现（认证、文件、上传、用户） |
| `upload` | OSS 上传门面与上传进度回调 |
| `util` | HTTP 调用、JSON 序列化、OSS V4 签名、文件工具 |

## Maven 依赖

```xml
<dependency>
    <groupId>io.github.acnxo</groupId>
    <artifactId>sdk-ylmf-open</artifactId>
    <version>0.0.1</version>
</dependency>
```

## 使用

```java
// 根包：io.github.acnxo.sdk.ylmf.open
import io.github.acnxo.sdk.ylmf.open.YlmfOpenClient;

System.out.println(YlmfOpenClient.VERSION);
```

## 文档

- 项目文档：[Docs/README.md](Docs/README.md)
- SDK 接口文档：[Docs/SDK/OssYlmf](Docs/SDK/OssYlmf)
- 115网盘开放平台 OpenAPI 文档：https://www.yuque.com/115yun/open

## 许可证

本项目基于 [GNU General Public License v3.0](LICENSE) 发布。
