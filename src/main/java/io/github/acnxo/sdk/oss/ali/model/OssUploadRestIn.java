package io.github.acnxo.sdk.oss.ali.model;

import com.acanx.annotation.Alpha;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.acnxo.sdk.validator.annotation.Required;
import io.github.acnxo.sdk.ylmf.open.model.CallbackRequest;
import io.github.acnxo.sdk.ylmf.open.model.CallbackVar;
import lombok.Data;

/**
 * UploadRestIn
 *
 * @author CNXNC
 * @since 20261208
 */
@Alpha
@Data
public class OssUploadRestIn {

    /**
     * 上传模式（Single/Multi/Directory）
     *
     * <p>当前链路未消费（HTTP 直传不使用），保留作预留字段：后续批量/目录上传
     * 按模式分流时启用。</p>
     */
    @JsonProperty("upload_mode")
    private String uploadMode;

    @Required(message = "endpoint不能为空")
    private String endpoint;

    @Required(message = "region不能为空")
    private String region;

    @Required(message = "bucket不能为空")
    private String bucket;


    @Required(message = "sk不能为空")
    @JsonProperty("sk")
    private String accessKeySecret;

    @Required(message = "ak不能为空")
    @JsonProperty("ak")
    private String accessKeyId;

    @Required(message = "st(securityToken)不能为空")
    @JsonProperty("st")
    private String securityToken;
    @Required(message = "expiration不能为空")
    private String expiration;



    private String object;

    private String key;

    /**
     *   上传覆盖标识  默认为false
     */
    @Required(message = "flagOverWrite不能为空")
    private Boolean flagOverWrite = false;


    private Integer idx;

    /**
     *  上传后保存的文件名
     */
    private String fileName;

    @Required(message = "filePath不能为空")
    private String filePath;

    private String fileId;

    private String preId;

    @Required(message = "fileSize不能为空")
    private Long fileSize;

    /**
     *  115文件（文件夹的）标识码
     */
    private String fileSha1;

    private String fileSha1Prefix128K;

    private String pickCode;

    private String fileType;

    private Integer topUpload;

    private String signKey;

    private String signCheck;

    private String signVal;

    @Required(message = "endpoint不能为空")
    @JsonProperty("callback")
    private CallbackRequest callback;

    @Required(message = "endpoint不能为空")
    @JsonProperty("callback_var")
    private CallbackVar callbackVar;
}
