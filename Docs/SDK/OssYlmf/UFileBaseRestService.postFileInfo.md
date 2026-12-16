# UFileBaseRestService.postFileInfo

> 实现类：`src/main/java/io/github/acnxo/sdk/ylmf/open/service/impl/UFileBaseRestService.java`
>
> 获取文件(夹)详情的 **POST** 请求方式；GET 方式见 [UFileBaseRestService.getFileInfo](./UFileBaseRestService.getFileInfo.md)。

## 方法签名

```java
public ProApiResponse<GetFileInfoRo> postFileInfo(GetFileInfoRi input)
```

## 基本信息

| 项 | 值 |
|---|---|
| 对应端点 | `YlmfEndpoint.URL_OPEN_FOLDER_GET_INFO` |
| Method | POST |
| Path | `https://proapi.115.com/open/folder/get_info` |
| 协议文档 | [07-folder-get-info](https://www.yuque.com/115yun/open) |

## 请求参数

入参类：`io.github.acnxo.sdk.ylmf.open.rio.GetFileInfoRi`（普通类，`@Data`，提供无参/全参构造器）

| 入参字段 | 参数位置 | 是否必须 | 说明 |
|---|---|---|---|
| accessToken | -（Header） | 是 | 115 开放平台 access_token |
| fileId | Query: file_id | 否 | 文件(夹)ID。和 path 需必传一个 |
| path | Body: path | 否 | 文件路径；分隔符支持 `/`、`>` 两种，最前面需分隔符开头 |

> 与 GET 方式差异：`file_id` 放在 Query，`path` 放在 Body(form-data)，严格对应协议文档的参数位置。

### Headers

| 参数名称 | 参数值 |
|---|---|
| Content-Type | application/x-www-form-urlencoded |
| Authorization | `Bearer ` + accessToken |

### Query

| 参数名称 | 取值来源 |
|---|---|
| file_id | `input.fileId()`（空值过滤） |

### Body（application/x-www-form-urlencoded）

| 参数名称 | 取值来源 |
|---|---|
| path | `input.path()`（空值过滤，为空时不携带 body） |

## 返回数据

同 [UFileBaseRestService.getFileInfo](./UFileBaseRestService.getFileInfo.md)：`ProApiResponse<GetFileInfoRo>`。

## 调用示例

```java
UFileBaseRestService ubrs = new UFileBaseRestService();
GetFileInfoRi input = new GetFileInfoRi(accessToken, null, "/a/b/c.png");
ProApiResponse<GetFileInfoRo> resp = ubrs.postFileInfo(input);
```
