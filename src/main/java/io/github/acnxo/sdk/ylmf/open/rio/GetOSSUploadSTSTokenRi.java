package io.github.acnxo.sdk.ylmf.open.rio;

import lombok.Data;

/**
 * GetUploadTokenRi
 *
 * @author CNXNC
 * @since 20260821
 */
@Data
public class GetOSSUploadSTSTokenRi {


   /** 115 开放平台 access_token */
   private String accessToken;

   public GetOSSUploadSTSTokenRi(String accessToken) {
      this.accessToken = accessToken;
   }
}
