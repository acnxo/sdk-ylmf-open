package io.github.acnxo.sdk.ylmf.open.dto;

import io.github.acnxo.sdk.ylmf.open.model.CallbackRequest;
import io.github.acnxo.sdk.ylmf.open.model.CallbackVar;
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
