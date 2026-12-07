# UFileBaseRestService.copyFiles

> 实现类：`src/main/java/io/github/acnxo/sdk/ylmf/open/service/impl/UFileBaseRestService.java`

## 方法签名

```java
public ProApiResponse<List<Object>> copyFiles(CopyFilesRi input)
```

## 基本信息

| 项 | 值 |
|---|---|
| 对应端点 | `YlmfEndpoint.URL_OPEN_UFILE_COPY` |
| Method | POST |
| Path | `https://proapi.115.com/open/ufile/copy` |
| 协议文档 | [10-ufile-copy](https://www.yuque.com/115yun/open) |

## 请求参数

入参类：`io.github.acnxo.sdk.ylmf.open.rio.CopyFilesRi`（普通类，`@Data`，提供无参/全参构造器）

| 入参字段 | Body 参数 | 是否必须 | 说明 |
|---|---|---|---|
| accessToken | -（Header） | 是 | 115 开放平台 access_token |
| pid | pid | 是 | 目标目录，即所需移动到的目录 |
| fileId | file_id | 是 | 所复制的文件和目录ID，多个以英文逗号隔开 |
| nodupli | nodupli | 否 | 复制的文件在目标目录是否允许重复，默认 0；0：可以；1：不可以 |

### Headers

| 参数名称 | 参数值 |
|---|---|
| Content-Type | application/x-www-form-urlencoded |
| Authorization | `Bearer ` + accessToken |

### Body（application/x-www-form-urlencoded）

| 参数名称 | 取值来源 |
|---|---|
| pid | `input.pid()` |
| file_id | `input.fileId()` |
| nodupli | `input.nodupli()`（空值过滤） |

## 返回数据

`ProApiResponse<List<Object>>`

| 字段 | 类型 | 说明 |
|---|---|---|
| state | Boolean | 接口状态；true 正常；false 异常 |
| code | Integer | 异常码 |
| message | String | 异常信息 |
| data | List\<Object\> | 复制结果数据（协议中为 array，元素结构未定义，本地未建模） |

> 说明：协议中 `data` 为数组，故直接以 `List<Object>` 承接（对象化包装会导致反序列化失败）。

## 调用示例

```java
UFileBaseRestService ubrs = new UFileBaseRestService();
CopyFilesRi input = new CopyFilesRi(accessToken, "1054251402869818368", "2323423573680609857", "0");
ProApiResponse<List<Object>> resp = ubrs.copyFiles(input);
```
