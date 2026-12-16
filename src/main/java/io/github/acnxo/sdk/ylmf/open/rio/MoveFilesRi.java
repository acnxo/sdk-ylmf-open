package io.github.acnxo.sdk.ylmf.open.rio;

import java.util.List;
import java.util.Objects;

public final class MoveFilesRi {
    /** 115 开放平台 access_token */
    private final String accessToken;
    /** 需要移动的文件(夹)ID列表 */
    private final List<String> fileIdList;
    /** 要移动所在的目录ID，根目录为 0 */
    private final String cid;

    public MoveFilesRi(String accessToken, List<String> fileIdList, String cid) {
        this.accessToken = accessToken;
        this.fileIdList = fileIdList;
        this.cid = cid;
    }

    public String accessToken() {
        return accessToken;
    }

    public List<String> fileIdList() {
        return fileIdList;
    }

    public String cid() {
        return cid;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (MoveFilesRi) obj;
        return Objects.equals(this.accessToken, that.accessToken) &&
                Objects.equals(this.fileIdList, that.fileIdList) &&
                Objects.equals(this.cid, that.cid);
    }

    @Override
    public int hashCode() {
        return Objects.hash(accessToken, fileIdList, cid);
    }

    @Override
    public String toString() {
        return "MoveFilesRi[" +
                "accessToken=" + accessToken + ", " +
                "fileIdList=" + fileIdList + ", " +
                "cid=" + cid + ']';
    }

}