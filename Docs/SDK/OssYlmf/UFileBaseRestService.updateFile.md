# UFileBaseRestService.updateFile

> 实现类：`src/main/java/io/github/acnxo/sdk/ylmf/open/service/impl/UFileBaseRestService.java`

## 方法签名

```java
public ProApiResponse<UpdateFileRo> updateFile(UpdateFileRi input)
```

## 基本信息

| 项 | 值 |
|---|---|
| 对应端点 | `YlmfEndpoint.URL_OPEN_UFILE_UPDATE` |
| Method | POST |
| Path | `https://proapi.115.com/open/ufile/update` |
| 协议文档 | [12-ufile-update](https://www.yuque.com/115yun/open) |

## 请求参数

入参类：`io.github.acnxo.sdk.ylmf.open.rio.UpdateFileRi`（普通类，`@Data`，提供无参/全参构造器）

| 入参字段 | Body 参数 | 是否必须 | 说明 |
|---|---|---|---|
| accessToken | -（Header） | 是 | 115 开放平台 access_token |
| fileId | file_id | 是 | 需要更改名字的文件(夹)ID |
| fileName | file_name | 否 | 新的文件(夹)名字(文件夹名称限制 255 字节) |
| star | star | 否 | 是否星标；1：星标；0：取消星标 |

### Headers

| 参数名称 | 参数值 |
|---|---|
| Content-Type | application/x-www-form-urlencoded |
| Authorization | `Bearer ` + accessToken |

### Body（application/x-www-form-urlencoded）

| 参数名称 | 取值来源 |
|---|---|
| file_id | `input.fileId()` |
| file_name | `input.fileName()`（空值过滤） |
| star | `input.star()`（空值过滤） |

## 返回数据

`ProApiResponse<UpdateFileRo>`（`io.github.acnxo.sdk.ylmf.open.rio.UpdateFileRo`）

| 字段 | JSON 字段 | 类型 | 说明 |
|---|---|---|---|
| fileName | file_name | String | 新的文件(夹)名字 |
| star | star | String | 文件星标状态 |

## 调用示例

```java
UFileBaseRestService ubrs = new UFileBaseRestService();
UpdateFileRi input = new UpdateFileRi(accessToken, "3073323042143855813", "新的名字", "1");
ProApiResponse<UpdateFileRo> resp = ubrs.updateFile(input);
```
