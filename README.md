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
    <version>0.0.4</version>
</dependency>
```

## 使用

```java
// 根包：io.github.acnxo.sdk.ylmf.open
import io.github.acnxo.sdk.ylmf.open.YlmfOpenClient;

System.out.println(YlmfOpenClient.VERSION);
```

## 构建与测试

```bash
mvn compile                    # 编译
mvn test                       # 运行单元测试
mvn spotbugs:check             # 静态代码分析
mvn package -DskipTests        # 打包（含 sources / javadoc）
mvn deploy -P github-packages  # 发布到 GitHub Packages
```

单元测试覆盖序列化契约、上传门面与版本常量，不发起真实 HTTP 请求，可在无网络环境下执行。

## CI

| 工作流 | 触发 | 内容 |
| --- | --- | --- |
| `CICD` | push / PR 到 `main`、`dev`、`dependa` | 编译（JDK 21 / 25）、单元测试、SpotBugs、打包 |
| `PublishGitHubPackages` | 推送 `v*` tag / 手动 | 发布 jar / sources / javadoc |
| `AutoTagRelease` | 发版 PR（`Release:V<版本号>`）合并到 `main` | 校验版本后自动打 tag，并触发发布 |
| `AutoMergeDependencyUpgradeSuccessPR` | 依赖升级 PR / 定时 | 自动合并依赖升级 PR 到 `dependa` |
| `EnsureDependaBranch` | 每日定时 / 手动 | `dependa` 不存在时基于 `dev` 创建 |

## 发布到 GitHub Packages

本仓库通过 `PublishGitHubPackages` 工作流将构建产物（jar / sources / javadoc）发布到
GitHub Packages 的 Maven Registry：

| 触发方式 | 行为 |
| --- | --- |
| 推送 `v*` 标签（如 `v0.0.4`） | 以标签版本（`0.0.4`）发布正式版 |
| 发版 PR `Release:V<版本号>` 合并到 `main` | `AutoTagRelease` 自动打 tag 并触发发布 |
| 手动运行 `PublishGitHubPackages` | 可指定版本；勾选 SNAPSHOT 则发布 `x.y.z-SNAPSHOT` |

发布地址：`https://maven.pkg.github.com/acnxo/sdk-ylmf-open`

> 发版流程（版本号与 tag 的对应关系、分支约定）见 [AGENTS.md](AGENTS.md)。

### 作为使用者拉取

GitHub Packages 的 Maven 仓库即使包是公开的，拉取也需要携带 GitHub 凭据
（Personal Access Token，至少具备 `read:packages` 权限）。

在 `pom.xml` 中声明仓库：

```xml
<repositories>
    <repository>
        <id>github</id>
        <name>GitHub Packages</name>
        <url>https://maven.pkg.github.com/acnxo/sdk-ylmf-open</url>
    </repository>
</repositories>
```

在 `~/.m2/settings.xml` 中配置凭据（`id` 必须与上面的 `<repository>` 一致）：

```xml
<servers>
    <server>
        <id>github</id>
        <username>你的 GitHub 用户名</username>
        <password>你的 GitHub Token（需 read:packages 权限）</password>
    </server>
</servers>
```

依赖坐标与上文相同。

> 不配置凭据时会返回 401，这是 GitHub Packages 的鉴权要求，而非包未发布。

### 本地手动发布

```bash
mvn deploy -P github-packages
```

凭据同样来自 `~/.m2/settings.xml` 中 `id=github` 的 server 配置。

## 文档

- 项目文档：[Docs/README.md](Docs/README.md)
- SDK 接口文档：[Docs/SDK/OssYlmf](Docs/SDK/OssYlmf)
- 115网盘开放平台 OpenAPI 文档（官方）：https://open.115.com/developer-doc
- 115网盘开放平台 OpenAPI 文档（语雀，旧版备份）：https://www.yuque.com/115yun/open

## 许可证

本项目基于 [GNU General Public License v3.0](LICENSE) 发布。
