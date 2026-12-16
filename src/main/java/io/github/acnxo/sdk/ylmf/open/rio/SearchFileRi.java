package io.github.acnxo.sdk.ylmf.open.rio;

import java.util.Objects;

/**
 * SearchFileRi
 *
 * 根据文件名搜索文件(夹)入参
 *
 * @author CNXNC
 * @since 20260822
 */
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

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getSearchValue() {
        return searchValue;
    }

    public void setSearchValue(String searchValue) {
        this.searchValue = searchValue;
    }

    public String getLimit() {
        return limit;
    }

    public void setLimit(String limit) {
        this.limit = limit;
    }

    public String getOffset() {
        return offset;
    }

    public void setOffset(String offset) {
        this.offset = offset;
    }

    public String getFileLabel() {
        return fileLabel;
    }

    public void setFileLabel(String fileLabel) {
        this.fileLabel = fileLabel;
    }

    public String getCid() {
        return cid;
    }

    public void setCid(String cid) {
        this.cid = cid;
    }

    public String getGteDay() {
        return gteDay;
    }

    public void setGteDay(String gteDay) {
        this.gteDay = gteDay;
    }

    public String getLteDay() {
        return lteDay;
    }

    public void setLteDay(String lteDay) {
        this.lteDay = lteDay;
    }

    public String getFc() {
        return fc;
    }

    public void setFc(String fc) {
        this.fc = fc;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getSuffix() {
        return suffix;
    }

    public void setSuffix(String suffix) {
        this.suffix = suffix;
    }

    @Override
    public String toString() {
        return "SearchFileRi(accessToken=" + accessToken
                + ", searchValue=" + searchValue
                + ", limit=" + limit
                + ", offset=" + offset
                + ", fileLabel=" + fileLabel
                + ", cid=" + cid
                + ", gteDay=" + gteDay
                + ", lteDay=" + lteDay
                + ", fc=" + fc
                + ", type=" + type
                + ", suffix=" + suffix
                + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof SearchFileRi)) {
            return false;
        }
        SearchFileRi other = (SearchFileRi) o;
        if (!other.canEqual(this)) {
            return false;
        }
        return Objects.equals(this.accessToken, other.accessToken)
                && Objects.equals(this.searchValue, other.searchValue)
                && Objects.equals(this.limit, other.limit)
                && Objects.equals(this.offset, other.offset)
                && Objects.equals(this.fileLabel, other.fileLabel)
                && Objects.equals(this.cid, other.cid)
                && Objects.equals(this.gteDay, other.gteDay)
                && Objects.equals(this.lteDay, other.lteDay)
                && Objects.equals(this.fc, other.fc)
                && Objects.equals(this.type, other.type)
                && Objects.equals(this.suffix, other.suffix);
    }

    protected boolean canEqual(Object other) {
        return other instanceof SearchFileRi;
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                this.accessToken,
                this.searchValue,
                this.limit,
                this.offset,
                this.fileLabel,
                this.cid,
                this.gteDay,
                this.lteDay,
                this.fc,
                this.type,
                this.suffix);
    }
}
