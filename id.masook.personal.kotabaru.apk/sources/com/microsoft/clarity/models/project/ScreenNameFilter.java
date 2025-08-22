package com.microsoft.clarity.models.project;

import A1.c;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;
import org.json.JSONObject;

public final class ScreenNameFilter {
    public static final Companion Companion = new Companion((e) null);
    private final String screenName;

    public static final class Companion {
        public /* synthetic */ Companion(e eVar) {
            this();
        }

        public final ScreenNameFilter fromJson(String str) {
            k.f(str, "jsonString");
            String string = new JSONObject(str).getString("screenName");
            k.e(string, "json.getString(\"screenName\")");
            return new ScreenNameFilter(string);
        }

        private Companion() {
        }
    }

    public ScreenNameFilter(String str) {
        k.f(str, "screenName");
        this.screenName = str;
    }

    public final String getScreenName() {
        return this.screenName;
    }

    public String toString() {
        return c.n(new StringBuilder("{\"screenName\": \""), this.screenName, "\"}");
    }
}
