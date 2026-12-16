# UserBaseRestService.getUserInfo

> 接口：`src/main/java/io/github/acnxo/sdk/ylmf/open/service/UserBaseRestService.java`
>
> 实现类：`src/main/java/io/github/acnxo/sdk/ylmf/open/service/impl/UserBaseRestServiceImpl.java`

## 方法签名

```java
public ProApiResponse<GetUserInfoRo> getUserInfo(GetUserInfoRi input)
```

## 基本信息

| 项 | 值 |
|---|---|
| 对应端点 | `YlmfEndpoint.URL_OPEN_USER_INFO` |
| Method | GET |
| Path | `https://proapi.115.com/open/user/info` |
| 协议文档 | [UserInfo](https://www.yuque.com/115yun/open) |

## 请求参数

入参类：`io.github.acnxo.sdk.ylmf.open.rio.GetUserInfoRi`（普通类，`@Data`，提供无参/全参构造器）

| 入参字段 | 访问方法 | 是否必须 | 说明 |
|---|---|---|---|
| accessToken | `getAccessToken()` | 是 | 115 开放平台 access_token |

### Headers

| 参数名称 | 参数值 |
|---|---|
| Authorization | `Bearer ` + input.getAccessToken() |

无 Query/Body 参数。

## 返回数据

`ProApiResponse<GetUserInfoRo>`（`io.github.acnxo.sdk.ylmf.open.rio.GetUserInfoRo`）

| 字段 | JSON 字段 | 类型 | 说明 |
|---|---|---|---|
| state | state | Boolean | 接口状态；true 正常 / false 异常 |
| code | code | Integer | 异常码 |
| message | message | String | 异常信息 |
| data | data | GetUserInfoRo | 用户空间和 vip 信息 |

`GetUserInfoRo`：

| 字段 | JSON 字段 | 类型 | 说明 |
|---|---|---|---|
| userId | user_id | Long | 用户ID |
| userName | user_name | String | 用户名称 |
| userFaceS | user_face_s | String | 小尺寸用户头像 |
| userFaceM | user_face_m | String | 中尺寸用户头像 |
| userFaceL | user_face_l | String | 大尺寸用户头像 |
| rtSpaceInfo | rt_space_info | Object | 用户空间信息 |
| allTotal | all_total | SpaceInfo | 用户总空间 |
| allRemain | all_remain | SpaceInfo | 用户剩余空间 |
| allUse | all_use | SpaceInfo | 用户已使用空间 |
| vipInfo | vip_info | VipInfo | 用户 vip 等级信息 |

`SpaceInfo`：`size`(Integer，空间大小(字节))、`sizeFormat`(size_format，String，空间大小(格式化))

`VipInfo`：`levelName`(level_name，String，vip 等级名称)、`expire`(Long，过期时间戳)

## 调用示例

```java
UserBaseRestService ubrs = new UserBaseRestServiceImpl();
GetUserInfoRi input = new GetUserInfoRi(accessToken);
ProApiResponse<GetUserInfoRo> resp = ubrs.getUserInfo(input);
GetUserInfoRo data = resp.getData();
```
