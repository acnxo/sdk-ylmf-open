# AuthBaseRestService.refreshToken

> 接口：`src/main/java/io/github/acnxo/sdk/ylmf/open/service/AuthBaseRestService.java`
>
> 实现类：`src/main/java/io/github/acnxo/sdk/ylmf/open/service/impl/AuthBaseRestServiceImpl.java`

## 方法签名

```java
public PassportApiResponse<YlmfToken> refreshToken(RefreshTokenRi refreshTokenRi)
```

## 基本信息

| 项 | 值 |
|---|---|
| 对应端点 | `YlmfEndpoint.URL_OPEN_REFRESH_TOKEN` |
| Method | POST |
| Path | `https://passportapi.115.com/open/refreshToken` |
| 协议文档 | [01-refresh-token](https://www.yuque.com/115yun/open) |

## 请求参数

入参类：`io.github.acnxo.sdk.ylmf.open.rio.RefreshTokenRi`

| 入参字段 | 访问方法 | 是否必须 | 说明 |
|---|---|---|---|
| refreshToken | `oldRefreshToken()` | 是 | 之前获取的（还未过期的）refresh_token |

### Headers

| 参数名称 | 参数值 |
|---|---|
| Content-Type | application/x-www-form-urlencoded |

### Body（application/x-www-form-urlencoded）

| 参数名称 | 取值来源 |
|---|---|
| refresh_token | `refreshTokenRi.oldRefreshToken()` |

## 返回数据

`PassportApiResponse<YlmfToken>`（`io.github.acnxo.sdk.ylmf.open.model.PassportApiResponse`）

| 字段 | 类型 | 说明 |
|---|---|---|
| state | Integer | 状态；1：成功（代码中以 `state == 1` 判断） |
| code | Integer | 异常码 |
| message | String | 异常信息 |
| data | YlmfToken | 新的 token 信息 |

`YlmfToken`（`io.github.acnxo.sdk.ylmf.open.model.YlmfToken`）：

| 字段 | JSON 字段 | 类型 | 说明 |
|---|---|---|---|
| accessToken | access_token | String | 新的 access_token，同时刷新有效期 |
| refreshToken | refresh_token | String | 新的 refresh_token，有效期不延长不改变 |
| expiresIn | expires_in | Long | access_token 有效期，单位秒 |

## 调用示例

```java
AuthBaseRestService authBRService = new AuthBaseRestServiceImpl();
RefreshTokenRi input = new RefreshTokenRi(oldRefreshToken);
PassportApiResponse<YlmfToken> resp = authBRService.refreshToken(input);
if (resp.getState() == 1) {
    YlmfToken token = resp.getData();
    String accessToken = token.getAccessToken();
}
```
