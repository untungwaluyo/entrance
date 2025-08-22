package com.microsoft.clarity.models.ingest;

import com.microsoft.clarity.models.BackEndMaskingMode;
import com.microsoft.clarity.models.MaskingMode;
import com.microsoft.clarity.models.MaskingModeAdapter;
import com.microsoft.clarity.models.project.ImageCompressionConfig;
import com.microsoft.clarity.models.project.LowEndDevicesConfig;
import com.microsoft.clarity.models.project.NetworkConfig;
import com.microsoft.clarity.models.project.ScreenCaptureConfig;
import com.microsoft.clarity.models.project.WebViewCaptureConfig;
import com.microsoft.clarity.q.q;
import d8.l;
import java.util.Set;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;
import org.json.JSONObject;

public final class IngestConfigs {
    public static final Companion Companion = new Companion((e) null);
    private final boolean activate;
    private final ImageCompressionConfig imageCompressionConfigs;
    private final String ingestUrl;
    private final boolean lean;
    private final LowEndDevicesConfig lowEndDevices;
    private final MaskingMode maskingMode;
    private final Set<String> nativeMaskSelectors;
    private final Set<String> nativeUnmaskSelectors;
    private final NetworkConfig network;
    private final String reportUrl;
    private final ScreenCaptureConfig screenCapture;
    private final Set<String> webMaskSelectors;
    private final Set<String> webUnmaskSelectors;
    private final WebViewCaptureConfig webViewCapture;

    public static final class Companion {
        public /* synthetic */ Companion(e eVar) {
            this();
        }

        private final String getReportUrlFromJson(JSONObject jSONObject) {
            if (jSONObject.isNull("reportUrl")) {
                return null;
            }
            String string = jSONObject.getString("reportUrl");
            k.e(string, "reportUrl");
            if (l.N(string)) {
                return null;
            }
            return string;
        }

        public final IngestConfigs fromJson(String str) {
            String str2 = str;
            k.f(str2, "jsonString");
            JSONObject jSONObject = new JSONObject(str2);
            String string = jSONObject.getString("ingestUrl");
            k.e(string, "json.getString(\"ingestUrl\")");
            String reportUrlFromJson = getReportUrlFromJson(jSONObject);
            boolean z9 = jSONObject.getBoolean("activate");
            boolean z10 = jSONObject.getBoolean("lean");
            MaskingMode fromJson = MaskingModeAdapter.Companion.fromJson(jSONObject.optInt("maskingMode", BackEndMaskingMode.Strict.ordinal()));
            Set a3 = q.a(jSONObject.optJSONArray("webMask"));
            Set a7 = q.a(jSONObject.optJSONArray("webUnmask"));
            Set a9 = q.a(jSONObject.optJSONArray("nativeMask"));
            Set a10 = q.a(jSONObject.optJSONArray("nativeUnmask"));
            NetworkConfig.Companion companion = NetworkConfig.Companion;
            String string2 = jSONObject.getString("network");
            k.e(string2, "json.getString(\"network\")");
            NetworkConfig fromJson2 = companion.fromJson(string2);
            LowEndDevicesConfig.Companion companion2 = LowEndDevicesConfig.Companion;
            String string3 = jSONObject.getString("lowEndDevices");
            k.e(string3, "json.getString(\"lowEndDevices\")");
            LowEndDevicesConfig fromJson3 = companion2.fromJson(string3);
            WebViewCaptureConfig.Companion companion3 = WebViewCaptureConfig.Companion;
            String string4 = jSONObject.getString("webViewCapture");
            k.e(string4, "json.getString(\"webViewCapture\")");
            WebViewCaptureConfig fromJson4 = companion3.fromJson(string4);
            ScreenCaptureConfig.Companion companion4 = ScreenCaptureConfig.Companion;
            String string5 = jSONObject.getString("screenCapture");
            k.e(string5, "json.getString(\"screenCapture\")");
            ScreenCaptureConfig fromJson5 = companion4.fromJson(string5);
            ImageCompressionConfig.Companion companion5 = ImageCompressionConfig.Companion;
            String string6 = jSONObject.getString("imageCompression");
            k.e(string6, "json.getString(\"imageCompression\")");
            return new IngestConfigs(string, reportUrlFromJson, z9, z10, fromJson, a3, a7, a9, a10, fromJson2, fromJson3, fromJson4, fromJson5, companion5.fromJson(string6));
        }

        private Companion() {
        }
    }

    public IngestConfigs(String str, String str2, boolean z9, boolean z10, MaskingMode maskingMode2, Set<String> set, Set<String> set2, Set<String> set3, Set<String> set4, NetworkConfig networkConfig, LowEndDevicesConfig lowEndDevicesConfig, WebViewCaptureConfig webViewCaptureConfig, ScreenCaptureConfig screenCaptureConfig, ImageCompressionConfig imageCompressionConfig) {
        k.f(str, "ingestUrl");
        k.f(maskingMode2, "maskingMode");
        k.f(set, "webMaskSelectors");
        k.f(set2, "webUnmaskSelectors");
        k.f(set3, "nativeMaskSelectors");
        k.f(set4, "nativeUnmaskSelectors");
        k.f(networkConfig, "network");
        k.f(lowEndDevicesConfig, "lowEndDevices");
        k.f(webViewCaptureConfig, "webViewCapture");
        k.f(screenCaptureConfig, "screenCapture");
        k.f(imageCompressionConfig, "imageCompressionConfigs");
        this.ingestUrl = str;
        this.reportUrl = str2;
        this.activate = z9;
        this.lean = z10;
        this.maskingMode = maskingMode2;
        this.webMaskSelectors = set;
        this.webUnmaskSelectors = set2;
        this.nativeMaskSelectors = set3;
        this.nativeUnmaskSelectors = set4;
        this.network = networkConfig;
        this.lowEndDevices = lowEndDevicesConfig;
        this.webViewCapture = webViewCaptureConfig;
        this.screenCapture = screenCaptureConfig;
        this.imageCompressionConfigs = imageCompressionConfig;
    }

    public final boolean getActivate() {
        return this.activate;
    }

    public final ImageCompressionConfig getImageCompressionConfigs() {
        return this.imageCompressionConfigs;
    }

    public final String getIngestUrl() {
        return this.ingestUrl;
    }

    public final boolean getLean() {
        return this.lean;
    }

    public final LowEndDevicesConfig getLowEndDevices() {
        return this.lowEndDevices;
    }

    public final MaskingMode getMaskingMode() {
        return this.maskingMode;
    }

    public final Set<String> getNativeMaskSelectors() {
        return this.nativeMaskSelectors;
    }

    public final Set<String> getNativeUnmaskSelectors() {
        return this.nativeUnmaskSelectors;
    }

    public final NetworkConfig getNetwork() {
        return this.network;
    }

    public final String getReportUrl() {
        return this.reportUrl;
    }

    public final ScreenCaptureConfig getScreenCapture() {
        return this.screenCapture;
    }

    public final Set<String> getWebMaskSelectors() {
        return this.webMaskSelectors;
    }

    public final Set<String> getWebUnmaskSelectors() {
        return this.webUnmaskSelectors;
    }

    public final WebViewCaptureConfig getWebViewCapture() {
        return this.webViewCapture;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ IngestConfigs(String str, String str2, boolean z9, boolean z10, MaskingMode maskingMode2, Set set, Set set2, Set set3, Set set4, NetworkConfig networkConfig, LowEndDevicesConfig lowEndDevicesConfig, WebViewCaptureConfig webViewCaptureConfig, ScreenCaptureConfig screenCaptureConfig, ImageCompressionConfig imageCompressionConfig, int i6, e eVar) {
        this(str, (i6 & 2) != 0 ? null : str2, z9, (i6 & 8) != 0 ? false : z10, (i6 & 16) != 0 ? MaskingMode.Strict : maskingMode2, set, set2, set3, set4, networkConfig, lowEndDevicesConfig, webViewCaptureConfig, screenCaptureConfig, imageCompressionConfig);
    }
}
