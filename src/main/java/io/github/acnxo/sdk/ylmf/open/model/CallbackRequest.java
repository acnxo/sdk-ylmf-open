package io.github.acnxo.sdk.ylmf.open.model;

/**
 * CallbackRequest
 *
 * @author CNXNC
 * @since 20251029
 */
public class CallbackRequest {

    private String callbackUrl;

    private String callbackBody;


    public String getCallbackUrl() {
        return callbackUrl;
    }

    public void setCallbackUrl(String callbackUrl) {
        this.callbackUrl = callbackUrl;
    }

    public String getCallbackBody() {
        return callbackBody;
    }

    public void setCallbackBody(String callbackBody) {
        this.callbackBody = callbackBody;
    }


    @Override
    public String toString() {
        return "CallbackRequest{" +
                "callbackUrl='" + callbackUrl + '\'' +
                ", callbackBody='" + callbackBody + '\'' +
                '}';
    }
}
