package io.github.acnxo.sdk.ylmf.open.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * PathItem
 *
 * 父目录树节点
 *
 * @author CNXNC
 * @since 20260826
 */
public class PathItem {

    /** 父目录文件名称 */
    @JsonProperty("name")
    private String name;

    /** 文件状态 */
    @JsonProperty("aid")
    private String aid;

    /** 目录ID */
    @JsonProperty("cid")
    private String cid;

    /** 父目录ID */
    @JsonProperty("pid")
    private String pid;

    /** 是否加密 */
    @JsonProperty("isp")
    private String isp;

    /** 上一级目录ID */
    @JsonProperty("p_cid")
    private String pCid;

    /** 是否分享 */
    @JsonProperty("iss")
    private String iss;

    /** 接口原字段 */
    @JsonProperty("fv")
    private String fv;

    /** 接口原字段 */
    @JsonProperty("fvs")
    private String fvs;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAid() {
        return aid;
    }

    public void setAid(String aid) {
        this.aid = aid;
    }

    public String getCid() {
        return cid;
    }

    public void setCid(String cid) {
        this.cid = cid;
    }

    public String getPid() {
        return pid;
    }

    public void setPid(String pid) {
        this.pid = pid;
    }

    public String getIsp() {
        return isp;
    }

    public void setIsp(String isp) {
        this.isp = isp;
    }

    public String getPCid() {
        return pCid;
    }

    public void setPCid(String pCid) {
        this.pCid = pCid;
    }

    public String getIss() {
        return iss;
    }

    public void setIss(String iss) {
        this.iss = iss;
    }

    public String getFv() {
        return fv;
    }

    public void setFv(String fv) {
        this.fv = fv;
    }

    public String getFvs() {
        return fvs;
    }

    public void setFvs(String fvs) {
        this.fvs = fvs;
    }

    @Override
    public String toString() {
        return "PathItem{" +
                "name='" + name + '\'' +
                ", aid='" + aid + '\'' +
                ", cid='" + cid + '\'' +
                ", pid='" + pid + '\'' +
                ", isp='" + isp + '\'' +
                ", pCid='" + pCid + '\'' +
                ", iss='" + iss + '\'' +
                ", fv='" + fv + '\'' +
                ", fvs='" + fvs + '\'' +
                '}';
    }
}
