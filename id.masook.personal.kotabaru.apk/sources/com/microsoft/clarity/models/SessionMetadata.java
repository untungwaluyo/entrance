package com.microsoft.clarity.models;

import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;
import org.json.JSONObject;

public final class SessionMetadata {
    public static final Companion Companion = new Companion((e) null);
    private final String ingestUrl;
    private Long lastUploadedPayloadTimestamp;
    private boolean leanSession;
    private final int localStorageVersion;
    private final String projectId;
    private final String sessionId;
    private final long timestamp;
    private String userId;
    private final String version;

    public static final class Companion {
        public /* synthetic */ Companion(e eVar) {
            this();
        }

        public final SessionMetadata fromJson(String str) {
            k.f(str, "serialized");
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("version");
            k.e(string, "json.getString(\"version\")");
            String string2 = jSONObject.getString("projectId");
            k.e(string2, "json.getString(\"projectId\")");
            String string3 = jSONObject.getString("userId");
            k.e(string3, "json.getString(\"userId\")");
            String string4 = jSONObject.getString("sessionId");
            k.e(string4, "json.getString(\"sessionId\")");
            long j = jSONObject.getLong("timestamp");
            int i6 = jSONObject.getInt("localStorageVersion");
            boolean z9 = jSONObject.getBoolean("leanSession");
            String string5 = jSONObject.getString("ingestUrl");
            k.e(string5, "json.getString(\"ingestUrl\")");
            long optLong = jSONObject.optLong("lastUploadedPayloadTimestamp");
            Long valueOf = Long.valueOf(optLong);
            if (optLong <= 0) {
                valueOf = null;
            }
            return new SessionMetadata(string, string2, string3, string4, j, i6, z9, string5, valueOf);
        }

        private Companion() {
        }
    }

    public SessionMetadata(String str, String str2, String str3, String str4, long j, int i6, boolean z9, String str5, Long l5) {
        k.f(str, "version");
        k.f(str2, "projectId");
        k.f(str3, "userId");
        k.f(str4, "sessionId");
        k.f(str5, "ingestUrl");
        this.version = str;
        this.projectId = str2;
        this.userId = str3;
        this.sessionId = str4;
        this.timestamp = j;
        this.localStorageVersion = i6;
        this.leanSession = z9;
        this.ingestUrl = str5;
        this.lastUploadedPayloadTimestamp = l5;
    }

    public final String getIngestUrl() {
        return this.ingestUrl;
    }

    public final Long getLastUploadedPayloadTimestamp() {
        return this.lastUploadedPayloadTimestamp;
    }

    public final boolean getLeanSession() {
        return this.leanSession;
    }

    public final int getLocalStorageVersion() {
        return this.localStorageVersion;
    }

    public final String getProjectId() {
        return this.projectId;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getVersion() {
        return this.version;
    }

    public final void setLastUploadedPayloadTimestamp(Long l5) {
        this.lastUploadedPayloadTimestamp = l5;
    }

    public final void setLeanSession(boolean z9) {
        this.leanSession = z9;
    }

    public final void setUserId(String str) {
        k.f(str, "<set-?>");
        this.userId = str;
    }

    public final String toJson() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("version", this.version);
        jSONObject.put("projectId", this.projectId);
        jSONObject.put("userId", this.userId);
        jSONObject.put("sessionId", this.sessionId);
        jSONObject.put("timestamp", this.timestamp);
        jSONObject.put("localStorageVersion", this.localStorageVersion);
        jSONObject.put("leanSession", this.leanSession);
        jSONObject.put("ingestUrl", this.ingestUrl);
        jSONObject.putOpt("lastUploadedPayloadTimestamp", this.lastUploadedPayloadTimestamp);
        String jSONObject2 = jSONObject.toString();
        k.e(jSONObject2, "json.toString()");
        return jSONObject2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SessionMetadata(String str, String str2, String str3, String str4, long j, int i6, boolean z9, String str5, Long l5, int i9, e eVar) {
        this(str, str2, str3, str4, j, i6, z9, str5, (i9 & 256) != 0 ? null : l5);
    }
}
