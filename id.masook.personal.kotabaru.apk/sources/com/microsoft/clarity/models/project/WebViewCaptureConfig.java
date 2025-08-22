package com.microsoft.clarity.models.project;

import com.microsoft.clarity.models.project.UrlFilter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;
import org.json.JSONArray;
import org.json.JSONObject;

public final class WebViewCaptureConfig {
    public static final Companion Companion = new Companion((e) null);
    private final List<UrlFilter> allowedUrls;
    private final boolean disableCapture;
    private final List<UrlFilter> disallowedUrls;

    public static final class Companion {
        public /* synthetic */ Companion(e eVar) {
            this();
        }

        public final WebViewCaptureConfig fromJson(String str) {
            k.f(str, "jsonString");
            JSONObject jSONObject = new JSONObject(str);
            boolean z9 = jSONObject.getBoolean("disableCapture");
            UrlFilter.Companion companion = UrlFilter.Companion;
            JSONArray optJSONArray = jSONObject.optJSONArray("allowedUrls");
            ArrayList arrayList = new ArrayList();
            if (optJSONArray != null) {
                int length = optJSONArray.length();
                for (int i6 = 0; i6 < length; i6++) {
                    String jSONObject2 = optJSONArray.getJSONObject(i6).toString();
                    k.e(jSONObject2, "it.getJSONObject(i).toString()");
                    arrayList.add(companion.fromJson(jSONObject2));
                }
            }
            UrlFilter.Companion companion2 = UrlFilter.Companion;
            JSONArray optJSONArray2 = jSONObject.optJSONArray("disallowedUrls");
            ArrayList arrayList2 = new ArrayList();
            if (optJSONArray2 != null) {
                int length2 = optJSONArray2.length();
                for (int i9 = 0; i9 < length2; i9++) {
                    String jSONObject3 = optJSONArray2.getJSONObject(i9).toString();
                    k.e(jSONObject3, "it.getJSONObject(i).toString()");
                    arrayList2.add(companion2.fromJson(jSONObject3));
                }
            }
            return new WebViewCaptureConfig(z9, arrayList, arrayList2);
        }

        private Companion() {
        }
    }

    public WebViewCaptureConfig(boolean z9, List<UrlFilter> list, List<UrlFilter> list2) {
        k.f(list, "allowedUrls");
        k.f(list2, "disallowedUrls");
        this.disableCapture = z9;
        this.allowedUrls = list;
        this.disallowedUrls = list2;
    }

    public final List<UrlFilter> getAllowedUrls() {
        return this.allowedUrls;
    }

    public final boolean getDisableCapture() {
        return this.disableCapture;
    }

    public final List<UrlFilter> getDisallowedUrls() {
        return this.disallowedUrls;
    }
}
