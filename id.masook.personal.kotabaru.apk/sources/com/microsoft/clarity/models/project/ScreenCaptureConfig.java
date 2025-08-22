package com.microsoft.clarity.models.project;

import com.microsoft.clarity.models.project.ScreenNameFilter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;
import org.json.JSONArray;
import org.json.JSONObject;

public final class ScreenCaptureConfig {
    public static final Companion Companion = new Companion((e) null);
    private final List<ScreenNameFilter> allowedScreens;
    private final List<ScreenNameFilter> disallowedScreens;

    public static final class Companion {
        public /* synthetic */ Companion(e eVar) {
            this();
        }

        public final ScreenCaptureConfig fromJson(String str) {
            k.f(str, "jsonString");
            JSONObject jSONObject = new JSONObject(str);
            ScreenNameFilter.Companion companion = ScreenNameFilter.Companion;
            JSONArray optJSONArray = jSONObject.optJSONArray("allowedScreens");
            ArrayList arrayList = new ArrayList();
            if (optJSONArray != null) {
                int length = optJSONArray.length();
                for (int i6 = 0; i6 < length; i6++) {
                    String jSONObject2 = optJSONArray.getJSONObject(i6).toString();
                    k.e(jSONObject2, "it.getJSONObject(i).toString()");
                    arrayList.add(companion.fromJson(jSONObject2));
                }
            }
            ScreenNameFilter.Companion companion2 = ScreenNameFilter.Companion;
            JSONArray optJSONArray2 = jSONObject.optJSONArray("disallowedScreens");
            ArrayList arrayList2 = new ArrayList();
            if (optJSONArray2 != null) {
                int length2 = optJSONArray2.length();
                for (int i9 = 0; i9 < length2; i9++) {
                    String jSONObject3 = optJSONArray2.getJSONObject(i9).toString();
                    k.e(jSONObject3, "it.getJSONObject(i).toString()");
                    arrayList2.add(companion2.fromJson(jSONObject3));
                }
            }
            return new ScreenCaptureConfig(arrayList, arrayList2);
        }

        private Companion() {
        }
    }

    public ScreenCaptureConfig(List<ScreenNameFilter> list, List<ScreenNameFilter> list2) {
        k.f(list, "allowedScreens");
        k.f(list2, "disallowedScreens");
        this.allowedScreens = list;
        this.disallowedScreens = list2;
    }

    public final List<ScreenNameFilter> getAllowedScreens() {
        return this.allowedScreens;
    }

    public final List<ScreenNameFilter> getDisallowedScreens() {
        return this.disallowedScreens;
    }
}
