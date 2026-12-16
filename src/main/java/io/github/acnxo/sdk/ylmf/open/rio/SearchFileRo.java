package io.github.acnxo.sdk.ylmf.open.rio;

import io.github.acnxo.sdk.ylmf.open.model.SearchFileItem;

import java.util.List;
import java.util.Objects;

/**
 * SearchFileRo
 *
 * 文件搜索 响应数据
 *
 * @author CNXNC
 * @since 20260822
 */
public class SearchFileRo {

    /** 搜索符合条件的文件(夹)总数 */
    private Integer count;

    /** 文件(夹)列表 */
    private List<SearchFileItem> data;

    /** 分页获取值 */
    private Integer limit;

    /** 偏移值 */
    private Integer offset;

    public SearchFileRo() {
    }

    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }

    public List<SearchFileItem> getData() {
        return data;
    }

    public void setData(List<SearchFileItem> data) {
        this.data = data;
    }

    public Integer getLimit() {
        return limit;
    }

    public void setLimit(Integer limit) {
        this.limit = limit;
    }

    public Integer getOffset() {
        return offset;
    }

    public void setOffset(Integer offset) {
        this.offset = offset;
    }

    @Override
    public String toString() {
        return "SearchFileRo(count=" + count
                + ", data=" + data
                + ", limit=" + limit
                + ", offset=" + offset
                + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof SearchFileRo)) {
            return false;
        }
        SearchFileRo other = (SearchFileRo) o;
        if (!other.canEqual(this)) {
            return false;
        }
        return Objects.equals(this.count, other.count)
                && Objects.equals(this.data, other.data)
                && Objects.equals(this.limit, other.limit)
                && Objects.equals(this.offset, other.offset);
    }

    protected boolean canEqual(Object other) {
        return other instanceof SearchFileRo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                this.count,
                this.data,
                this.limit,
                this.offset);
    }
}
