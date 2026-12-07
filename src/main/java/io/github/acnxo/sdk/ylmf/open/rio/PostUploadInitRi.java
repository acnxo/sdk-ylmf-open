package io.github.acnxo.sdk.ylmf.open.rio;

import io.github.acnxo.sdk.ylmf.open.dto.PendingFileMeta;

public class PostUploadInitRi {
    private  String accessToken;
    private  PendingFileMeta ufm;
    private  String directoryId;

    public PostUploadInitRi(String accessToken, PendingFileMeta ufm, String directoryId) {
        this.accessToken = accessToken;
        this.ufm = ufm;
        this.directoryId = directoryId;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getDirectoryId() {
        return directoryId;
    }

    public void setDirectoryId(String directoryId) {
        this.directoryId = directoryId;
    }

    public PendingFileMeta getUfm() {
        return ufm;
    }

    public void setUfm(PendingFileMeta ufm) {
        this.ufm = ufm;
    }
}