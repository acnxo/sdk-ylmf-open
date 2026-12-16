# UFileBaseRestService.moveFiles

> 实现类：`src/main/java/io/github/acnxo/sdk/ylmf/open/service/impl/UFileBaseRestService.java`

## 方法签名

```java
public ProApiResponse<Object> moveFiles(MoveFilesRi moveFilesRi)
```

## 基本信息

| 项 | 值 |
|---|---|
| 对应端点 | `YlmfEndpoint.URL_OPEN_USER_FILE_MOVE` |
| Method | POST |
| Path | `https://proapi.115.com/open/ufile/move` |
| 协议文档 | [06-ufile-move](https://www.yuque.com/115yun/open) |

## 请求参数

入参类：`io.github.acnxo.sdk.ylmf.open.rio.MoveFilesRi`

| 入参字段 | 访问方法 | Body 参数 | 是否必须 | 说明 |
|---|---|---|---|---|
| accessToken | `accessToken()` | -（Header） | 是 | 115 开放平台 access_token |
| fileIdList | `fileIdList()` | file_ids | 是 | 需要移动的文件(夹)ID 列表，内部以英文逗号连接 |
| cid | `cid()` | to_cid | 是 | 要移动所在的目录ID，根目录为 0 |

### Headers

| 参数名称 | 参数值 |
|---|---|
| Content-Type | application/x-www-form-urlencoded |
| Authorization | `Bearer ` + accessToken |

### Body（application/x-www-form-urlencoded）

| 参数名称 | 取值来源 |
|---|---|
| to_cid | `moveFilesRi.cid()` |
| file_ids | `String.join(",", moveFilesRi.fileIdList())` |

## 返回数据

`ProApiResponse<Object>`

| 字段 | 类型 | 说明 |
|---|---|---|
| state | Boolean | 接口状态；true 正常；false 异常 |
| code | Integer | 异常码 |
| message | String | 异常信息 |
| data | Object | 移动结果数据（协议中为 array，本地未建模） |

## 调用示例

```java
UFileBaseRestService ubrs = new UFileBaseRestService();
MoveFilesRi input = new MoveFilesRi(accessToken, List.of("123", "456"), "0");
ProApiResponse<Object> resp = ubrs.moveFiles(input);
```
