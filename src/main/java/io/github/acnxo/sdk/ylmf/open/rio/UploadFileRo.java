package io.github.acnxo.sdk.ylmf.open.rio;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * UploadFileRo
 *
 * 文件上传 响应数据
 *
 * @author CNXNC
 * @since 20260822
 */
@Data
public class UploadFileRo {

    /** 文件提取码 */
    @JsonProperty("pick_code")
    private String pickCode;

    /** 文件大小（字节） */
    @JsonProperty("file_size")
    private Long fileSize;

    /** 文件ID */
    @JsonProperty("file_id")
    private String fileId;

    /** 缩略图URL（可能为空） */
    @JsonProperty("thumb_url")
    private String thumbUrl;

    /** 文件SHA1值 */
    private String sha1;

    /** 账号ID */
    private Integer aid;

    /** 文件名 */
    @JsonProperty("file_name")
    private String fileName;

    /** 目录ID */
    private String cid;

    /** 是否视频（0：否，1：是） */
    @JsonProperty("is_video")
    private Integer isVideo;
}
