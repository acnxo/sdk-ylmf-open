package io.github.cnxnc.sdk.ylmf.dto;

import io.github.cnxnc.sdk.ylmf.model.CallbackRequest;
import io.github.cnxnc.sdk.ylmf.model.CallbackVar;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Callback
 *
 * @author CNXNC
 * @since 20251028
 */
public class CallbackMeta {

    @JsonProperty("callback")
    private CallbackRequest callback;

    @JsonProperty("callback_var")
    private CallbackVar callbackVar;

    public CallbackRequest getCallback() {
        return callback;
    }

    public void setCallback(CallbackRequest callback) {
        this.callback = callback;
    }

    public CallbackVar getCallbackVar() {
        return callbackVar;
    }

    public void setCallbackVar(CallbackVar callbackVar) {
        this.callbackVar = callbackVar;
    }

    @Override
    public String toString() {
        return "CallbackMeta{" +
                "callback=" + callback +
                ", callbackVar=" + callbackVar +
                '}';
    }
}
