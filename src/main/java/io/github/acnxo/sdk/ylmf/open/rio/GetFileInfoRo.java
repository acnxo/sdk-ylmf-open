package io.github.acnxo.sdk.ylmf.open.rio;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

/**
 * GetFileInfoRo
 *
 * 获取文件(夹)详情 响应数据
 *
 * @author CNXNC
 * @since 20260822
 */
@Data
public class GetFileInfoRo {

    /** 包含文件总数量 */
    private String count;

    /** 文件(夹)总大小 */
    private String size;

    /** 文件(夹)总大小(字节单位) */
    @JsonProperty("size_byte")
    private Integer sizeByte;

    /** 包含文件夹总数量 */
    @JsonProperty("folder_count")
    private String folderCount;

    /** 视频时长；-1：正在统计，其他数值为视频时长的数值(单位秒) */
    @JsonProperty("play_long")
    private Long playLong;

    /** 是否开启展示视频时长 */
    @JsonProperty("show_play_long")
    private Long showPlayLong;

    /** 上传时间 */
    private String ptime;

    /** 修改时间 */
    private String utime;

    /** 文件名 */
    @JsonProperty("file_name")
    private String fileName;

    /** 文件提取码 */
    @JsonProperty("pick_code")
    private String pickCode;

    /** sha1值 */
    private String sha1;

    /** 文件(夹)ID */
    @JsonProperty("file_id")
    private String fileId;

    /** 是否星标 */
    @JsonProperty("is_mark")
    private String isMark;

    /** 文件(夹)最近打开时间 */
    @JsonProperty("open_time")
    private Long openTime;

    /** 文件属性；1：文件；0：文件夹 */
    @JsonProperty("file_category")
    private String fileCategory;

    /** 文件(夹)所在的路径 */
    private List<PathItem> paths;

    @Data
    public static class PathItem {

        /** 父目录ID */
        @JsonProperty("file_id")
        private String fileId;

        /** 父目录名称 */
        @JsonProperty("file_name")
        private String fileName;
    }
}
