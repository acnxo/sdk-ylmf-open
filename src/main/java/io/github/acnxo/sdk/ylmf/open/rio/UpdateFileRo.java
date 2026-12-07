package io.github.acnxo.sdk.ylmf.open.rio;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * UpdateFileRo
 *
 * 更新文件名或星标文件 响应数据
 *
 * @author CNXNC
 * @since 20260822
 */
@Data
public class UpdateFileRo {

    /** 新的文件(夹)名字 */
    @JsonProperty("file_name")
    private String fileName;

    /** 文件星标状态 */
    private String star;
}
