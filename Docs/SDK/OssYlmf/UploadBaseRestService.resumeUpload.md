# UploadBaseRestService.resumeUpload

> 接口：`src/main/java/io/github/acnxo/sdk/ylmf/open/service/UploadBaseRestService.java`
>
> 实现类：`src/main/java/io/github/acnxo/sdk/ylmf/open/service/impl/UploadBaseRestServiceImpl.java`

## 方法签名

```java
public ProApiResponse<PostUploadInitRo> resumeUpload(ResumeUploadRi input)
```

## 基本信息

| 项 | 值 |
|---|---|
| 对应端点 | `YlmfEndpoint.URL_OPEN_UPLOAD_RESUME` |
| Method | POST |
| Path | `https://proapi.115.com/open/upload/resume` |
| 协议文档 | [ResumeUpload](https://www.yuque.com/115yun/open) |
| 调用时机 | 上传中断后，携带首次 `/open/upload/init` 返回的 `pick_code` 重新调度 |

> 与 `/open/upload/init` 的区别：`init` 每次分配**新上传任务**（新 `pick_code`/`object`）；`resume` 按 `pick_code` 取回**原任务**的续传地址。

## 请求参数

入参类：`io.github.acnxo.sdk.ylmf.open.rio.ResumeUploadRi`（普通类，提供全参构造器）

| 入参字段 | 访问方法 | 说明 |
|---|---|---|
| accessToken | `getAccessToken()` | 115 开放平台 access_token |
| fileSize | `getFileSize()` | 文件大小（字节），必填 |
| directoryId | `getDirectoryId()` | 目标目录 ID（根目录为 0），拼装 `target` |
| fileId | `getFileId()` | 文件 sha1 值（与 init 时一致），必填 |
| pickCode | `getPickCode()` | 上传任务 key（init 返回的 `pick_code` 字段），必填；续传依据 |

### Headers

| 参数名称 | 参数值 |
|---|---|
| Authorization | `Bearer ` + accessToken |
| Content-Type | application/x-www-form-urlencoded |

### Body（application/x-www-form-urlencoded）

| 参数名称 | 取值来源 |
|---|---|
| file_size | `input.getFileSize()` |
| target | `"U_1_" + input.getDirectoryId()` |
| fileid | `input.getFileId()`（文件 sha1 值） |
| pick_code | `input.getPickCode()` |

> 表单键名常量定义于 `io.github.acnxo.sdk.ylmf.open.c.YlmfConst`（`KEY_FILE_SIZE` / `KEY_TARGET` / `KEY_FILE_ID` / `KEY_PICK_CODE`）；各值经 `URLUtil.encodeParameter` 逐项编码后以 `&` 连接。

## 返回数据

`ProApiResponse<PostUploadInitRo>`（`io.github.acnxo.sdk.ylmf.open.rio.PostUploadInitRo`）——**与 `/open/upload/init` 同结构**，故复用同一模型。

| 字段 | JSON 字段 | 类型 | 说明 |
|---|---|---|---|
| state | state | Boolean | true 正常；false 错误 |
| code | code | Integer | 异常码 |
| message | message | String | 异常信息 |
| data | data | PostUploadInitRo | 续传调度结果 |

`PostUploadInitRo`：

| 字段 | JSON 字段 | 类型 | 说明 |
|---|---|---|---|
| status | status | Integer | 上传状态 |
| signKey | sign_key | String | 本次计算的 sha1 标识（二次认证） |
| signCheck | sign_check | String | 本次计算本地文件 sha1 区间范围（二次认证） |
| pickCode | pick_code | String | 上传任务唯一 ID（pick_code），用于续传 |
| bucket | bucket | String | 上传的 bucket |
| object | object | String | OSS object ID |
| target | target | String | 文件上传目标约定 |
| fileId | file_id | String | 秒传成功返回的新增文件 ID |
| callback | callback | Object | 上传完回调信息（动态结构：对象形态 `{"callback":"...","callback_var":"..."}` 或列表形态，处理时动态判断） |

> 响应经 `parseUploadInitResponse` 宽松解析——115Open 文档声明 `data` 类型为 `object[]`，实际常见返回单个对象或被包装成单元素数组。
>
> `ProApiResponseUtil.isOKProApiResponse(resp)`（`state == true && code <= 1`）不满足时抛出 `YlmfClientException(YlmfErrorCode.OPENAPI_CALL_FAILED, "断点续传调度请求后的响应数据与预期不符 " + responseBody)`。

## 调用示例

```java
UploadBaseRestService uploadBRService = new UploadBaseRestServiceImpl();
ResumeUploadRi input = new ResumeUploadRi(accessToken, fileSize, directoryId, fileId, pickCode);
ProApiResponse<PostUploadInitRo> resp = uploadBRService.resumeUpload(input);
```

> 续传调度返回后，可复用 `Util.updateUploadParams` 组装上传上下文，继续向同一 object 直传剩余内容（整对象覆盖写）。完整上传链路（初始化 → 秒传判断 → 二次认证 → 获取 STS 凭证 → 直传 OSS）见 `NetDiskClient#doUploadFileOperate`。
