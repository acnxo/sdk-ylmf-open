package io.github.acnxo.sdk.ylmf.open.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * Callback
 *
 * @author CNXNC
 * @since 20260823
 */
public class Callback {

    @JsonProperty("callback")
    private String callback;

    @JsonProperty("callback_var")
    private String callbackVar;


    public String getCallback() {
        return callback;
    }

    public void setCallback(String callback) {
        this.callback = callback;
    }

    public String getCallbackVar() {
        return callbackVar;
    }

    public void setCallbackVar(String callbackVar) {
        this.callbackVar = callbackVar;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Callback callback1)) return false;
        return Objects.equals(getCallback(), callback1.getCallback()) && Objects.equals(getCallbackVar(), callback1.getCallbackVar());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getCallback(), getCallbackVar());
    }

    @Override
    public String toString() {
        return "Callback{" +
                "callback='" + callback + '\'' +
                ", callbackVar='" + callbackVar + '\'' +
                '}';
    }
}
