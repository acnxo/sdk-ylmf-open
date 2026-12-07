# UFileBaseRestService.getFileInfo

> 实现类：`src/main/java/io/github/acnxo/sdk/ylmf/open/service/impl/UFileBaseRestService.java`
>
> 获取文件(夹)详情的 **GET** 请求方式；POST 方式见 [UFileBaseRestService.postFileInfo](./UFileBaseRestService.postFileInfo.md)。

## 方法签名

```java
public ProApiResponse<GetFileInfoRo> getFileInfo(GetFileInfoRi input)
```

## 基本信息

| 项 | 值 |
|---|---|
| 对应端点 | `YlmfEndpoint.URL_OPEN_FOLDER_GET_INFO` |
| Method | GET |
| Path | `https://proapi.115.com/open/folder/get_info` |
| 协议文档 | [07-folder-get-info](https://www.yuque.com/115yun/open) |

## 请求参数

入参类：`io.github.acnxo.sdk.ylmf.open.rio.GetFileInfoRi`（普通类，`@Data`，提供无参/全参构造器）

| 入参字段 | Query 参数 | 是否必须 | 说明 |
|---|---|---|---|
| accessToken | -（Header） | 是 | 115 开放平台 access_token |
| fileId | file_id | 否 | 文件(夹)ID。和 path 需必传一个 |
| path | path | 否 | 文件路径；分隔符支持 `/`、`>` 两种，最前面需分隔符开头 |

> 空值参数会被过滤（`StringUtil.isBlank`），不参与请求。

### Headers

| 参数名称 | 参数值 |
|---|---|
| Content-Type | application/x-www-form-urlencoded |
| Authorization | `Bearer ` + accessToken |

## 返回数据

`ProApiResponse<GetFileInfoRo>`（`io.github.acnxo.sdk.ylmf.open.rio.GetFileInfoRo`）

| 字段 | JSON 字段 | 类型 | 说明 |
|---|---|---|---|
| count | count | String | 包含文件总数量 |
| size | size | String | 文件(夹)总大小 |
| sizeByte | size_byte | Integer | 文件(夹)总大小(字节单位) |
| folderCount | folder_count | String | 包含文件夹总数量 |
| playLong | play_long | Long | 视频时长；-1：正在统计，单位秒 |
| showPlayLong | show_play_long | Long | 是否开启展示视频时长 |
| ptime | ptime | String | 上传时间 |
| utime | utime | String | 修改时间 |
| fileName | file_name | String | 文件名 |
| pickCode | pick_code | String | 文件提取码 |
| sha1 | sha1 | String | sha1 值 |
| fileId | file_id | String | 文件(夹)ID |
| isMark | is_mark | String | 是否星标 |
| openTime | open_time | Long | 文件(夹)最近打开时间 |
| fileCategory | file_category | String | 文件属性；1：文件；0：文件夹 |
| paths | paths | List\<PathItem\> | 文件(夹)所在的路径；PathItem：file_id(父目录ID)、file_name(父目录名称) |

## 调用示例

```java
UFileBaseRestService ubrs = new UFileBaseRestService();
GetFileInfoRi input = new GetFileInfoRi(accessToken, "1288444975268439877", null);
ProApiResponse<GetFileInfoRo> resp = ubrs.getFileInfo(input);
```
