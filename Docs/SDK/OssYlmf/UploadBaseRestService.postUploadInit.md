# UploadBaseRestService.postUploadInit

> 接口：`src/main/java/io/github/acnxo/sdk/ylmf/open/service/UploadBaseRestService.java`
>
> 实现类：`src/main/java/io/github/acnxo/sdk/ylmf/open/service/impl/UploadBaseRestServiceImpl.java`

## 方法签名

```java
public ProApiResponse<PostUploadInitRo> postUploadInit(PostUploadInitRi input)
```

## 基本信息

| 项 | 值 |
|---|---|
| 对应端点 | `YlmfEndpoint.URL_OPEN_UPLOAD_INIT` |
| Method | POST |
| Path | `https://proapi.115.com/open/upload/init` |
| 协议文档 | [UploadInit](https://www.yuque.com/115yun/open) |

## 请求参数

入参类：`io.github.acnxo.sdk.ylmf.open.rio.PostUploadInitRi`（普通类，提供全参构造器）

| 入参字段 | 访问方法 | 说明 |
|---|---|---|
| accessToken | `getAccessToken()` | 115 开放平台 access_token |
| directoryId | `getDirectoryId()` | 目标目录ID（根目录为 0），拼装 `target` |
| ufm | `getUfm()` | 文件元信息 `PendingFileMeta`（file_name/file_size/file_id/pre_id/top_upload/idx/pick_code/sign_key/sign_val） |

### Headers

| 参数名称 | 参数值 |
|---|---|
| Authorization | `Bearer ` + accessToken |
| Content-Type | application/x-www-form-urlencoded |

### Body（application/x-www-form-urlencoded）

| 参数名称 | 取值来源 |
|---|---|
| file_name | `ufm.getFileName()` |
| file_size | `ufm.getFileSize()` |
| target | `"U_1_" + directoryId` |
| fileid | `ufm.getFileId()`（文件 sha1 值） |
| preid | `ufm.getPreId()` |
| topupload | `ufm.getTopUpload()`（null 时取 0） |
| pick_code | 二次请求时：`ufm.getPickCode()` |
| sign_key | 二次请求时：`ufm.getSignKey()` |
| sign_val | 二次请求时：`ufm.getSignVal().toUpperCase()` |

> 二次请求（`ufm.getIdx() == 2`）时额外携带 pick_code / sign_key / sign_val，用于二次认证。
>
> 表单键名常量定义于 `io.github.acnxo.sdk.ylmf.open.c.YlmfConst`。

## 返回数据

`ProApiResponse<PostUploadInitRo>`（`io.github.acnxo.sdk.ylmf.open.rio.PostUploadInitRo`）

| 字段 | JSON 字段 | 类型 | 说明 |
|---|---|---|---|
| state | state | Boolean | true 正常；false 错误 |
| code | code | Integer | 异常码 |
| message | message | String | 异常信息 |
| data | data | PostUploadInitRo | 上传初始化结果 |

`PostUploadInitRo`：

| 字段 | JSON 字段 | 类型 | 说明 |
|---|---|---|---|
| status | status | Integer | 上传状态；1：非秒传；2：秒传 |
| signKey | sign_key | String | 本次计算的 sha1 标识（二次认证） |
| signCheck | sign_check | String | 本次计算本地文件 sha1 区间范围（二次认证） |
| pickCode | pick_code | String | 上传任务唯一 ID（pick_code） |
| bucket | bucket | String | 上传的 bucket |
| object | object | String | OSS object ID |
| target | target | String | 文件上传目标约定 |
| fileId | file_id | String | 秒传成功返回的新增文件 ID |
| callback | callback | Object | 上传完回调信息（动态结构：对象形态 `{"callback":"...","callback_var":"..."}` 或列表形态，处理时动态判断） |

> 本地实现：`ProApiResponseUtil.isOKProApiResponse(resp)`（`state == true && code <= 1`）不满足时抛出 `RuntimeException`。

## 调用示例

```java
UploadBaseRestService uploadBRService = new UploadBaseRestServiceImpl();
PostUploadInitRi input = new PostUploadInitRi(accessToken, ufm, directoryId);
ProApiResponse<PostUploadInitRo> resp = uploadBRService.postUploadInit(input);
```

> 完整上传链路（初始化 → 秒传判断 → 二次认证 → 获取 STS 凭证 → 直传 OSS）见 `NetDiskClient#doUploadFileOperate`。
