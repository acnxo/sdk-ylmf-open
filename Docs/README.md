# Docs

本目录存放 `sdk-ylmf-open`（115网盘开放平台 OpenAPI 软件开发工具包）的项目文档。

## 目录说明

| 文档 | 说明 |
|------|------|
| README.md | 本文档，文档索引与参考链接 |
| SDK/OssYlmf/ | 各 REST 服务接口的本地实现文档（方法签名、参数、返回、端点） |

## SDK 接口文档

| 文档 | 对应实现 |
|------|----------|
| [AuthBaseRestService.refreshToken.md](SDK/OssYlmf/AuthBaseRestService.refreshToken.md) | 刷新 access_token |
| [UserBaseRestService.getUserInfo.md](SDK/OssYlmf/UserBaseRestService.getUserInfo.md) | 获取用户信息 |
| [UFileBaseRestService.getDirectoryFilePage.md](SDK/OssYlmf/UFileBaseRestService.getDirectoryFilePage.md) | 获取文件（夹）列表 |
| [UFileBaseRestService.getFileInfo.md](SDK/OssYlmf/UFileBaseRestService.getFileInfo.md) | 获取文件（夹）详情 |
| [UFileBaseRestService.postFileInfo.md](SDK/OssYlmf/UFileBaseRestService.postFileInfo.md) | 获取文件（夹）详情（POST） |
| [UFileBaseRestService.searchFile.md](SDK/OssYlmf/UFileBaseRestService.searchFile.md) | 文件搜索 |
| [UFileBaseRestService.addFolder.md](SDK/OssYlmf/UFileBaseRestService.addFolder.md) | 新建文件夹 |
| [UFileBaseRestService.copyFiles.md](SDK/OssYlmf/UFileBaseRestService.copyFiles.md) | 文件复制 |
| [UFileBaseRestService.moveFiles.md](SDK/OssYlmf/UFileBaseRestService.moveFiles.md) | 文件移动 |
| [UFileBaseRestService.deleteFiles.md](SDK/OssYlmf/UFileBaseRestService.deleteFiles.md) | 文件删除 |
| [UFileBaseRestService.updateFile.md](SDK/OssYlmf/UFileBaseRestService.updateFile.md) | 文件（夹）更新 |
| [UFileBaseRestService.getFileDownloadUrl.md](SDK/OssYlmf/UFileBaseRestService.getFileDownloadUrl.md) | 获取文件下载地址 |
| [UploadBaseRestService.getOSSUploadSTSToken.md](SDK/OssYlmf/UploadBaseRestService.getOSSUploadSTSToken.md) | 获取 OSS 上传 STS Token |
| [UploadBaseRestService.postUploadInit.md](SDK/OssYlmf/UploadBaseRestService.postUploadInit.md) | 上传初始化 |
| [UploadBaseRestService.resumeUpload.md](SDK/OssYlmf/UploadBaseRestService.resumeUpload.md) | 断点续传调度 |

> 后续接入 115 网盘开放平台其他能力时，可在本目录补充对应设计文档。

## 参考文档

- [115网盘开放平台 OpenAPI 文档](https://www.yuque.com/115yun/open)
