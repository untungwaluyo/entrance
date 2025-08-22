package com.microsoft.clarity.models.project;

import d8.l;
import d8.s;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;
import org.json.JSONObject;

public final class UrlFilter {
    public static final Companion Companion = new Companion((e) null);
    private final UrlFilterType pattern;
    private final String url;

    public static final class Companion {
        public /* synthetic */ Companion(e eVar) {
            this();
        }

        public final UrlFilter fromJson(String str) {
            k.f(str, "jsonString");
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("url");
            k.e(string, "json.getString(\"url\")");
            return new UrlFilter(string, UrlFilterType.Companion.fromInt(jSONObject.getInt("pattern")));
        }

        private Companion() {
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        /* JADX WARNING: Can't wrap try/catch for region: R(11:0|1|2|3|4|5|6|7|8|9|11) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        static {
            /*
                com.microsoft.clarity.models.project.UrlFilterType[] r0 = com.microsoft.clarity.models.project.UrlFilterType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.microsoft.clarity.models.project.UrlFilterType r1 = com.microsoft.clarity.models.project.UrlFilterType.IsExactly     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.microsoft.clarity.models.project.UrlFilterType r1 = com.microsoft.clarity.models.project.UrlFilterType.StartsWith     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.microsoft.clarity.models.project.UrlFilterType r1 = com.microsoft.clarity.models.project.UrlFilterType.EndsWith     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.microsoft.clarity.models.project.UrlFilterType r1 = com.microsoft.clarity.models.project.UrlFilterType.Contains     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                $EnumSwitchMapping$0 = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.microsoft.clarity.models.project.UrlFilter.WhenMappings.<clinit>():void");
        }
    }

    public UrlFilter(String str, UrlFilterType urlFilterType) {
        k.f(str, "url");
        k.f(urlFilterType, "pattern");
        this.url = str;
        this.pattern = urlFilterType;
    }

    public final UrlFilterType getPattern() {
        return this.pattern;
    }

    public final String getUrl() {
        return this.url;
    }

    public final boolean matches(String str) {
        k.f(str, "urlString");
        int i6 = WhenMappings.$EnumSwitchMapping$0[this.pattern.ordinal()];
        if (i6 == 1) {
            return k.a(this.url, str);
        }
        if (i6 == 2) {
            return s.A(str, this.url, false);
        }
        if (i6 == 3) {
            return s.v(str, this.url, false);
        }
        if (i6 != 4) {
            return false;
        }
        return l.D(str, this.url, false);
    }

    public String toString() {
        return "{\"url\": \"" + this.url + "\", \"pattern\": " + this.pattern.getValue() + '}';
    }
}
