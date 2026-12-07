package io.github.acnxo.sdk.ylmf.open.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * FileLabel
 *
 * 文件标签
 *
 * @author CNXNC
 * @since 20260826
 */
public class FileLabel {

    /** 文件标签ID */
    @JsonProperty("id")
    private String id;

    /** 文件标签名称 */
    @JsonProperty("name")
    private String name;

    /** 文件标签排序 */
    @JsonProperty("sort")
    private String sort;

    /** 文件标签颜色 */
    @JsonProperty("color")
    private String color;

    /** 文件标签类型；0：最近使用；1：非最近使用；2：为默认标签 */
    @JsonProperty("is_default")
    private Integer isDefault;

    /** 文件标签更新时间 */
    @JsonProperty("update_time")
    private Integer updateTime;

    /** 文件标签创建时间 */
    @JsonProperty("create_time")
    private Integer createTime;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSort() {
        return sort;
    }

    public void setSort(String sort) {
        this.sort = sort;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Integer getIsDefault() {
        return isDefault;
    }

    public void setIsDefault(Integer isDefault) {
        this.isDefault = isDefault;
    }

    public Integer getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Integer updateTime) {
        this.updateTime = updateTime;
    }

    public Integer getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Integer createTime) {
        this.createTime = createTime;
    }
}
