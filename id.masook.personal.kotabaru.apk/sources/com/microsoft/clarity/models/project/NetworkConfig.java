package com.microsoft.clarity.models.project;

import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;
import org.json.JSONObject;

public final class NetworkConfig {
    public static final Companion Companion = new Companion((e) null);
    private final boolean allowMeteredNetwork;
    private final Long maxDataVolume;

    public static final class Companion {
        public /* synthetic */ Companion(e eVar) {
            this();
        }

        public final NetworkConfig fromJson(String str) {
            Long l5;
            k.f(str, "jsonString");
            JSONObject jSONObject = new JSONObject(str);
            boolean z9 = jSONObject.getBoolean("allowMeteredNetwork");
            if (!jSONObject.has("maxDataVolume") || jSONObject.isNull("maxDataVolume")) {
                l5 = null;
            } else {
                l5 = Long.valueOf(jSONObject.getLong("maxDataVolume"));
            }
            return new NetworkConfig(z9, l5);
        }

        private Companion() {
        }
    }

    public NetworkConfig(boolean z9, Long l5) {
        this.allowMeteredNetwork = z9;
        this.maxDataVolume = l5;
    }

    public final boolean getAllowMeteredNetwork() {
        return this.allowMeteredNetwork;
    }

    public final Long getMaxDataVolume() {
        return this.maxDataVolume;
    }
}
