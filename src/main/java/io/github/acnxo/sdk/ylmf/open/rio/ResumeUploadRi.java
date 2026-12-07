package io.github.acnxo.sdk.ylmf.open.rio;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * ResumeUploadRi（断点续传上传续传调度请求）
 *
 * <p>对应 115Open 接口 {@code POST /open/upload/resume}（断点续传上传续传调度接口）。
 * 上传中断后，携带首次 {@code /open/upload/init} 返回的 {@code pick_code}（上传任务 key）
 * 重新调度，返回续传用的 {@code bucket}/{@code object}/{@code callback}，随后继续
 * 向同一 object 直传剩余内容（整对象覆盖写）。</p>
 *
 * <p>接口文档：<a href="https://www.yuque.com/115yun/open/tzvi9sbcg59msddz">断点续传</a>
 * </p>
 *
 * @author CNXNC
 * @since 20260829
 */
public class ResumeUploadRi {

    /**
     * 访问令牌（Authorization: Bearer）
     */
    private String accessToken;

    /**
     * 文件大小（字节），必填
     */
    @JsonProperty("file_size")
    private Long fileSize;

    /**
     * 文件上传目标目录 ID；请求体拼接为 {@code U_1_<directoryId>}
     */
    private String directoryId;

    /**
     * 文件 sha1 值（与 init 时一致），必填
     */
    @JsonProperty("fileid")
    private String fileId;

    /**
     * 上传任务 key（init 返回的 pick_code 字段），必填；续传依据
     */
    @JsonProperty("pick_code")
    private String pickCode;

    public ResumeUploadRi() {
    }

    public ResumeUploadRi(String accessToken, Long fileSize, String directoryId, String fileId, String pickCode) {
        this.accessToken = accessToken;
        this.fileSize = fileSize;
        this.directoryId = directoryId;
        this.fileId = fileId;
        this.pickCode = pickCode;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public Long getFileSize() {
        return fileSize;
    }

    public void setFileSize(Long fileSize) {
        this.fileSize = fileSize;
    }

    public String getDirectoryId() {
        return directoryId;
    }

    public void setDirectoryId(String directoryId) {
        this.directoryId = directoryId;
    }

    public String getFileId() {
        return fileId;
    }

    public void setFileId(String fileId) {
        this.fileId = fileId;
    }

    public String getPickCode() {
        return pickCode;
    }

    public void setPickCode(String pickCode) {
        this.pickCode = pickCode;
    }
}
