# UFileBaseRestService.addFolder

> 实现类：`src/main/java/io/github/acnxo/sdk/ylmf/open/service/impl/UFileBaseRestService.java`

## 方法签名

```java
public ProApiResponse<AddFolderRo> addFolder(AddFolderRi input)
```

## 基本信息

| 项 | 值 |
|---|---|
| 对应端点 | `YlmfEndpoint.URL_OPEN_FOLDER_ADD` |
| Method | POST |
| Path | `https://proapi.115.com/open/folder/add` |
| 协议文档 | [09-folder-add](https://www.yuque.com/115yun/open) |

## 请求参数

入参类：`io.github.acnxo.sdk.ylmf.open.rio.AddFolderRi`（普通类，`@Data`，提供无参/全参构造器）

| 入参字段 | Body 参数 | 是否必须 | 说明 |
|---|---|---|---|
| accessToken | -（Header） | 是 | 115 开放平台 access_token |
| pid | pid | 是 | 新建文件夹所在的父目录ID (根目录的ID为 0) |
| fileName | file_name | 是 | 新建文件夹名称，限制 255 个字符 |

### Headers

| 参数名称 | 参数值 |
|---|---|
| Content-Type | application/x-www-form-urlencoded |
| Authorization | `Bearer ` + accessToken |

### Body（application/x-www-form-urlencoded）

| 参数名称 | 取值来源 |
|---|---|
| pid | `input.pid()` |
| file_name | `input.fileName()` |

## 返回数据

`ProApiResponse<AddFolderRo>`（`io.github.acnxo.sdk.ylmf.open.rio.AddFolderRo`）

| 字段 | JSON 字段 | 类型 | 说明 |
|---|---|---|---|
| fileName | file_name | String | 新建的文件夹名称 |
| fileId | file_id | String | 新建的文件夹ID |

## 调用示例

```java
UFileBaseRestService ubrs = new UFileBaseRestService();
AddFolderRi input = new AddFolderRi(accessToken, "0", "新建文件夹名称");
ProApiResponse<AddFolderRo> resp = ubrs.addFolder(input);
```
