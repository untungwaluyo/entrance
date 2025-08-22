package com.microsoft.clarity.models.observers;

import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;
import org.json.JSONObject;

public final class ErrorDisplayFrame extends ObservedEvent {
    private String reason;
    private final ScreenMetadata screenMetadata;

    public ErrorDisplayFrame() {
        this(0, (ScreenMetadata) null, (String) null, 7, (e) null);
    }

    public final String getReason() {
        return this.reason;
    }

    public final ScreenMetadata getScreenMetadata() {
        return this.screenMetadata;
    }

    public final void setReason(String str) {
        k.f(str, "<set-?>");
        this.reason = str;
    }

    public final String toJson() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("timestamp", getTimestamp());
        jSONObject.put("activityName", this.screenMetadata.getName());
        jSONObject.put("activityId", this.screenMetadata.getActivityHashCode());
        jSONObject.put("reason", this.reason);
        String jSONObject2 = jSONObject.toString();
        k.e(jSONObject2, "json.toString()");
        return jSONObject2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ErrorDisplayFrame(long j, ScreenMetadata screenMetadata2, String str, int i6, e eVar) {
        this((i6 & 1) != 0 ? 0 : j, (i6 & 2) != 0 ? new ScreenMetadata("", "", 0) : screenMetadata2, (i6 & 4) != 0 ? "" : str);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ErrorDisplayFrame(long j, ScreenMetadata screenMetadata2, String str) {
        super(j);
        k.f(screenMetadata2, "screenMetadata");
        k.f(str, "reason");
        this.screenMetadata = screenMetadata2;
        this.reason = str;
    }
}
