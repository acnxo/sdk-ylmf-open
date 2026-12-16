# UFileBaseRestService.searchFile

> 实现类：`src/main/java/io/github/acnxo/sdk/ylmf/open/service/impl/UFileBaseRestService.java`

## 方法签名

```java
public ProApiResponse<SearchFileRo> searchFile(SearchFileRi input)
```

## 基本信息

| 项 | 值 |
|---|---|
| 对应端点 | `YlmfEndpoint.URL_OPEN_UFILE_SEARCH` |
| Method | GET |
| Path | `https://proapi.115.com/open/ufile/search` |
| 协议文档 | [08-ufile-search](https://www.yuque.com/115yun/open) |

## 请求参数

入参类：`io.github.acnxo.sdk.ylmf.open.rio.SearchFileRi`（普通类，`@Data`，提供无参/全参构造器）

| 入参字段 | Query 参数 | 是否必须 | 说明 |
|---|---|---|---|
| accessToken | -（Header） | 是 | 115 开放平台 access_token |
| searchValue | search_value | 是 | 查找关键字 |
| limit | limit | 是 | 单页记录数，默认 20，offset+limit 最大不超过 10000 |
| offset | offset | 是 | 数据显示偏移量 |
| fileLabel | file_label | 否 | 支持文件标签搜索 |
| cid | cid | 否 | 目标目录 cid=-1 时，表示不返回列表任何内容 |
| gteDay | gte_day | 否 | 搜索结果匹配的开始时间；格式：2020-11-19 |
| lteDay | lte_day | 否 | 搜索结果匹配的结束时间；格式：2020-11-20 |
| fc | fc | 否 | 只显示文件或文件夹。1 只显示文件夹，2 只显示文件 |
| type | type | 否 | 一级筛选大分类，1：文档，2：图片，3：音乐，4：视频，5：压缩包，6：应用 |
| suffix | suffix | 否 | 一级筛选选其他时填写的后缀名 |

> 空值参数会被过滤（`StringUtil.isBlank`），不参与请求。

### Headers

| 参数名称 | 参数值 |
|---|---|
| Content-Type | application/x-www-form-urlencoded |
| Authorization | `Bearer ` + accessToken |

## 返回数据

`ProApiResponse<SearchFileRo>`（`io.github.acnxo.sdk.ylmf.open.rio.SearchFileRo`）

| 字段 | 类型 | 说明 |
|---|---|---|
| count | Integer | 搜索符合条件的文件(夹)总数 |
| data | List\<SearchFileItem\> | 文件(夹)列表 |
| limit | Integer | 分页获取值 |
| offset | Integer | 偏移值 |

`SearchFileItem` 字段：fileId(file_id)、userId(user_id)、sha1、fileName(file_name)、fileSize(file_size)、userPtime(user_ptime)、userUtime(user_utime)、pickCode(pick_code)、parentId(parent_id)、areaId(area_id，1 正常/7 回收站/120 彻底删除)、isPrivate(is_private，0 未隐藏/1 已隐藏)、fileCategory(file_category，1 文件/0 文件夹)、ico(文件后缀)。

## 调用示例

```java
UFileBaseRestService ubrs = new UFileBaseRestService();
SearchFileRi input = new SearchFileRi(accessToken, "测试", "20", "0", null, null, null, null, null, null, null);
ProApiResponse<SearchFileRo> resp = ubrs.searchFile(input);
```
