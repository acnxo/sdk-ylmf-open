package io.github.acnxo.sdk.ylmf.open.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * SearchFileItem
 *
 * @author CNXNC
 * @since 20261207
 */
@Data
public class SearchFileItem {

    /** 文件ID */
    @JsonProperty("file_id")
    private String fileId;

    /** 用户ID */
    @JsonProperty("user_id")
    private String userId;

    /** 文件sha1值 */
    private String sha1;

    /** 文件名称 */
    @JsonProperty("file_name")
    private String fileName;

    /** 文件大小 */
    @JsonProperty("file_size")
    private String fileSize;

    /** 上传时间 */
    @JsonProperty("user_ptime")
    private String userPtime;

    /** 更新时间 */
    @JsonProperty("user_utime")
    private String userUtime;

    /** 文件提取码 */
    @JsonProperty("pick_code")
    private String pickCode;

    /** 父目录ID */
    @JsonProperty("parent_id")
    private String parentId;

    /** 文件的状态，aid 的别名。1 正常，7 删除(回收站)，120 彻底删除 */
    @JsonProperty("area_id")
    private String areaId;

    /** 文件是否隐藏。0 未隐藏，1 已隐藏 */
    @JsonProperty("is_private")
    private Integer isPrivate;

    /** 1：文件；0：文件夹 */
    @JsonProperty("file_category")
    private String fileCategory;

    /** 文件后缀 */
    private String ico;
}
