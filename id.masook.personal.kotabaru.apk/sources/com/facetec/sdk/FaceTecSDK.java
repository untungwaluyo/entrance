package com.facetec.sdk;

import android.content.Context;
import com.facetec.sdk.qj;
import java.util.Map;
import org.json.JSONObject;

public final class FaceTecSDK {
    public static final String EXTRA_ID_SCAN_RESULTS = "facetecsdk.signup.idScanResult";
    public static final String EXTRA_SESSION_RESULTS = "facetecsdk.signup.sessionResult";
    public static final int REQUEST_CODE_SESSION = 1002;

    /* renamed from: a  reason: collision with root package name */
    static FaceTecCustomization f9398a = new FaceTecCustomization();

    /* renamed from: b  reason: collision with root package name */
    static c f9399b = c.NORMAL;

    /* renamed from: c  reason: collision with root package name */
    static FaceTecCustomization f9400c = null;

    /* renamed from: d  reason: collision with root package name */
    protected static int f9401d = 0;

    /* renamed from: e  reason: collision with root package name */
    static FaceTecCustomization f9402e = null;

    /* renamed from: f  reason: collision with root package name */
    protected static int f9403f = 0;

    /* renamed from: h  reason: collision with root package name */
    protected static int f9404h = 0;
    private static final boolean isMinimalLibrary = bh.d();

    /* renamed from: com.facetec.sdk.FaceTecSDK$5  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass5 {

        /* renamed from: e  reason: collision with root package name */
        static final /* synthetic */ int[] f9405e;

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|12) */
        /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.facetec.sdk.dl[] r0 = com.facetec.sdk.dl.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f9405e = r0
                com.facetec.sdk.dl r1 = com.facetec.sdk.dl.CLICKABLE_READY_SCREEN_SUBTEXT     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f9405e     // Catch:{ NoSuchFieldError -> 0x001d }
                com.facetec.sdk.dl r1 = com.facetec.sdk.dl.DEV_MODE_TAG     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f9405e     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.facetec.sdk.dl r1 = com.facetec.sdk.dl.UNCONSTRAINED_GUIDANCE_STRING_LENGTHS     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f9405e     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.facetec.sdk.dl r1 = com.facetec.sdk.dl.STANDALONE_IDSCAN_WATERMARK_CUSTOMIZATION     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f9405e     // Catch:{ NoSuchFieldError -> 0x003e }
                com.facetec.sdk.dl r1 = com.facetec.sdk.dl.ENABLE_SCREEN_CAPTURING     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.FaceTecSDK.AnonymousClass5.<clinit>():void");
        }
    }

    public enum CameraPermissionStatus {
        GRANTED("Authorized"),
        NOT_YET_REQUESTED("Not Yet Requested"),
        DENIED("Denied");
        

        /* renamed from: b  reason: collision with root package name */
        private final String f9407b;

        private CameraPermissionStatus(String str) {
            this.f9407b = str;
        }

        public final String toString() {
            return this.f9407b;
        }
    }

    public interface InitializeCallback {
        void onCompletion(boolean z9);
    }

    public enum c {
        NORMAL,
        LOW_LIGHT_FROM_PHX_FACE,
        LOW_LIGHT_FROM_PHX_ENV,
        LOW_LIGHT_FROM_SENSOR,
        BRIGHT_LIGHT
    }

    private FaceTecSDK() {
    }

    public static boolean b() {
        return f9399b == c.BRIGHT_LIGHT && f9400c != null;
    }

    public static boolean c() {
        return f9399b == c.LOW_LIGHT_FROM_PHX_FACE || f9399b == c.LOW_LIGHT_FROM_PHX_ENV || f9399b == c.LOW_LIGHT_FROM_SENSOR;
    }

    public static void configureOCRLocalization(JSONObject jSONObject) {
        bh.c(jSONObject);
    }

    public static String createFaceTecAPIUserAgentString(String str) {
        return bh.a(str);
    }

    private static boolean d(int i6) {
        boolean z9;
        if ((i6 < 0 || i6 > 20) && i6 != -1) {
            z9 = false;
        } else {
            z9 = true;
        }
        if (!z9) {
            aw.c("An error occurred while setting FaceTecCustomization due to a border width value set outside allowed range. Reverting border width value to default.");
        }
        return z9;
    }

    public static void deinitialize() {
        bh.a();
    }

    public static boolean e() {
        if (!c() || f9402e == null) {
            return false;
        }
        return true;
    }

    public static CameraPermissionStatus getCameraPermissionStatus(Context context) {
        return bh.e(context);
    }

    public static Long getLockoutEndTime(Context context) {
        return bh.d(context);
    }

    public static FaceTecSDKStatus getStatus(Context context) {
        return bh.b(context);
    }

    public static void initializeInDevelopmentMode(Context context, String str, String str2, InitializeCallback initializeCallback) {
        bh.b(820409397, qj.e.b(), -820409396, new Object[]{context, str, str2, null, initializeCallback}, pa.e(), oo.o(), oo.o());
    }

    public static void initializeInProductionMode(Context context, String str, String str2, String str3, InitializeCallback initializeCallback) {
        bh.a(context, str, str2, str3, initializeCallback);
    }

    public static boolean isLockedOut(Context context) {
        return bh.c(context);
    }

    public static void preload(Context context) {
        bh.d(context, false);
    }

    public static void setAuditTrailType(FaceTecAuditTrailType faceTecAuditTrailType) {
        bh.e(faceTecAuditTrailType);
    }

    public static void setCustomization(FaceTecCustomization faceTecCustomization) {
        boolean z9;
        if (faceTecCustomization != null) {
            boolean z10 = false;
            for (int i6 = 0; i6 < Cdo.f10863b.length(); i6++) {
                try {
                    JSONObject jSONObject = Cdo.f10863b.getJSONObject(i6);
                    String string = jSONObject.getString("overrideKey");
                    dl dlVar = (dl) jSONObject.get("type");
                    if (faceTecCustomization.f9369s.get(string) != null && faceTecCustomization.f9369s.get(string).equals(jSONObject.getString("overrideValue"))) {
                        int i9 = AnonymousClass5.f9405e[dlVar.ordinal()];
                        if (i9 == 1) {
                            faceTecCustomization.f9353a = true;
                        } else if (i9 == 2) {
                            faceTecCustomization.f9354b = false;
                        } else if (i9 == 3) {
                            faceTecCustomization.f9355c = true;
                        } else if (i9 == 4) {
                            faceTecCustomization.f9356d = true;
                        } else if (i9 == 5) {
                            faceTecCustomization.f9357e = true;
                            Cdo.d(dlVar);
                        }
                    }
                } catch (Exception unused) {
                }
            }
            if (!d(faceTecCustomization.j.buttonBorderWidth)) {
                faceTecCustomization.j.buttonBorderWidth = -1;
            }
            if (!d(faceTecCustomization.f9359g.buttonBorderWidth)) {
                faceTecCustomization.f9359g.buttonBorderWidth = -1;
            }
            if (!d(faceTecCustomization.f9366o.borderWidth)) {
                faceTecCustomization.f9366o.borderWidth = -1;
            }
            if (!d(faceTecCustomization.f9359g.captureScreenTextBackgroundBorderWidth)) {
                faceTecCustomization.f9359g.captureScreenTextBackgroundBorderWidth = -1;
            }
            if (!d(faceTecCustomization.f9359g.reviewScreenTextBackgroundBorderWidth)) {
                faceTecCustomization.f9359g.reviewScreenTextBackgroundBorderWidth = -1;
            }
            if (!d(faceTecCustomization.j.retryScreenImageBorderWidth)) {
                faceTecCustomization.j.retryScreenImageBorderWidth = -1;
            }
            if (!d(faceTecCustomization.f9360h.mainHeaderDividerLineWidth)) {
                faceTecCustomization.f9360h.mainHeaderDividerLineWidth = -1;
            }
            if (!d(faceTecCustomization.f9360h.inputFieldBorderWidth)) {
                faceTecCustomization.f9360h.inputFieldBorderWidth = -1;
            }
            int i10 = faceTecCustomization.f9366o.cornerRadius;
            if ((i10 < 0 || i10 > 30) && i10 != -1) {
                z9 = false;
            } else {
                z9 = true;
            }
            if (!z9) {
                aw.c("An error occurred while setting FaceTecCustomization due to a corner radius value set outside allowed range. Reverting corner radius value to default.");
            }
            if (!z9) {
                faceTecCustomization.f9366o.cornerRadius = -1;
            }
            if (!c(faceTecCustomization.f9363l.cornerRadius)) {
                faceTecCustomization.f9363l.cornerRadius = -1;
            }
            if (!c(faceTecCustomization.j.buttonCornerRadius)) {
                faceTecCustomization.j.buttonCornerRadius = -1;
            }
            if (!c(faceTecCustomization.f9359g.buttonCornerRadius)) {
                faceTecCustomization.f9359g.buttonCornerRadius = -1;
            }
            if (!c(faceTecCustomization.f9359g.captureScreenTextBackgroundCornerRadius)) {
                faceTecCustomization.f9359g.captureScreenTextBackgroundCornerRadius = -1;
            }
            if (!c(faceTecCustomization.f9359g.reviewScreenTextBackgroundCornerRadius)) {
                faceTecCustomization.f9359g.reviewScreenTextBackgroundCornerRadius = -1;
            }
            if (!c(faceTecCustomization.j.readyScreenTextBackgroundCornerRadius)) {
                faceTecCustomization.j.readyScreenTextBackgroundCornerRadius = -1;
            }
            if (!c(faceTecCustomization.j.retryScreenImageCornerRadius)) {
                faceTecCustomization.j.retryScreenImageCornerRadius = -1;
            }
            if (!c(faceTecCustomization.f9360h.inputFieldCornerRadius)) {
                faceTecCustomization.f9360h.inputFieldCornerRadius = -1;
            }
            if (!b(faceTecCustomization.f9364m.strokeWidth)) {
                faceTecCustomization.f9364m.strokeWidth = -1;
            }
            if (!b(faceTecCustomization.f9364m.progressStrokeWidth)) {
                faceTecCustomization.f9364m.progressStrokeWidth = -1;
            }
            int i11 = faceTecCustomization.f9364m.progressRadialOffset;
            if ((i11 >= 2 && i11 <= 20) || i11 == -1) {
                z10 = true;
            }
            if (!z10) {
                aw.c("An error occurred while setting FaceTecCustomization due to a radial offset value set outside allowed range. Reverting radial offset value to default.");
            }
            if (!z10) {
                faceTecCustomization.f9364m.progressRadialOffset = -1;
            }
            String str = faceTecCustomization.j.retryScreenHeaderAttributedString;
            if (str != null && !str.isEmpty()) {
                di.f(true);
            }
            String str2 = faceTecCustomization.j.retryScreenSubtextAttributedString;
            if (str2 != null && !str2.isEmpty()) {
                di.h(true);
            }
            String str3 = faceTecCustomization.j.readyScreenHeaderAttributedString;
            if (str3 != null && !str3.isEmpty()) {
                di.j(true);
            }
            String str4 = faceTecCustomization.j.readyScreenSubtextAttributedString;
            if (str4 != null && !str4.isEmpty()) {
                di.g(true);
            }
            f9398a = faceTecCustomization;
            bd.b();
        }
    }

    public static void setDynamicDimmingCustomization(FaceTecCustomization faceTecCustomization) {
        f9400c = faceTecCustomization;
    }

    public static void setDynamicStrings(Map<Integer, String> map) {
        dg.c(map);
    }

    public static void setLowLightCustomization(FaceTecCustomization faceTecCustomization) {
        f9402e = faceTecCustomization;
    }

    public static void setMaxAuditTrailImages(FaceTecAuditTrailImagesToReturn faceTecAuditTrailImagesToReturn) {
        bh.f10060a = faceTecAuditTrailImagesToReturn;
    }

    @Deprecated
    public static void unload() {
        bh.a();
    }

    public static String version() {
        return "9.7.75";
    }

    private static boolean b(int i6) {
        boolean z9 = (i6 >= 2 && i6 <= 20) || i6 == -1;
        if (!z9) {
            aw.c("An error occurred while setting FaceTecCustomization due to a stroke width value set outside allowed range. Reverting stroke width value to default.");
        }
        return z9;
    }

    private static boolean c(int i6) {
        boolean z9 = (i6 >= 0 && i6 <= 40) || i6 == -1;
        if (!z9) {
            aw.c("An error occurred while setting FaceTecCustomization due to a corner radius value set outside allowed range. Reverting corner radius value to default.");
        }
        return z9;
    }
}
