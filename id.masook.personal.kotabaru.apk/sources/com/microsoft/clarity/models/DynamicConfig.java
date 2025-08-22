package com.microsoft.clarity.models;

import I7.n;
import I7.o;
import I7.u;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Build;
import com.microsoft.clarity.models.ingest.IngestConfigs;
import com.microsoft.clarity.models.project.ImageCompressionFormat;
import com.microsoft.clarity.models.project.ScreenNameFilter;
import com.microsoft.clarity.models.project.UrlFilter;
import com.microsoft.clarity.q.l;
import d8.s;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;
import org.json.JSONArray;

public final class DynamicConfig {
    public static final Companion Companion = new Companion((e) null);
    private final boolean allowMeteredNetwork;
    private final boolean disableForLowEndDevices;
    private final boolean disableWebViewCapture;
    private final Bitmap.CompressFormat imageCompressionFormat;
    private final int imageCompressionQuality;
    private final String ingestUrl;
    private final boolean isClarityActivated;
    private final boolean leanMode;
    private final Set<String> maskedClasses;
    private final Set<String> maskedFragments;
    private final Set<String> maskedIds;
    private final Set<String> maskedScreens;
    private final List<Integer> maskedViewIds;
    private final MaskingMode maskingMode;
    private final Set<String> nativeMaskSelectors;
    private final Set<String> nativeUnmaskSelectors;
    private final Long networkMaxDailyDataInMB;
    private final SharedPreferences preferences;
    private final int rawImageCompressionFormat;
    private final int rawImageCompressionQuality;
    private final String reportUrl;
    private final List<ScreenNameFilter> screenCaptureAllowedScreens;
    private final List<ScreenNameFilter> screenCaptureDisallowedScreens;
    private final Set<String> unmaskedClasses;
    private final Set<String> unmaskedFragments;
    private final Set<String> unmaskedIds;
    private final Set<String> unmaskedScreens;
    private final List<Integer> unmaskedViewIds;
    private final Set<String> webMaskSelectors;
    private final Set<String> webUnmaskSelectors;
    private final List<UrlFilter> webViewCaptureAllowedUrls;
    private final List<UrlFilter> webViewCaptureDisallowedUrls;

    public static final class Companion {
        public /* synthetic */ Companion(e eVar) {
            this();
        }

        public final SharedPreferences getPreferences(Context context) {
            k.f(context, "context");
            SharedPreferences sharedPreferences = context.getSharedPreferences("CLARITY_SHARED_PREFERENCES", 0);
            k.e(sharedPreferences, "context.getSharedPrefere…le, Context.MODE_PRIVATE)");
            return sharedPreferences;
        }

        public final boolean isFetched(Context context) {
            k.f(context, "context");
            return getPreferences(context).contains("CLARITY_CONFIG_FETCHED");
        }

        public final void updateSharedPreferences(Context context, IngestConfigs ingestConfigs) {
            k.f(context, "context");
            k.f(ingestConfigs, "ingestConfigs");
            SharedPreferences.Editor edit = getPreferences(context).edit();
            edit.putBoolean("CLARITY_CONFIG_FETCHED", true);
            edit.putBoolean("CLARITY_ACTIVATED", ingestConfigs.getActivate());
            edit.putBoolean("LEAN_MODE_ACTIVATED", ingestConfigs.getLean());
            edit.putString("REPORT_URL", ingestConfigs.getReportUrl());
            edit.putString("INGEST_URL", ingestConfigs.getIngestUrl());
            edit.putString("MASKING_MODE", ingestConfigs.getMaskingMode().toString());
            edit.putStringSet("MASKED_WEB_ELEMENTS_LIST", ingestConfigs.getWebMaskSelectors());
            edit.putStringSet("UNMASKED_WEB_ELEMENTS_LIST", ingestConfigs.getWebUnmaskSelectors());
            edit.putStringSet("MASKED_NATIVE_LIST", ingestConfigs.getNativeMaskSelectors());
            edit.putStringSet("UNMASKED_NATIVE_LIST", ingestConfigs.getNativeUnmaskSelectors());
            edit.putBoolean("NETWORK_ALLOW_METERED", ingestConfigs.getNetwork().getAllowMeteredNetwork());
            if (ingestConfigs.getNetwork().getMaxDataVolume() != null) {
                edit.putLong("NETWORK_MAX_DAILY_DATA_VOLUME_MB", ingestConfigs.getNetwork().getMaxDataVolume().longValue());
            } else {
                edit.remove("NETWORK_MAX_DAILY_DATA_VOLUME_MB");
            }
            edit.putBoolean("LOW_END_DEVICES_DISABLE_RECORDINGS", ingestConfigs.getLowEndDevices().getDisableRecordings());
            edit.putBoolean("WEBVIEW_CAPTURE_DISABLED", ingestConfigs.getWebViewCapture().getDisableCapture());
            List<UrlFilter> allowedUrls = ingestConfigs.getWebViewCapture().getAllowedUrls();
            edit.putString("WEBVIEW_CAPTURE_ALLOWED_URLS", "[" + n.b0(allowedUrls, ",", (String) null, (String) null, DynamicConfig$Companion$updateSharedPreferences$lambda$0$$inlined$listToString$1.INSTANCE, 30) + ']');
            List<UrlFilter> disallowedUrls = ingestConfigs.getWebViewCapture().getDisallowedUrls();
            edit.putString("WEBVIEW_CAPTURE_DISALLOWED_URLS", "[" + n.b0(disallowedUrls, ",", (String) null, (String) null, DynamicConfig$Companion$updateSharedPreferences$lambda$0$$inlined$listToString$2.INSTANCE, 30) + ']');
            List<ScreenNameFilter> allowedScreens = ingestConfigs.getScreenCapture().getAllowedScreens();
            edit.putString("SCREEN_CAPTURE_ALLOWED_SCREENS", "[" + n.b0(allowedScreens, ",", (String) null, (String) null, DynamicConfig$Companion$updateSharedPreferences$lambda$0$$inlined$listToString$3.INSTANCE, 30) + ']');
            List<ScreenNameFilter> disallowedScreens = ingestConfigs.getScreenCapture().getDisallowedScreens();
            edit.putString("SCREEN_CAPTURE_DISALLOWED_SCREENS", "[" + n.b0(disallowedScreens, ",", (String) null, (String) null, DynamicConfig$Companion$updateSharedPreferences$lambda$0$$inlined$listToString$4.INSTANCE, 30) + ']');
            edit.putInt("IMAGE_COMPRESSION_FORMAT", ingestConfigs.getImageCompressionConfigs().getFormat().getValue());
            edit.putInt("IMAGE_COMPRESSION_QUALITY", ingestConfigs.getImageCompressionConfigs().getQuality());
            edit.apply();
            l.b("Clarity shared preferences updated.");
        }

        private Companion() {
        }
    }

    public DynamicConfig(Context context) {
        Long l5;
        ArrayList arrayList;
        ArrayList arrayList2;
        List<UrlFilter> list;
        Bitmap.CompressFormat compressFormat;
        k.f(context, "context");
        Companion companion = Companion;
        SharedPreferences preferences2 = companion.getPreferences(context);
        this.preferences = preferences2;
        if (companion.isFetched(context)) {
            String str = "Strict";
            String string = preferences2.getString("MASKING_MODE", str);
            this.maskingMode = MaskingMode.valueOf(string != null ? string : str);
            Set set = u.f2838a;
            Set stringSet = preferences2.getStringSet("MASKED_WEB_ELEMENTS_LIST", set);
            this.webMaskSelectors = stringSet == null ? set : stringSet;
            Set stringSet2 = preferences2.getStringSet("UNMASKED_WEB_ELEMENTS_LIST", set);
            this.webUnmaskSelectors = stringSet2 == null ? set : stringSet2;
            Set stringSet3 = preferences2.getStringSet("MASKED_NATIVE_LIST", set);
            stringSet3 = stringSet3 == null ? set : stringSet3;
            this.nativeMaskSelectors = stringSet3;
            Set stringSet4 = preferences2.getStringSet("UNMASKED_NATIVE_LIST", set);
            this.nativeUnmaskSelectors = stringSet4 != null ? stringSet4 : set;
            this.rawImageCompressionFormat = preferences2.getInt("IMAGE_COMPRESSION_FORMAT", ImageCompressionFormat.Unknown.getValue());
            this.rawImageCompressionQuality = preferences2.getInt("IMAGE_COMPRESSION_QUALITY", 0);
            this.leanMode = preferences2.getBoolean("LEAN_MODE_ACTIVATED", false);
            this.isClarityActivated = preferences2.getBoolean("CLARITY_ACTIVATED", false);
            String str2 = "https://www.clarity.ms/eus2/";
            String string2 = preferences2.getString("INGEST_URL", str2);
            this.ingestUrl = string2 != null ? string2 : str2;
            this.reportUrl = preferences2.getString("REPORT_URL", (String) null);
            ArrayList arrayList3 = new ArrayList();
            for (T next : stringSet3) {
                String str3 = (String) next;
                k.e(str3, "it");
                if (s.A(str3, ".", false)) {
                    arrayList3.add(next);
                }
            }
            ArrayList arrayList4 = new ArrayList(o.L(arrayList3));
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                String str4 = (String) it.next();
                k.e(str4, "it");
                arrayList4.add(d8.l.F(1, str4));
            }
            this.maskedClasses = n.s0(arrayList4);
            Set<String> set2 = this.nativeUnmaskSelectors;
            ArrayList arrayList5 = new ArrayList();
            for (T next2 : set2) {
                String str5 = (String) next2;
                k.e(str5, "it");
                if (s.A(str5, ".", false)) {
                    arrayList5.add(next2);
                }
            }
            ArrayList arrayList6 = new ArrayList(o.L(arrayList5));
            Iterator it2 = arrayList5.iterator();
            while (it2.hasNext()) {
                String str6 = (String) it2.next();
                k.e(str6, "it");
                arrayList6.add(d8.l.F(1, str6));
            }
            this.unmaskedClasses = n.s0(arrayList6);
            Set<String> set3 = this.nativeMaskSelectors;
            ArrayList arrayList7 = new ArrayList();
            for (T next3 : set3) {
                String str7 = (String) next3;
                k.e(str7, "it");
                if (s.A(str7, "&", false)) {
                    arrayList7.add(next3);
                }
            }
            ArrayList arrayList8 = new ArrayList(o.L(arrayList7));
            Iterator it3 = arrayList7.iterator();
            while (it3.hasNext()) {
                String str8 = (String) it3.next();
                k.e(str8, "it");
                arrayList8.add(d8.l.F(1, str8));
            }
            this.maskedScreens = n.s0(arrayList8);
            Set<String> set4 = this.nativeUnmaskSelectors;
            ArrayList arrayList9 = new ArrayList();
            for (T next4 : set4) {
                String str9 = (String) next4;
                k.e(str9, "it");
                if (s.A(str9, "&", false)) {
                    arrayList9.add(next4);
                }
            }
            ArrayList arrayList10 = new ArrayList(o.L(arrayList9));
            Iterator it4 = arrayList9.iterator();
            while (it4.hasNext()) {
                String str10 = (String) it4.next();
                k.e(str10, "it");
                arrayList10.add(d8.l.F(1, str10));
            }
            this.unmaskedScreens = n.s0(arrayList10);
            Set<String> set5 = this.nativeMaskSelectors;
            ArrayList arrayList11 = new ArrayList();
            for (T next5 : set5) {
                String str11 = (String) next5;
                k.e(str11, "it");
                if (s.A(str11, "*", false)) {
                    arrayList11.add(next5);
                }
            }
            ArrayList arrayList12 = new ArrayList(o.L(arrayList11));
            Iterator it5 = arrayList11.iterator();
            while (it5.hasNext()) {
                String str12 = (String) it5.next();
                k.e(str12, "it");
                arrayList12.add(d8.l.F(1, str12));
            }
            this.maskedFragments = n.s0(arrayList12);
            Set<String> set6 = this.nativeUnmaskSelectors;
            ArrayList arrayList13 = new ArrayList();
            for (T next6 : set6) {
                String str13 = (String) next6;
                k.e(str13, "it");
                if (s.A(str13, "*", false)) {
                    arrayList13.add(next6);
                }
            }
            ArrayList arrayList14 = new ArrayList(o.L(arrayList13));
            Iterator it6 = arrayList13.iterator();
            while (it6.hasNext()) {
                String str14 = (String) it6.next();
                k.e(str14, "it");
                arrayList14.add(d8.l.F(1, str14));
            }
            this.unmaskedFragments = n.s0(arrayList14);
            Set<String> set7 = this.nativeMaskSelectors;
            ArrayList arrayList15 = new ArrayList();
            for (T next7 : set7) {
                String str15 = (String) next7;
                k.e(str15, "it");
                if (s.A(str15, "#", false)) {
                    arrayList15.add(next7);
                }
            }
            ArrayList arrayList16 = new ArrayList(o.L(arrayList15));
            Iterator it7 = arrayList15.iterator();
            while (it7.hasNext()) {
                String str16 = (String) it7.next();
                k.e(str16, "it");
                arrayList16.add(d8.l.F(1, str16));
            }
            this.maskedIds = n.s0(arrayList16);
            Set<String> set8 = this.nativeUnmaskSelectors;
            ArrayList arrayList17 = new ArrayList();
            for (T next8 : set8) {
                String str17 = (String) next8;
                k.e(str17, "it");
                if (s.A(str17, "#", false)) {
                    arrayList17.add(next8);
                }
            }
            ArrayList arrayList18 = new ArrayList(o.L(arrayList17));
            Iterator it8 = arrayList17.iterator();
            while (it8.hasNext()) {
                String str18 = (String) it8.next();
                k.e(str18, "it");
                arrayList18.add(d8.l.F(1, str18));
            }
            this.unmaskedIds = n.s0(arrayList18);
            Set<String> set9 = this.maskedIds;
            ArrayList arrayList19 = new ArrayList(o.L(set9));
            for (String identifier : set9) {
                arrayList19.add(Integer.valueOf(context.getResources().getIdentifier(identifier, "id", context.getPackageName())));
            }
            ArrayList arrayList20 = new ArrayList();
            Iterator it9 = arrayList19.iterator();
            while (it9.hasNext()) {
                Object next9 = it9.next();
                if (((Number) next9).intValue() != 0) {
                    arrayList20.add(next9);
                }
            }
            this.maskedViewIds = arrayList20;
            Set<String> set10 = this.unmaskedIds;
            ArrayList arrayList21 = new ArrayList(o.L(set10));
            for (String identifier2 : set10) {
                arrayList21.add(Integer.valueOf(context.getResources().getIdentifier(identifier2, "id", context.getPackageName())));
            }
            ArrayList arrayList22 = new ArrayList();
            Iterator it10 = arrayList21.iterator();
            while (it10.hasNext()) {
                Object next10 = it10.next();
                if (((Number) next10).intValue() != 0) {
                    arrayList22.add(next10);
                }
            }
            this.unmaskedViewIds = arrayList22;
            this.allowMeteredNetwork = this.preferences.getBoolean("NETWORK_ALLOW_METERED", false);
            if (this.preferences.contains("NETWORK_MAX_DAILY_DATA_VOLUME_MB")) {
                l5 = Long.valueOf(this.preferences.getLong("NETWORK_MAX_DAILY_DATA_VOLUME_MB", 0));
            } else {
                l5 = null;
            }
            this.networkMaxDailyDataInMB = l5;
            this.disableForLowEndDevices = this.preferences.getBoolean("LOW_END_DEVICES_DISABLE_RECORDINGS", false);
            this.disableWebViewCapture = this.preferences.getBoolean("WEBVIEW_CAPTURE_DISABLED", false);
            boolean contains = this.preferences.contains("WEBVIEW_CAPTURE_ALLOWED_URLS");
            List<UrlFilter> list2 = I7.s.f2836a;
            if (contains) {
                String string3 = this.preferences.getString("WEBVIEW_CAPTURE_ALLOWED_URLS", (String) null);
                UrlFilter.Companion companion2 = UrlFilter.Companion;
                if (string3 == null) {
                    arrayList = new ArrayList();
                } else {
                    JSONArray jSONArray = new JSONArray(string3);
                    ArrayList arrayList23 = new ArrayList();
                    int length = jSONArray.length();
                    for (int i6 = 0; i6 < length; i6++) {
                        String jSONObject = jSONArray.getJSONObject(i6).toString();
                        k.e(jSONObject, "it.getJSONObject(i).toString()");
                        arrayList23.add(companion2.fromJson(jSONObject));
                    }
                    arrayList = arrayList23;
                }
            } else {
                arrayList = list2;
            }
            this.webViewCaptureAllowedUrls = arrayList;
            if (this.preferences.contains("WEBVIEW_CAPTURE_DISALLOWED_URLS")) {
                String string4 = this.preferences.getString("WEBVIEW_CAPTURE_DISALLOWED_URLS", (String) null);
                UrlFilter.Companion companion3 = UrlFilter.Companion;
                if (string4 == null) {
                    arrayList2 = new ArrayList();
                } else {
                    JSONArray jSONArray2 = new JSONArray(string4);
                    ArrayList arrayList24 = new ArrayList();
                    int length2 = jSONArray2.length();
                    for (int i9 = 0; i9 < length2; i9++) {
                        String jSONObject2 = jSONArray2.getJSONObject(i9).toString();
                        k.e(jSONObject2, "it.getJSONObject(i).toString()");
                        arrayList24.add(companion3.fromJson(jSONObject2));
                    }
                    arrayList2 = arrayList24;
                }
            } else {
                arrayList2 = list2;
            }
            this.webViewCaptureDisallowedUrls = arrayList2;
            if (this.preferences.contains("SCREEN_CAPTURE_ALLOWED_SCREENS")) {
                String string5 = this.preferences.getString("SCREEN_CAPTURE_ALLOWED_SCREENS", (String) null);
                ScreenNameFilter.Companion companion4 = ScreenNameFilter.Companion;
                if (string5 == null) {
                    list = new ArrayList<>();
                } else {
                    JSONArray jSONArray3 = new JSONArray(string5);
                    ArrayList arrayList25 = new ArrayList();
                    int length3 = jSONArray3.length();
                    for (int i10 = 0; i10 < length3; i10++) {
                        String jSONObject3 = jSONArray3.getJSONObject(i10).toString();
                        k.e(jSONObject3, "it.getJSONObject(i).toString()");
                        arrayList25.add(companion4.fromJson(jSONObject3));
                    }
                    list = arrayList25;
                }
            } else {
                list = list2;
            }
            this.screenCaptureAllowedScreens = list;
            if (this.preferences.contains("SCREEN_CAPTURE_DISALLOWED_SCREENS")) {
                String string6 = this.preferences.getString("SCREEN_CAPTURE_DISALLOWED_SCREENS", (String) null);
                ScreenNameFilter.Companion companion5 = ScreenNameFilter.Companion;
                if (string6 == null) {
                    list2 = new ArrayList<>();
                } else {
                    JSONArray jSONArray4 = new JSONArray(string6);
                    ArrayList arrayList26 = new ArrayList();
                    int length4 = jSONArray4.length();
                    for (int i11 = 0; i11 < length4; i11++) {
                        String jSONObject4 = jSONArray4.getJSONObject(i11).toString();
                        k.e(jSONObject4, "it.getJSONObject(i).toString()");
                        arrayList26.add(companion5.fromJson(jSONObject4));
                    }
                    list2 = arrayList26;
                }
            }
            this.screenCaptureDisallowedScreens = list2;
            int i12 = this.rawImageCompressionFormat;
            if (i12 == ImageCompressionFormat.Unknown.getValue()) {
                compressFormat = Bitmap.CompressFormat.PNG;
            } else if (i12 == ImageCompressionFormat.PNG.getValue()) {
                compressFormat = Bitmap.CompressFormat.PNG;
            } else if (i12 != ImageCompressionFormat.WEBP_LOSSY.getValue()) {
                throw new IllegalArgumentException("Unexpected image compression format");
            } else if (Build.VERSION.SDK_INT >= 30) {
                compressFormat = Bitmap.CompressFormat.WEBP_LOSSY;
            } else {
                compressFormat = Bitmap.CompressFormat.PNG;
            }
            this.imageCompressionFormat = compressFormat;
            int i13 = this.rawImageCompressionQuality;
            this.imageCompressionQuality = i13 <= 0 ? 100 : i13;
            return;
        }
        throw new IllegalStateException("Dynamic config has not been fetched yet!");
    }

    public final boolean getAllowMeteredNetwork() {
        return this.allowMeteredNetwork;
    }

    public final boolean getDisableForLowEndDevices() {
        return this.disableForLowEndDevices;
    }

    public final boolean getDisableWebViewCapture() {
        return this.disableWebViewCapture;
    }

    public final Bitmap.CompressFormat getImageCompressionFormat() {
        return this.imageCompressionFormat;
    }

    public final int getImageCompressionQuality() {
        return this.imageCompressionQuality;
    }

    public final String getIngestUrl() {
        return this.ingestUrl;
    }

    public final boolean getLeanMode() {
        return this.leanMode;
    }

    public final Set<String> getMaskedClasses() {
        return this.maskedClasses;
    }

    public final Set<String> getMaskedFragments() {
        return this.maskedFragments;
    }

    public final Set<String> getMaskedIds() {
        return this.maskedIds;
    }

    public final Set<String> getMaskedScreens() {
        return this.maskedScreens;
    }

    public final List<Integer> getMaskedViewIds() {
        return this.maskedViewIds;
    }

    public final MaskingMode getMaskingMode() {
        return this.maskingMode;
    }

    public final Long getNetworkMaxDailyDataInMB() {
        return this.networkMaxDailyDataInMB;
    }

    public final String getReportUrl() {
        return this.reportUrl;
    }

    public final List<ScreenNameFilter> getScreenCaptureAllowedScreens() {
        return this.screenCaptureAllowedScreens;
    }

    public final List<ScreenNameFilter> getScreenCaptureDisallowedScreens() {
        return this.screenCaptureDisallowedScreens;
    }

    public final Set<String> getUnmaskedClasses() {
        return this.unmaskedClasses;
    }

    public final Set<String> getUnmaskedFragments() {
        return this.unmaskedFragments;
    }

    public final Set<String> getUnmaskedIds() {
        return this.unmaskedIds;
    }

    public final Set<String> getUnmaskedScreens() {
        return this.unmaskedScreens;
    }

    public final List<Integer> getUnmaskedViewIds() {
        return this.unmaskedViewIds;
    }

    public final Set<String> getWebMaskSelectors() {
        return this.webMaskSelectors;
    }

    public final Set<String> getWebUnmaskSelectors() {
        return this.webUnmaskSelectors;
    }

    public final List<UrlFilter> getWebViewCaptureAllowedUrls() {
        return this.webViewCaptureAllowedUrls;
    }

    public final List<UrlFilter> getWebViewCaptureDisallowedUrls() {
        return this.webViewCaptureDisallowedUrls;
    }

    public final boolean isAllowedUrl(String str) {
        k.f(str, "urlString");
        List<UrlFilter> list = this.webViewCaptureDisallowedUrls;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (UrlFilter matches : list) {
                if (matches.matches(str)) {
                    return false;
                }
            }
        }
        URL url = null;
        try {
            if (!str.equals("about:blank")) {
                url = new URL(str);
            }
        } catch (Exception e9) {
            l.e("Failed to parse URL " + str + " because of " + e9 + '.');
        }
        if (url == null) {
            return true;
        }
        String host = url.getHost();
        if (!k.a(url.getProtocol(), "file") && !k.a(host, "appassets.androidplatform.net") && !k.a(host, "localhost") && !this.webViewCaptureAllowedUrls.isEmpty()) {
            List<UrlFilter> list2 = this.webViewCaptureAllowedUrls;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                return false;
            }
            for (UrlFilter urlFilter : list2) {
                if (!k.a(urlFilter.getUrl(), "*")) {
                    if (urlFilter.matches(str)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final boolean isClarityActivated() {
        return this.isClarityActivated;
    }
}
