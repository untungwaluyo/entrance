package com.microsoft.clarity.models.project;

import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;
import org.json.JSONObject;

public final class LowEndDevicesConfig {
    public static final Companion Companion = new Companion((e) null);
    private final boolean disableRecordings;

    public static final class Companion {
        public /* synthetic */ Companion(e eVar) {
            this();
        }

        public final LowEndDevicesConfig fromJson(String str) {
            k.f(str, "jsonString");
            return new LowEndDevicesConfig(new JSONObject(str).getBoolean("disableRecordings"));
        }

        private Companion() {
        }
    }

    public LowEndDevicesConfig(boolean z9) {
        this.disableRecordings = z9;
    }

    public final boolean getDisableRecordings() {
        return this.disableRecordings;
    }
}
