package io.github.acnxo.sdk.ylmf.open.rio;

import java.util.Objects;

/**
 * GetUploadTokenRi
 *
 * @author CNXNC
 * @since 20260821
 */
public class GetOSSUploadSTSTokenRi {


   /** 115 开放平台 access_token */
   private String accessToken;

   public GetOSSUploadSTSTokenRi(String accessToken) {
      this.accessToken = accessToken;
   }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    @Override
    public String toString() {
        return "GetOSSUploadSTSTokenRi(accessToken=" + accessToken + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof GetOSSUploadSTSTokenRi)) {
            return false;
        }
        GetOSSUploadSTSTokenRi other = (GetOSSUploadSTSTokenRi) o;
        if (!other.canEqual(this)) {
            return false;
        }
        return Objects.equals(this.accessToken, other.accessToken);
    }

    protected boolean canEqual(Object other) {
        return other instanceof GetOSSUploadSTSTokenRi;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.accessToken);
    }
}
