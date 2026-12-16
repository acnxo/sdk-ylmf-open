# UploadBaseRestService.getOSSUploadSTSToken

> 接口：`src/main/java/io/github/acnxo/sdk/ylmf/open/service/UploadBaseRestService.java`
>
> 实现类：`src/main/java/io/github/acnxo/sdk/ylmf/open/service/impl/UploadBaseRestServiceImpl.java`

## 方法签名

```java
public static ProApiResponse<OssUploadSTSTokenDto> getOSSUploadSTSToken(GetUploadTokenRi input)
```

> 静态方法（原 `getUploadToken` 改名）；可在客户端初始化阶段调用一次，有效期内复用返回的 STS 上传凭证。

## 基本信息

| 项 | 值 |
|---|---|
| 对应端点 | `YlmfEndpoint.URL_OPEN_UPLOAD_GET_TOKEN` |
| Method | GET |
| Path | `https://proapi.115.com/open/upload/get_token` |
| 协议文档 | [UploadGetToken](https://www.yuque.com/115yun/open) |

## 请求参数

入参类：`io.github.acnxo.sdk.ylmf.open.rio.GetOSSUploadSTSTokenRi`

| 入参字段 | 访问方法 | 是否必须 | 说明 |
|---|---|---|---|
| accessToken | `getAccessToken()` | 是 | 115 开放平台 access_token |

### Headers

| 参数名称 | 参数值 |
|---|---|
| Authorization | `Bearer ` + input.getAccessToken() |

无 Query/Body 参数。

## 返回数据

`ProApiResponse<OssUploadSTSTokenDto>`（`io.github.acnxo.sdk.ylmf.open.rio.OssUploadSTSTokenRo`）

| 字段 | JSON 字段 | 类型 | 说明 |
|---|---|---|---|
| state | state | Boolean | true 正常；false 错误 |
| code | code | Integer | 异常码 |
| message | message | String | 异常信息 |
| data | data | OssUploadSTSTokenDto | 上传凭证（STS） |

`OssUploadSTSTokenDto`：

| 字段 | JSON 字段 | 类型 | 说明 |
|---|---|---|---|
| endpoint | endpoint | String | 上传域名 |
| accessKeyId | AccessKeyId | String | 上传凭证-ID |
| accessKeySecret | AccessKeySecret | String | 上传凭证-密钥 |
| securityToken | SecurityToken | String | 上传凭证-token |
| expiration | Expiration | String | 上传凭证-过期日期 |

## 调用示例

```java
GetUploadTokenRi input = new GetUploadTokenRi(accessToken);
UploadBaseRestService uploadBRService = new UploadBaseRestServiceImpl();
ProApiResponse<OssUploadSTSTokenDto> resp = uploadBRService.getOSSUploadSTSToken(input);
OssUploadSTSTokenDto token = resp.getData();
```

## 使用说明（凭证复用）

- 该凭证为 STS 临时凭证，**有效期内（`expiration` 之前）可跨文件复用**，不必每次上传都申请；
- `NetDiskClient` 在客户端初始化时调用一次，将结果写入 `ClientUploadSessionContext`（endpoint/region/accessKeyId/accessKeySecret/securityToken/expiration），后续上传复用；
- 过期后需重新获取（当前实现为客户端初始化时获取，过期刷新为待办优化项）。
