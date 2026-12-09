# AGENTS.md · sdk-ylmf-open 分支、开发与发版规范

> 本文件是本仓库**流程规范的唯一来源**，约束所有贡献者与 AI 编程代理（Agent）的操作方式。
> 它只补充本仓库特有的分支、开发与发版流程；通用行为准则（语言、编码、权限边界、禁止行为）
> 以上层 `AGENTS.md` 为准，本文件不重复、也不覆盖。
>
> 最后更新：2026-12-09

---

## 一、总则

1. **`main` 是生产分支，任何代码都不得直接提交到 `main`**。`main` 只接受「发版 PR」。
2. 一切变更遵循同一条主干路径：

```
临时工作分支 ──PR──> dev ──发版 PR──> main ──tag──> 发布 Maven 包
                        ^
                        │
                   dependa（依赖升级）
```

3. 发布以**版本号**为唯一标识，`pom.xml` 版本、Git tag、Maven 包版本三者必须**完全一致**。
4. **发版 PR（`dev` → `main`）的合并必须由人工确认**，Agent 不得自行合并（详见 4.3）。
5. 打 tag 与发布由 `AutoTagRelease` 工作流在发版 PR 合并后**自动完成**（详见 4.4）。

---

## 二、分支模型

| 分支 | 角色 | 谁能写入 | 生命周期 |
| --- | --- | --- | --- |
| `main` | 生产分支，对外发布源 | 仅「发版 PR」可合入 | 长期 |
| `dev` | 集成分支，日常开发的汇合点 | 特性/修复/文档 PR、发版后回合并 | 长期 |
| `dependa` | 依赖升级专用分支 | 仅依赖升级 PR（GitHub Actions / Dependabot） | 长期 |
| `feat/*`、`fix/*`、`docs/*`、`refactor/*`、`chore/*`、`ci/*` | 临时工作分支 | 发起人 | 合并后立即删除 |

### 2.1 `main` 分支约束

- **禁止**直接 `git push` 到 `main`，**禁止**直接向 `main` 提合并请求（除发版 PR 外）。
- `dev → main` 的发版 PR **只能由人工确认合并**；Agent 不得自行合并，未经逐次授权也不得代人工确认。
- **禁止**在 `main` 上直接改代码、改配置、改文档。
- 发现 `main` 有问题时，正确做法是回到 `dev` 修复，再走一次发版流程。
- 建议在 GitHub 仓库设置中为 `main` 开启分支保护（Require PR + Require status checks），以机器手段兜底。

### 2.2 `dev` 分支约束

- 所有新特性、Bug 修复、重构、文档变更**先递交到 `dev`**。
- 变更应以 PR 形式进入 `dev`，且 CI 全部通过后方可合并。
- 合并后删除对应的临时工作分支，保持分支列表干净。
- `dev` 不直接产出发布物，也不允许打 tag。

### 2.3 `dependa` 分支约束

- `dependa` **只用于依赖升级**，不接收功能代码。
- GitHub Actions 的依赖升级 PR（Dependabot / `versions:use-latest-versions`）统一以 `dependa` 为目标分支。
- `dependa` 上的变更**不会自动流向 `dev`**，需要人工或 Agent 定期发起
  `dependa → dev` 的 PR，确认 CI 通过后合并。
- 合并 `dependa → dev` 时，若与本仓库已发布的版本范围冲突，需先解决版本约束再合并。

---

## 三、日常开发流程

### 3.1 步骤

1. **同步基线与创建分支**（一律从 `dev` 切出，不从 `main` 切）：

   ```bash
   git fetch origin --prune
   git switch -c feat/<简短描述> origin/dev
   ```

2. **开发与本地自检**：保持与既有代码风格一致，不夹带无关改动。

3. **提交**：提交信息使用简体中文，遵循 `<类型>(<范围>): <概述>`，例如
   `feat(ylmf-open): 新增文件搜索接口的分页参数`。

4. **推送并创建 PR，目标分支必须是 `dev`**：

   ```bash
   git push -u origin feat/<简短描述>
   gh pr create --base dev --head feat/<简短描述>
   ```

5. **等待 CI 全绿后合并**，合并方式默认 squash，并在合并时删除分支。

6. **合并后同步本地**：

   ```bash
   git switch dev && git pull --ff-only
   ```

### 3.2 分支命名

| 前缀 | 用途 |
| --- | --- |
| `feat/` | 新特性、新接口 |
| `fix/` | Bug 修复 |
| `refactor/` | 重构（不改变外部行为） |
| `docs/` | 文档 |
| `chore/` | 构建、版本、杂项 |
| `ci/` | CI 工作流 |

### 3.3 合并前的最低要求

- `BuildCompile`（JDK 21 / 25）通过；
- `UnitTest`（JDK 21 / 25）通过；
- `QualityGate`（SpotBugs）通过；
- 变更不含真实凭据、Token、Cookie、私钥；
- 新增/修改的 Java 类，Javadoc `@author` 统一为 `CNXNC`；
- 包名统一使用 `io.github.acnxo.sdk.ylmf.open` 作为根包。

---

## 四、发版流程

发版是**独立动作**，必须使用**单独的发版 PR**，不得与功能代码混在同一个 PR 中。

### 4.1 前置检查

1. `dev` 上待发布的内容已全部合入，且最新一次 CI 全绿；
2. 确认本次发布的版本号（见第五节），并确保 `dependa` 中该合入的依赖升级已进入 `dev`；
3. 确认上游 `main` 没有未回流到 `dev` 的提交（若有，先把 `main` 合并回 `dev`）。

### 4.2 更新版本号（在 `dev` 上完成）

版本号更新属于普通变更，**先合入 `dev`**，不直接从发版分支改：

1. 基于 `dev` 创建分支：

   ```bash
   git switch -c chore/release-<版本号> origin/dev
   ```

2. 修改版本号：
   - `pom.xml` 中的 `<version>` 改为目标版本；
   - `src/main/java/io/github/acnxo/sdk/ylmf/open/YlmfOpenClient.java` 中的 `VERSION` 常量同步，
     `src/test/java/.../YlmfOpenClientTest.java` 的断言同步；
   - `README.md` 中的 Maven 依赖坐标同步为新版本；
   - 其他文档中出现的版本号一并核对。

3. 提交并创建**目标为 `dev`** 的 PR，CI 通过后合并：

   ```bash
   git commit -m "chore(release): 版本升级至 <版本号>"
   git push -u origin chore/release-<版本号>
   gh pr create --base dev --head chore/release-<版本号>
   ```

### 4.3 创建发版 PR（`dev` → `main`）

版本号在 `dev` 上就位后，用**一个发版 PR** 把 `dev` 累积的全部变更合入 `main`：

1. **标题格式固定为 `Release:V<版本号>`**（`V` 大写，`<版本号>` 与 `pom.xml` 一致，例如 `Release:V0.1.0`）；
2. `head` 使用 `dev`，`base` 使用 `main`；
3. 创建后**交由人工审阅与确认合并**。Agent 只能创建 PR、等待 CI 结果，**不得自行合并发版 PR**；
4. CI 全绿后，由人工或经人工明确授权后合并，合并方式默认 squash。

> **合并权限约束（强制）**：`dev → main` 的发版 PR 是对外发布动作，
> **Agent 一律不得自行合并**，必须由人工在 GitHub 上确认合并，或由人工逐次明确授权后再执行。
> 未经授权自动合并发版 PR 属于违规操作。

> 标题命名是强制要求：所有发版 PR 必须统一为 `Release:V<版本号>`，便于在 PR 列表与发版记录中识别，
> 也便于后续按标题检索历史发版。

### 4.4 自动打 tag 与发布

发版 PR 合并到 `main` 后，**打 tag 与发布由工作流自动完成**，不需要人工执行。

`AutoTagRelease` 工作流在发版 PR 被合并后自动：

| 步骤 | 行为 |
| --- | --- |
| 1 | 从 PR 标题解析版本号（`Release:V0.1.0` → `0.1.0`） |
| 2 | 与 `pom.xml` 的 `<version>` 比对，不一致则失败 |
| 3 | 在 `main` 上创建 annotated tag `v<版本号>` 并推送 |
| 4 | 显式触发 `PublishGitHubPackages` 发布包 |

发布坐标与产物：

```
io.github.acnxo:sdk-ylmf-open:<版本号>
包地址：https://maven.pkg.github.com/acnxo/sdk-ylmf-open
产物：jar / sources.jar / javadoc.jar
```

若 tag `v<版本号>` 已存在（版本号不可复用），工作流会给出警告并跳过，不会重复发布。

> 为什么用显式触发：GitHub 规定用 `GITHUB_TOKEN` 推送 tag 产生的事件不会再触发新的 workflow run，
> 所以 tag 推送本身拉不起发布流程，工作流改用 `workflow_dispatch` 触发。

### 4.5 发布校验与回流

1. **人工校验**：在 GitHub Packages 页面与 Release/Tag 列表确认新版本已发布，
   并核对 `pom.xml` 版本、tag、包版本三者一致；
2. 若自动流程失败（例如版本号不一致、tag 冲突），按需人工兜底：

   ```bash
   git switch main && git pull --ff-only
   git tag -a v<版本号> -m "v<版本号>：<发布摘要>"
   git push origin v<版本号>
   ```

   推送 tag 后，`PublishGitHubPackages` 会由 tag 事件直接触发（或手动 `workflow_dispatch`）。

3. 将 `main` 合并回 `dev`，保证两者内容一致，避免下次发版产生回流冲突：

   ```bash
   git switch dev && git pull --ff-only
   git merge origin/main   # 或通过 PR 合并
   git push origin dev
   ```

4. 删除发版分支 `chore/release-<版本号>`（远程 + 本地）。

---

## 五、版本号与 Tag 规范

### 5.1 一致性要求（硬约束）

| 位置 | 必须等于 |
| --- | --- |
| `pom.xml` 的 `<version>` | 目标版本号 |
| `YlmfOpenClient.VERSION` | 目标版本号 |
| Git tag | `v` + 目标版本号 |
| GitHub Packages 上的包版本 | 目标版本号 |

- **禁止**在 `pom.xml` 版本未更新时直接打 tag；
- **禁止**让 tag 版本与 `pom.xml` 版本不一致；
- 发布工作流会以 tag 名覆盖构建版本（`v0.1.0` → `0.1.0`），但这一机制**不能替代**发版前的版本号更新，
  否则仓库源码版本会与已发布的包长期脱节。

### 5.2 版本号规则

- 采用 `主版本.次版本.修订号` 形式；
- 破坏性变更 → 递增主版本；
- 新增功能（向后兼容）→ 递增次版本；
- Bug 修复与内部调整 → 递增修订号；
- tag 一律带 `v` 前缀，例如 `v0.1.0`；`pom.xml` 与包版本不带前缀。
- 版本号一经发布**不得复用**：不能对已存在的版本重新打 tag 或重复发布。

---

## 六、CI 与发布工作流

| 工作流 | 文件 | 触发条件 | 作用 |
| --- | --- | --- | --- |
| `CICD` | `.github/workflows/CICD.yml` | push 到 `main` / `dev` / `dependa` / `feat/**` / `fix/**` / `refactor/**` / `ci/**`；PR 目标为 `main` / `dev` / `dependa`；每周定时 | 编译、单元测试、静态分析、打包 |
| `PublishGitHubPackages` | `.github/workflows/PublishGitHubPackages.yml` | 推送 `v*` tag；手动触发 | 发布 jar / sources / javadoc 到 GitHub Packages |
| `AutoTagRelease` | `.github/workflows/AutoTagRelease.yml` | 发版 PR（`dev` → `main`，标题 `Release:V<版本号>`）被合并 | 校验版本 → 打 tag → 触发发布 |
| `AutoMergeDependencyUpgradeSuccessPR` | `.github/workflows/AutoMergeDependencyUpgradeSuccessPR.yml` | 依赖升级 PR 的 CI 通过；每 6 小时定时兜底 | 自动合并依赖升级 PR 到 `dependa` |
| `EnsureDependaBranch` | `.github/workflows/EnsureDependaBranch.yml` | 每日定时；手动触发 | `dependa` 分支不存在时基于 `dev` 创建 |

依赖升级由两条通道覆盖：

- **Dependabot**（`.github/dependabot.yml`）：Maven 与 GitHub Actions 依赖，每周日检查，PR 目标 `dependa`；
- **CICD 的 `DependencyUpgrade` job**：每周日定时用 `versions:use-latest-versions` 升级，PR 目标 `dependa`。

- 任一步骤失败即视为不可合并，必须先修复；
- 不允许通过跳过检查的方式强行合并。

---

## 七、依赖与插件版本管理

为让依赖自动升级通道（Dependabot / `versions:use-latest-versions`）能稳定识别与更新，
所有第三方依赖与 Maven 插件版本必须**参数化集中管理**。

### 7.1 硬约束

1. 所有第三方依赖、Maven 插件的版本**只允许**写在 `<properties>` 中，
   以 `<名称>.version` 形式命名（如 `autil.version`、`maven-javadoc-plugin.version`）；
2. `<dependency>` 与 `<plugin>` 节点中**禁止出现字面版本号**，必须引用 `${xxx.version}`；
3. 新增依赖时，必须同时在 `<properties>` 中声明版本属性，不得把版本直接写进依赖节点；
4. 属性名必须以 `.version` 结尾——这是 `versions-maven-plugin` 与 Dependabot 识别版本的依据；
5. 版本属性按「依赖版本 → 插件版本」分组排列，组内按字母序，便于核对与 review。

> 例外（不属于第三方依赖版本）：本项目管理版本 `<version>`、`maven.compiler.source` / `maven.compiler.target`
> （Java 语言级别）、`project.build.sourceEncoding` 等构建属性。

### 7.2 正确 / 错误示例

```xml
<!-- 正确：版本集中在 properties，依赖只引用属性 -->
<properties>
    <autil.version>1.3.1</autil.version>
    <maven-source-plugin.version>3.3.1</maven-source-plugin.version>
</properties>

<dependency>
    <groupId>com.acanx.util</groupId>
    <artifactId>autil-core</artifactId>
    <version>${autil.version}</version>
</dependency>

<!-- 错误：依赖节点中写字面版本，自动升级工具无法统一更新与锁步 -->
<dependency>
    <groupId>com.acanx.util</groupId>
    <artifactId>autil-core</artifactId>
    <version>1.3.1</version>
</dependency>
```

### 7.3 升级通道

| 通道 | 行为 |
| --- | --- |
| Dependabot（`maven` / `github-actions`） | 每周日检查，向 `dependa` 提交升级 PR |
| CICD `DependencyUpgrade` job | 每周日执行 `mvn versions:use-latest-versions`，属性化版本会被同步更新，PR 目标 `dependa` |
| `AutoMergeDependencyUpgradeSuccessPR` | 升级 PR 的 CI 全绿后自动 squash 合并到 `dependa` |

- `versions-maven-plugin`、`maven-dependency-plugin` 等工具插件的版本同样写在 `<properties>` 中，
  CI 中直接使用短名命令（`mvn dependency:analyze`、`mvn versions:use-latest-versions`），
  **不得在 workflow 里写死插件版本**；
- 合并 `dependa → dev` 前，先本地（或 CI）确认升级后的构建与测试仍然通过。

---

## 八、Agent（AI 编程代理）操作约定

1. **默认基线是 `dev`**：所有改动从 `origin/dev` 切分支，PR 目标写 `--base dev`。
2. **绝不直接向 `main` 提交或推送**；对 `main` 的写入只能通过发版 PR。
3. **绝不自作主张合并发版 PR**：Agent 可以创建 `dev → main` 的 `Release:V<版本号>` PR、等待 CI，
   但**必须交由人工确认合并**；即使 CI 全绿也不得自行合并。
4. 发版相关的其他动作（升版本号、创建发版 PR）需在获得明确授权后执行；
   打 tag 与发布由 `AutoTagRelease` 自动完成，Agent 不应手动打 tag（除非自动流程失败且人工要求兜底）。
5. 不执行 `git push --force` 或任何改写远程历史的操作。
6. 不把真实凭据、Token、Cookie、私钥写入仓库或日志。
7. 合并后及时清理临时分支，保持 `main` / `dev` / `dependa` 之外不残留分支。
8. 汇报时如实说明做了什么、跳过了什么、哪一步失败了，并附关键输出。

---

## 九、快速对照表

| 我想做… | 正确做法 |
| --- | --- |
| 写新功能 / 修 Bug | 从 `dev` 切 `feat/*`、`fix/*` → PR 到 `dev` |
| 改文档 | 从 `dev` 切 `docs/*` → PR 到 `dev` |
| 升级依赖 | 交给 Dependabot / Actions，PR 目标 `dependa` |
| 新增第三方依赖 | 在 `<properties>` 声明 `<名称>.version`，依赖节点引用 `${名称.version}` |
| 把依赖升级带进开发线 | 人工或 Agent 发起 `dependa → dev` 的 PR |
| 发布新版本 | 先在 `dev` 更新版本号（普通 PR）→ 创建发版 PR `dev → main`，标题 `Release:V<版本号>` → **人工确认合并** → 工作流自动打 tag 并发布 |
| 合并发版 PR | **仅人工**（Agent 不得自行合并） |
| 打 tag / 发布 | 由 `AutoTagRelease` 自动完成；仅在其失败时人工兜底 |
| 修 `main` 上的问题 | 回 `dev` 修复 → 走一次发版流程 |
| 临时分支合并完了 | 删除远程与本地分支 |

---

## 十、参考资料

| 资料 | 地址 | 说明 |
| --- | --- | --- |
| 115 网盘开放平台接口文档（官方） | <https://open.115.com/developer-doc> | 首选，官方新版入口 |
| 115 网盘开放平台接口文档（语雀） | <https://www.yuque.com/115yun/open> | 旧版入口，保留作备份 |
