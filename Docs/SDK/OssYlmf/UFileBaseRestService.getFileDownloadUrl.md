# UFileBaseRestService.getFileDownloadUrl

> 实现类：`src/main/java/io/github/acnxo/sdk/ylmf/open/service/impl/UFileBaseRestService.java`

## 方法签名

```java
public ProApiResponse<GetFileDownloadUrlRo> getFileDownloadUrl(GetFileDownloadUrlRi input)
```

## 基本信息

| 项 | 值 |
|---|---|
| 对应端点 | `YlmfEndpoint.URL_OPEN_UFILE_DOWN_URL` |
| Method | POST |
| Path | `https://proapi.115.com/open/ufile/downurl` |
| 协议文档 | [11-ufile-downurl](https://www.yuque.com/115yun/open) |

## 请求参数

入参类：`io.github.acnxo.sdk.ylmf.open.rio.GetFileDownloadUrlRi`（普通类，`@Data`，提供无参/全参构造器）

| 入参字段 | Body 参数 | 是否必须 | 说明 |
|---|---|---|---|
| accessToken | -（Header） | 是 | 115 开放平台 access_token |
| pickCode | pick_code | 是 | 文件提取码 |

### Headers

| 参数名称 | 参数值 |
|---|---|
| Content-Type | application/x-www-form-urlencoded |
| Authorization | `Bearer ` + accessToken |

### Body（application/x-www-form-urlencoded）

| 参数名称 | 取值来源 |
|---|---|
| pick_code | `input.pickCode()` |

## 返回数据

`ProApiResponse<GetFileDownloadUrlRo>`（`io.github.acnxo.sdk.ylmf.open.rio.GetFileDownloadUrlRo`）

| 字段 | 类型 | 说明 |
|---|---|---|
| data | Map\<String, DownUrlItem\> | 以文件ID为 key 的下载信息 |

`DownUrlItem` 字段：fileName(file_name)、fileSize(file_size)、pickCode(pick_code)、sha1、url(UrlItem)。`UrlItem.url` 为文件下载地址。

## 调用示例

```java
UFileBaseRestService ubrs = new UFileBaseRestService();
GetFileDownloadUrlRi input = new GetFileDownloadUrlRi(accessToken, "dtctprlmfkl4exiok");
ProApiResponse<GetFileDownloadUrlRo> resp = ubrs.getFileDownloadUrl(input);
```
