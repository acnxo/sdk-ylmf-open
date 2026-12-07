package io.github.acnxo.sdk.ylmf.open.rio;

import lombok.Data;

/**
 * SearchFileRi
 *
 * 根据文件名搜索文件(夹)入参
 *
 * @author CNXNC
 * @since 20260822
 */
@Data
public class SearchFileRi {

    /** 115 开放平台 access_token */
    private String accessToken;

    /** 查找关键字 */
    private String searchValue;

    /** 单页记录数，默认 20，offset+limit 最大不超过 10000 */
    private String limit;

    /** 数据显示偏移量 */
    private String offset;

    /** 文件标签搜索 */
    private String fileLabel;

    /** 目标目录 cid=-1 时，表示不返回列表任何内容 */
    private String cid;

    /** 搜索结果匹配的开始时间；格式：2020-11-19 */
    private String gteDay;

    /** 搜索结果匹配的结束时间；格式：2020-11-20 */
    private String lteDay;

    /** 只显示文件或文件夹。1 只显示文件夹，2 只显示文件 */
    private String fc;

    /** 一级筛选大分类，1：文档，2：图片，3：音乐，4：视频，5：压缩包，6：应用 */
    private String type;

    /** 一级筛选选其他时填写的后缀名 */
    private String suffix;

    public SearchFileRi() {
    }

    public SearchFileRi(String accessToken, String searchValue, String limit, String offset,
                        String fileLabel, String cid, String gteDay, String lteDay,
                        String fc, String type, String suffix) {
        this.accessToken = accessToken;
        this.searchValue = searchValue;
        this.limit = limit;
        this.offset = offset;
        this.fileLabel = fileLabel;
        this.cid = cid;
        this.gteDay = gteDay;
        this.lteDay = lteDay;
        this.fc = fc;
        this.type = type;
        this.suffix = suffix;
    }
}
