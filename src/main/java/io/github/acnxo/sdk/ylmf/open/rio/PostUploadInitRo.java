package io.github.acnxo.sdk.ylmf.open.rio;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * PostUploadInitRo
 *
 * 上传初始化（{@code POST /open/upload/init}）与断点续传调度（{@code POST /open/upload/resume}）的响应对象。
 *
 * <p><a href="https://www.yuque.com/115yun/open/ul4mrauo5i2uza0q">115OpenAPI 文件上传</a></p>
 *
 * @author CNXNC
 * @since 20251210
 */
public class PostUploadInitRo {
    /**
     *   上传状态；1：非秒传；2：秒传
     */
    private Integer status;

    /**
     *  本次计算的sha1标识（二次认证 ）
     */
    @JsonProperty("sign_key")
    private String signKey;

    /**
     *  本次计算本地文件sha1区间范围（二次认证)
     */
    @JsonProperty("sign_check")
    private String signCheck;

    /**
     *   该字段的类型是动态的，可能是List，也可能是Callback对象，处理时需要动态处理
     */
    private Object callback;

    @JsonProperty("pick_code")
    private String pickCode;

    private String bucket;

    private String object;

    private String target;

    /**
     *  秒传成功返回的新增文件ID
     */
    @JsonProperty("file_id")
    private String fileId;

    public PostUploadInitRo() {
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getSignKey() {
        return signKey;
    }

    public void setSignKey(String signKey) {
        this.signKey = signKey;
    }

    public String getSignCheck() {
        return signCheck;
    }

    public void setSignCheck(String signCheck) {
        this.signCheck = signCheck;
    }

    public Object getCallback() {
        return callback;
    }

    public void setCallback(Object callback) {
        this.callback = callback;
    }


    public String getPickCode() {
        return pickCode;
    }

    public void setPickCode(String pickCode) {
        this.pickCode = pickCode;
    }

    public String getBucket() {
        return bucket;
    }

    public void setBucket(String bucket) {
        this.bucket = bucket;
    }

    public String getObject() {
        return object;
    }

    public void setObject(String object) {
        this.object = object;
    }


    public String getTarget() {
        return target;
    }

    public void setTarget(String target) {
        this.target = target;
    }

    public String getFileId() {
        return fileId;
    }

    public void setFileId(String fileId) {
        this.fileId = fileId;
    }

    @Override
    public String toString() {
        return "PostUploadInitRo{" +
                "status=" + status +
                ", signKey='" + signKey + '\'' +
                ", signCheck='" + signCheck + '\'' +
                ", callback=" + callback +
                ", pickCode='" + pickCode + '\'' +
                ", bucket='" + bucket + '\'' +
                ", object='" + object + '\'' +
                ", target='" + target + '\'' +
                ", fileId='" + fileId + '\'' +
                '}';
    }
}
