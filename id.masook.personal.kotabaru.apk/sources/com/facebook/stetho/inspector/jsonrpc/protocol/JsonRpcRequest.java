package com.facebook.stetho.inspector.jsonrpc.protocol;

import com.facebook.stetho.json.annotation.JsonProperty;
import org.json.JSONObject;

public class JsonRpcRequest {
    @JsonProperty

    /* renamed from: id  reason: collision with root package name */
    public Long f9308id;
    @JsonProperty(required = true)
    public String method;
    @JsonProperty
    public JSONObject params;

    public JsonRpcRequest() {
    }

    public JsonRpcRequest(Long l5, String str, JSONObject jSONObject) {
        this.f9308id = l5;
        this.method = str;
        this.params = jSONObject;
    }
}
