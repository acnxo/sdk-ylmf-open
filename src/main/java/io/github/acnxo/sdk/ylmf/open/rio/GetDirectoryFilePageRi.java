package io.github.acnxo.sdk.ylmf.open.rio;

import java.util.Objects;

/**
 * GetDirectoryFilePageRi
 *
 * @author CNXNC
 * @since 20260818
 */
public class GetDirectoryFilePageRi {


    /** 115 开放平台 access_token */
    private String accessToken;

    /*************************************  以下为查询参数 **************************************************/

    /** 目录ID，对应 parent_id */
    private String cid;

    /** 文件类型；1.文档；2.图片；3.音乐；4.视频；5.压缩；6.应用；7.书籍 */
    private String type;

    /** 查询数量，默认 20，最大 1150 */
    private String limit;

    /** 查询起始位，默认 0 */
    private String offset;

    /** 文件后缀名 */
    private String suffix;

    /** 排序，1：升序 0：降序 */
    private String asc;

    /** 排序字段，file_name：文件名；file_size：文件大小；user_utime：更新时间；file_type：文件类型 */
    private String o;

    /** 筛选文件时，是否显示文件夹；1:要展示文件夹 0 不展示 */
    private String stdir;

    /** 筛选星标文件，1:是 0 全部 */
    private String star;

    /** 是否只显示当前文件夹内文件 */
    private String cur;

    /** 是否显示目录；0 或 1，默认为 0 */
    private String showDir;

    /*************************************  以上为查询参数 **************************************************/

//    @Deprecated
//    private Map<String, String> params;

//    @Deprecated
//    private ListDirectoryFilesParam listDirectoryFilesParam;


    public GetDirectoryFilePageRi() {

    }


    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getCid() {
        return cid;
    }

    public void setCid(String cid) {
        this.cid = cid;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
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

    public String getSuffix() {
        return suffix;
    }

    public void setSuffix(String suffix) {
        this.suffix = suffix;
    }

    public String getAsc() {
        return asc;
    }

    public void setAsc(String asc) {
        this.asc = asc;
    }

    public String getO() {
        return o;
    }

    public void setO(String o) {
        this.o = o;
    }

    public String getStdir() {
        return stdir;
    }

    public void setStdir(String stdir) {
        this.stdir = stdir;
    }

    public String getStar() {
        return star;
    }

    public void setStar(String star) {
        this.star = star;
    }

    public String getCur() {
        return cur;
    }

    public void setCur(String cur) {
        this.cur = cur;
    }

    public String getShowDir() {
        return showDir;
    }

    public void setShowDir(String showDir) {
        this.showDir = showDir;
    }

    @Override
    public String toString() {
        return "GetDirectoryFilePageRi(accessToken=" + accessToken
                + ", cid=" + cid
                + ", type=" + type
                + ", limit=" + limit
                + ", offset=" + offset
                + ", suffix=" + suffix
                + ", asc=" + asc
                + ", o=" + o
                + ", stdir=" + stdir
                + ", star=" + star
                + ", cur=" + cur
                + ", showDir=" + showDir
                + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof GetDirectoryFilePageRi)) {
            return false;
        }
        GetDirectoryFilePageRi other = (GetDirectoryFilePageRi) o;
        if (!other.canEqual(this)) {
            return false;
        }
        return Objects.equals(this.accessToken, other.accessToken)
                && Objects.equals(this.cid, other.cid)
                && Objects.equals(this.type, other.type)
                && Objects.equals(this.limit, other.limit)
                && Objects.equals(this.offset, other.offset)
                && Objects.equals(this.suffix, other.suffix)
                && Objects.equals(this.asc, other.asc)
                && Objects.equals(this.o, other.o)
                && Objects.equals(this.stdir, other.stdir)
                && Objects.equals(this.star, other.star)
                && Objects.equals(this.cur, other.cur)
                && Objects.equals(this.showDir, other.showDir);
    }

    protected boolean canEqual(Object other) {
        return other instanceof GetDirectoryFilePageRi;
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                this.accessToken,
                this.cid,
                this.type,
                this.limit,
                this.offset,
                this.suffix,
                this.asc,
                this.o,
                this.stdir,
                this.star,
                this.cur,
                this.showDir);
    }
}
