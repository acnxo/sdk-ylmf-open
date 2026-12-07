# UFileBaseRestService.deleteFiles

> 实现类：`src/main/java/io/github/acnxo/sdk/ylmf/open/service/impl/UFileBaseRestService.java`

## 方法签名

```java
public ProApiResponse<List<String>> deleteFiles(DeleteFilesRi input)
```

## 基本信息

| 项 | 值 |
|---|---|
| 对应端点 | `YlmfEndpoint.URL_OPEN_UFILE_DELETE` |
| Method | POST |
| Path | `https://proapi.115.com/open/ufile/delete` |
| 协议文档 | [13-ufile-delete](https://www.yuque.com/115yun/open) |

## 请求参数

入参类：`io.github.acnxo.sdk.ylmf.open.rio.DeleteFilesRi`（普通类，`@Data`，提供无参/全参构造器）

| 入参字段 | Body 参数 | 是否必须 | 说明 |
|---|---|---|---|
| accessToken | -（Header） | 是 | 115 开放平台 access_token |
| fileIds | file_ids | 是 | 需要删除的文件(夹)ID，多个以英文逗号隔开 |
| parentId | parent_id | 否 | 删除的文件(夹)ID所在的父目录ID |

### Headers

| 参数名称 | 参数值 |
|---|---|
| Content-Type | application/x-www-form-urlencoded |
| Authorization | `Bearer ` + accessToken |

### Body（application/x-www-form-urlencoded）

| 参数名称 | 取值来源 |
|---|---|
| file_ids | `input.fileIds()` |
| parent_id | `input.parentId()`（空值过滤） |

## 返回数据

`ProApiResponse<List<String>>`

| 字段 | 类型 | 说明 |
|---|---|---|
| state | Boolean | 接口状态；true 正常；false 异常 |
| code | Integer | 异常码 |
| message | String | 异常信息 |
| data | List\<String\> | 删除结果数据（协议中为 string[]） |

> 说明：协议中 `data` 为 string 数组，故直接以 `List<String>` 承接（对象化包装会导致反序列化失败）。

## 调用示例

```java
UFileBaseRestService ubrs = new UFileBaseRestService();
DeleteFilesRi input = new DeleteFilesRi(accessToken, "3073323042143855813,3073323042143855822", null);
ProApiResponse<List<String>> resp = ubrs.deleteFiles(input);
```
