package io.github.acnxo.sdk.ylmf.open.rio;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * AddFolderRo
 *
 * 新建文件夹 响应数据
 *
 * @author CNXNC
 * @since 20260822
 */
@Data
public class AddFolderRo {

    /** 新建的文件夹名称 */
    @JsonProperty("file_name")
    private String fileName;

    /** 新建的文件夹ID */
    @JsonProperty("file_id")
    private String fileId;
}
