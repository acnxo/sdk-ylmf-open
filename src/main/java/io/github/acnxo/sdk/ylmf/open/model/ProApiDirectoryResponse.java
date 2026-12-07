package io.github.acnxo.sdk.ylmf.open.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * ProApiDirectoryResponse
 *
 * 获取文件列表 响应数据
 *
 * @author CNXNC
 * @since 20260826
 */
public class ProApiDirectoryResponse<T> extends ProApiResponse<T> {

    /** 当前目录文件数量 */
    @JsonProperty("count")
    private Integer count;

    /** 系统文件夹数量 */
    @JsonProperty("sys_count")
    private Integer sysCount;

    /** 偏移量 */
    @JsonProperty("offset")
    private Integer offset;

    /** 分页量 */
    @JsonProperty("limit")
    private String limit;

    /** 文件的状态，aid 的别名。1 正常，7 删除(回收站)，120 彻底删除 */
    @JsonProperty("aid")
    private Integer aid;

    /** 父目录ID */
    @JsonProperty("cid")
    private Long cid;

    /** 排序，1：升序 0：降序 */
    @JsonProperty("is_asc")
    private Integer isAsc;

    /** 接口原字段 */
    @JsonProperty("min_size")
    private Long minSize;

    /** 接口原字段 */
    @JsonProperty("max_size")
    private Long maxSize;

    /** 接口原字段 */
    @JsonProperty("sys_dir")
    private String sysDir;

    /** 是否返回文件数据 */
    @JsonProperty("hide_data")
    private String hideData;

    /** 是否记录文件夹的打开时间 */
    @JsonProperty("record_open_time")
    private String recordOpenTime;

    /** 是否星标；1：星标；0：未星标 */
    @JsonProperty("star")
    private Integer star;

    /** 一级筛选大分类，1：文档，2：图片，3：音乐，4：视频，5：压缩包，6：应用 */
    @JsonProperty("type")
    private Integer type;

    /** 一级筛选选其他时填写的后缀名 */
    @JsonProperty("suffix")
    private String suffix;

    /** 父目录树 */
    @JsonProperty("path")
    private List<PathItem> path;

    /** 接口原字段 */
    @JsonProperty("cur")
    private Integer cur;

    /** 接口原字段 */
    @JsonProperty("stdir")
    private Integer stdir;

    /** 接口原字段 */
    @JsonProperty("fields")
    private String fields;

    /** 排序 */
    @JsonProperty("order")
    private String order;

    /** 接口原字段 */
    @JsonProperty("fc_mix")
    private Integer fcMix;

    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }

    public Integer getSysCount() {
        return sysCount;
    }

    public void setSysCount(Integer sysCount) {
        this.sysCount = sysCount;
    }

    public Integer getOffset() {
        return offset;
    }

    public void setOffset(Integer offset) {
        this.offset = offset;
    }

    public String getLimit() {
        return limit;
    }

    public void setLimit(String limit) {
        this.limit = limit;
    }

    public Integer getAid() {
        return aid;
    }

    public void setAid(Integer aid) {
        this.aid = aid;
    }

    public Long getCid() {
        return cid;
    }

    public void setCid(Long cid) {
        this.cid = cid;
    }

    public Integer getIsAsc() {
        return isAsc;
    }

    public void setIsAsc(Integer isAsc) {
        this.isAsc = isAsc;
    }

    public Long getMinSize() {
        return minSize;
    }

    public void setMinSize(Long minSize) {
        this.minSize = minSize;
    }

    public Long getMaxSize() {
        return maxSize;
    }

    public void setMaxSize(Long maxSize) {
        this.maxSize = maxSize;
    }

    public String getSysDir() {
        return sysDir;
    }

    public void setSysDir(String sysDir) {
        this.sysDir = sysDir;
    }

    public String getHideData() {
        return hideData;
    }

    public void setHideData(String hideData) {
        this.hideData = hideData;
    }

    public String getRecordOpenTime() {
        return recordOpenTime;
    }

    public void setRecordOpenTime(String recordOpenTime) {
        this.recordOpenTime = recordOpenTime;
    }

    public Integer getStar() {
        return star;
    }

    public void setStar(Integer star) {
        this.star = star;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public String getSuffix() {
        return suffix;
    }

    public void setSuffix(String suffix) {
        this.suffix = suffix;
    }

    public List<PathItem> getPath() {
        return path;
    }

    public void setPath(List<PathItem> path) {
        this.path = path;
    }

    public Integer getCur() {
        return cur;
    }

    public void setCur(Integer cur) {
        this.cur = cur;
    }

    public Integer getStdir() {
        return stdir;
    }

    public void setStdir(Integer stdir) {
        this.stdir = stdir;
    }

    public String getFields() {
        return fields;
    }

    public void setFields(String fields) {
        this.fields = fields;
    }

    public String getOrder() {
        return order;
    }

    public void setOrder(String order) {
        this.order = order;
    }

    public Integer getFcMix() {
        return fcMix;
    }

    public void setFcMix(Integer fcMix) {
        this.fcMix = fcMix;
    }
}
