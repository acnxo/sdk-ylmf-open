package io.github.acnxo.sdk.ylmf.open.model;

import io.github.acnxo.sdk.validator.annotation.Required;
import lombok.Data;

/**
 * STSTokenRequest
 *
 * @author CNXNC
 * @since 20261210
 */
@Data
public class STSTokenRequest {

    @Required(message = "accessToken不能为空")
    private String accessToken;

}
