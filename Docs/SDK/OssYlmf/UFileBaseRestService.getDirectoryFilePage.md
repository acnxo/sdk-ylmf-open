# UFileBaseRestService.getDirectoryFilePage

> 实现类：`src/main/java/io/github/acnxo/sdk/ylmf/open/service/impl/UFileBaseRestService.java`

## 方法签名

```java
public ProApiResponse<List<UFileItem>> getDirectoryFilePage(GetDirectoryFilePageRi input)
```

## 基本信息

| 项 | 值 |
|---|---|
| 对应端点 | `YlmfEndpoint.URL_OPEN_USER_FILE_FILES` |
| Method | GET |
| Path | `https://proapi.115.com/open/ufile/files` |
| 协议文档 | [05-ufile-files](https://www.yuque.com/115yun/open) |

## 请求参数

入参类：`io.github.acnxo.sdk.ylmf.open.rio.GetDirectoryFilePageRi`（`@Data`，属性为 String）

| 入参字段 | Query 参数 | 是否必须 | 说明 |
|---|---|---|---|
| accessToken | -（Header） | 是 | 115 开放平台 access_token |
| cid | cid | 否 | 目录ID，对应 parent_id |
| type | type | 否 | 文件类型；1.文档；2.图片；3.音乐；4.视频；5.压缩；6.应用；7.书籍 |
| limit | limit | 否 | 查询数量，默认 20，最大 1150 |
| offset | offset | 否 | 查询起始位，默认 0 |
| suffix | suffix | 否 | 文件后缀名 |
| asc | asc | 否 | 排序，1：升序 0：降序 |
| o | o | 否 | 排序字段；file_name / file_size / user_utime / file_type |
| stdir | stdir | 否 | 筛选文件时是否显示文件夹；1 展示，0 不展示 |
| star | star | 否 | 筛选星标文件，1：是 0：全部 |
| cur | cur | 否 | 是否只显示当前文件夹内文件 |
| showDir | show_dir | 否 | 是否显示目录；0 或 1，默认为 0 |
| - | ts | - | 请求时间戳（实现内部固定追加，`System.currentTimeMillis()`） |

> 空值参数会被过滤（`StringUtil.isBlank`），不参与请求。

### Headers

| 参数名称 | 参数值 |
|---|---|
| Content-Type | application/x-www-form-urlencoded |
| Authorization | `Bearer ` + input.getAccessToken() |

## 返回数据

`ProApiResponse<List<UFileItem>>`（`io.github.acnxo.sdk.ylmf.open.model.UFileItem`）

| 字段 | 类型 | 说明 |
|---|---|---|
| state | Boolean | 接口状态；true 正常；false 异常 |
| code | Integer | 异常码 |
| message | String | 异常信息 |
| data | List\<UFileItem\> | 文件分页列表数据（`UFileItem` 为占位模型，尚未定义字段） |

> 注意：115 实际响应中 `data` 为 `{ data: [...], count, offset, limit, ... }` 结构，本地当前按 `List<UFileItem>` 反序列化，后续建议按实际结构建模调整。

## 调用示例

```java
UFileBaseRestService ubrs = new UFileBaseRestService();
GetDirectoryFilePageRi input = new GetDirectoryFilePageRi();
input.setAccessToken(accessToken);
input.setCid("0");
input.setLimit("20");
input.setOffset("0");
ProApiResponse<List<UFileItem>> resp = ubrs.getDirectoryFilePage(input);
```
