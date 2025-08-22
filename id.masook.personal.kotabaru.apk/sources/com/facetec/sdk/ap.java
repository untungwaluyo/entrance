package com.facetec.sdk;

import android.content.Context;
import android.graphics.Color;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ViewConfiguration;
import com.facetec.sdk.ey;
import com.facetec.sdk.fa;
import com.facetec.sdk.oc;
import java.io.File;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

final class ap {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10 = 0;
    private static int $11 = 1;

    /* renamed from: a  reason: collision with root package name */
    private static String f9753a = "";

    /* renamed from: b  reason: collision with root package name */
    private static String f9754b = "";

    /* renamed from: c  reason: collision with root package name */
    private static long f9755c;

    /* renamed from: d  reason: collision with root package name */
    private static boolean f9756d = false;

    /* renamed from: e  reason: collision with root package name */
    private static HashMap<String, Integer> f9757e;

    /* renamed from: f  reason: collision with root package name */
    private static int f9758f = 1;

    /* renamed from: h  reason: collision with root package name */
    private static int f9759h = 0;

    /* renamed from: i  reason: collision with root package name */
    private static int f9760i = 1;
    private static int j;

    /* renamed from: com.facetec.sdk.ap$3  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {

        /* renamed from: e  reason: collision with root package name */
        static final /* synthetic */ int[] f9761e;

        /* JADX WARNING: Can't wrap try/catch for region: R(42:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|42) */
        /* JADX WARNING: Code restructure failed: missing block: B:43:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x006c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0078 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0084 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0090 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x009c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x00a8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x00b4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x00c0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x00cc */
        /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x00d8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:39:0x00e4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.facetec.sdk.FaceTecSessionStatus[] r0 = com.facetec.sdk.FaceTecSessionStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f9761e = r0
                com.facetec.sdk.FaceTecSessionStatus r1 = com.facetec.sdk.FaceTecSessionStatus.NON_PRODUCTION_MODE_KEY_INVALID     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f9761e     // Catch:{ NoSuchFieldError -> 0x001d }
                com.facetec.sdk.FaceTecSessionStatus r1 = com.facetec.sdk.FaceTecSessionStatus.NON_PRODUCTION_MODE_NETWORK_REQUIRED     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f9761e     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.facetec.sdk.FaceTecSessionStatus r1 = com.facetec.sdk.FaceTecSessionStatus.USER_CANCELLED     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f9761e     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.facetec.sdk.FaceTecSessionStatus r1 = com.facetec.sdk.FaceTecSessionStatus.USER_CANCELLED_VIA_HARDWARE_BUTTON     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f9761e     // Catch:{ NoSuchFieldError -> 0x003e }
                com.facetec.sdk.FaceTecSessionStatus r1 = com.facetec.sdk.FaceTecSessionStatus.SESSION_COMPLETED_SUCCESSFULLY     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f9761e     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.facetec.sdk.FaceTecSessionStatus r1 = com.facetec.sdk.FaceTecSessionStatus.SESSION_UNSUCCESSFUL     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f9761e     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.facetec.sdk.FaceTecSessionStatus r1 = com.facetec.sdk.FaceTecSessionStatus.CAMERA_PERMISSION_DENIED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f9761e     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.facetec.sdk.FaceTecSessionStatus r1 = com.facetec.sdk.FaceTecSessionStatus.ENCRYPTION_KEY_INVALID     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f9761e     // Catch:{ NoSuchFieldError -> 0x006c }
                com.facetec.sdk.FaceTecSessionStatus r1 = com.facetec.sdk.FaceTecSessionStatus.TIMEOUT     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f9761e     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.facetec.sdk.FaceTecSessionStatus r1 = com.facetec.sdk.FaceTecSessionStatus.CONTEXT_SWITCH     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f9761e     // Catch:{ NoSuchFieldError -> 0x0084 }
                com.facetec.sdk.FaceTecSessionStatus r1 = com.facetec.sdk.FaceTecSessionStatus.CAMERA_INITIALIZATION_ISSUE     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r0 = f9761e     // Catch:{ NoSuchFieldError -> 0x0090 }
                com.facetec.sdk.FaceTecSessionStatus r1 = com.facetec.sdk.FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                int[] r0 = f9761e     // Catch:{ NoSuchFieldError -> 0x009c }
                com.facetec.sdk.FaceTecSessionStatus r1 = com.facetec.sdk.FaceTecSessionStatus.LANDSCAPE_MODE_NOT_ALLOWED     // Catch:{ NoSuchFieldError -> 0x009c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                int[] r0 = f9761e     // Catch:{ NoSuchFieldError -> 0x00a8 }
                com.facetec.sdk.FaceTecSessionStatus r1 = com.facetec.sdk.FaceTecSessionStatus.REVERSE_PORTRAIT_NOT_ALLOWED     // Catch:{ NoSuchFieldError -> 0x00a8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a8 }
                r2 = 14
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00a8 }
            L_0x00a8:
                int[] r0 = f9761e     // Catch:{ NoSuchFieldError -> 0x00b4 }
                com.facetec.sdk.FaceTecSessionStatus r1 = com.facetec.sdk.FaceTecSessionStatus.LOCKED_OUT     // Catch:{ NoSuchFieldError -> 0x00b4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b4 }
                r2 = 15
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00b4 }
            L_0x00b4:
                int[] r0 = f9761e     // Catch:{ NoSuchFieldError -> 0x00c0 }
                com.facetec.sdk.FaceTecSessionStatus r1 = com.facetec.sdk.FaceTecSessionStatus.MISSING_GUIDANCE_IMAGES     // Catch:{ NoSuchFieldError -> 0x00c0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c0 }
                r2 = 16
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00c0 }
            L_0x00c0:
                int[] r0 = f9761e     // Catch:{ NoSuchFieldError -> 0x00cc }
                com.facetec.sdk.FaceTecSessionStatus r1 = com.facetec.sdk.FaceTecSessionStatus.INITIALIZATION_NOT_COMPLETED     // Catch:{ NoSuchFieldError -> 0x00cc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00cc }
                r2 = 17
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00cc }
            L_0x00cc:
                int[] r0 = f9761e     // Catch:{ NoSuchFieldError -> 0x00d8 }
                com.facetec.sdk.FaceTecSessionStatus r1 = com.facetec.sdk.FaceTecSessionStatus.USER_CANCELLED_VIA_CLICKABLE_READY_SCREEN_SUBTEXT     // Catch:{ NoSuchFieldError -> 0x00d8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00d8 }
                r2 = 18
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00d8 }
            L_0x00d8:
                int[] r0 = f9761e     // Catch:{ NoSuchFieldError -> 0x00e4 }
                com.facetec.sdk.FaceTecSessionStatus r1 = com.facetec.sdk.FaceTecSessionStatus.SESSION_EXPIRED     // Catch:{ NoSuchFieldError -> 0x00e4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00e4 }
                r2 = 19
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00e4 }
            L_0x00e4:
                int[] r0 = f9761e     // Catch:{ NoSuchFieldError -> 0x00f0 }
                com.facetec.sdk.FaceTecSessionStatus r1 = com.facetec.sdk.FaceTecSessionStatus.DEVICE_NOT_SUPPORTED     // Catch:{ NoSuchFieldError -> 0x00f0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00f0 }
                r2 = 20
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00f0 }
            L_0x00f0:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ap.AnonymousClass3.<clinit>():void");
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0028  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$c(byte r7, int r8, short r9) {
        /*
            byte[] r0 = $$a
            int r7 = r7 * 4
            int r7 = 1 - r7
            int r8 = r8 * 2
            int r8 = 4 - r8
            int r9 = r9 * 3
            int r9 = r9 + 118
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L_0x0017
            r3 = r7
            r9 = r8
            r4 = 0
            goto L_0x002d
        L_0x0017:
            r3 = 0
        L_0x0018:
            r6 = r9
            r9 = r8
            r8 = r6
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r7) goto L_0x0028
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L_0x0028:
            byte r3 = r0[r9]
            r6 = r9
            r9 = r8
            r8 = r6
        L_0x002d:
            int r8 = r8 + 1
            int r9 = r9 + r3
            r3 = r4
            goto L_0x0018
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ap.$$c(byte, int, short):java.lang.String");
    }

    static {
        init$0();
        j = 0;
        c();
        j = (f9758f + 113) % 128;
    }

    public static String a() {
        int i6 = f9760i + 75;
        f9759h = i6 % 128;
        if (i6 % 2 == 0) {
            return f9757e.toString();
        }
        f9757e.toString();
        throw null;
    }

    public static /* synthetic */ Object b(int i6, int i9, int i10, int i11, int i12, Object[] objArr, int i13) {
        int i14 = ~i6;
        int i15 = ~i9;
        int i16 = (~(i14 | i13)) | (~(i14 | i15));
        int i17 = ~i13;
        int i18 = (~(i9 | i17 | i6)) | i16;
        int i19 = ~(i15 | i17);
        int i20 = -287309824 * i11;
        int i21 = (-1573388288 * i10) + i20 + (-1908015104 * i12) + (-1268883816 * i19) + (-1757199664 * i16) + (i18 * -1268883816) + (1118068377 * i6) + ((-639131287 * i13) - 2072313856);
        int i22 = (-141981132 * i10) + (-1228711472 * i11) + i13 + i6 + i12;
        int i23 = i22 * i22;
        int i24 = i16 * -976;
        int i25 = i19 * 488;
        int i26 = i12 * -646461009;
        int i27 = i11 * 1623110960;
        int i28 = i10 * -2035004020;
        int i29 = i23 * 33882112;
        int i30 = i29 + i28 + i27 + i26 + i25 + i24 + (i18 * 488) + (i6 * -646460521) + ((i13 * -646461497) - 273503129);
        return ((i30 * i30) * -1051394048) + ((-2138374144 * i23) + i21) != 1 ? a(objArr) : b(objArr);
    }

    public static void c() {
        f9755c = -4508584580159066944L;
    }

    public static void d(Context context) {
        f9759h = (f9760i + 39) % 128;
        if (!f9756d) {
            f9757e = new HashMap<>();
            f9759h = (f9760i + 93) % 128;
            for (FaceTecSessionStatus d9 : FaceTecSessionStatus.values()) {
                f9759h = (f9760i + 13) % 128;
                f9757e.put(d(d9), 0);
            }
            f9757e.put("FC", 1);
            f9754b = context.getPackageName();
            f9753a = Settings.Secure.getString(context.getContentResolver(), "android_id");
            int b9 = ey.AnonymousClass5.b();
            int d10 = fa.AnonymousClass17.d();
            b(14370566, b9, FaceTecInitialLoadingAnimationCustomization.b(), fa.AnonymousClass17.d(), d10, new Object[]{context}, -14370565);
            f9756d = true;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0026, code lost:
        r4 = d(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0030, code lost:
        if (f9757e.get(r4) != null) goto L_0x0044;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0032, code lost:
        f9760i = (f9759h + 33) % 128;
        f9757e.put(r4, 0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0044, code lost:
        r0 = f9757e;
        r0.put(r4, java.lang.Integer.valueOf(r0.get(r4).intValue() + 1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0059, code lost:
        e(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x005c, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0012, code lost:
        if (f9756d == false) goto L_0x0019;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0017, code lost:
        if (f9756d == false) goto L_0x0019;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void e(com.facetec.sdk.FaceTecSessionStatus r4, android.content.Context r5) {
        /*
            int r0 = f9759h
            int r1 = r0 + 113
            int r2 = r1 % 128
            f9760i = r2
            int r1 = r1 % 2
            r2 = 0
            if (r1 != 0) goto L_0x0015
            boolean r1 = f9756d
            r3 = 24
            int r3 = r3 / r2
            if (r1 != 0) goto L_0x0026
            goto L_0x0019
        L_0x0015:
            boolean r1 = f9756d
            if (r1 != 0) goto L_0x0026
        L_0x0019:
            int r0 = r0 + 121
            int r4 = r0 % 128
            f9760i = r4
            int r0 = r0 % 2
            if (r0 == 0) goto L_0x0024
            return
        L_0x0024:
            r4 = 0
            throw r4
        L_0x0026:
            java.lang.String r4 = d((com.facetec.sdk.FaceTecSessionStatus) r4)
            java.util.HashMap<java.lang.String, java.lang.Integer> r0 = f9757e
            java.lang.Object r0 = r0.get(r4)
            if (r0 != 0) goto L_0x0044
            int r0 = f9759h
            int r0 = r0 + 33
            int r0 = r0 % 128
            f9760i = r0
            java.util.HashMap<java.lang.String, java.lang.Integer> r0 = f9757e
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            r0.put(r4, r1)
            goto L_0x0059
        L_0x0044:
            java.util.HashMap<java.lang.String, java.lang.Integer> r0 = f9757e
            java.lang.Object r1 = r0.get(r4)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            int r1 = r1 + 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.put(r4, r1)
        L_0x0059:
            e(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ap.e(com.facetec.sdk.FaceTecSessionStatus, android.content.Context):void");
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void g(Context context) {
        f9759h = (f9760i + 5) % 128;
        try {
            d(context.getCacheDir());
            f9759h = (f9760i + 105) % 128;
        } catch (Exception e9) {
            ba.d(e9.getMessage());
        }
    }

    public static void init$0() {
        $$a = new byte[]{14, 75, -36, 121};
        $$b = 216;
    }

    private static void j(Context context) {
        int b9 = FaceTecInitialLoadingAnimationCustomization.b();
        int b10 = oc.e.b();
        int d9 = fa.AnonymousClass17.d();
        int d10 = en.d();
        byte[] d11 = bi.d(new File(context.getCacheDir(), b()), (byte[]) b(-1846698557, b9, d10, d9, b10, new Object[0], 1846698557));
        JSONObject jSONObject = new JSONObject(new String(d11, 0, d11.length, StandardCharsets.UTF_8));
        f9757e.clear();
        JSONObject optJSONObject = jSONObject.optJSONObject("history");
        if (optJSONObject != null) {
            f9759h = (f9760i + 53) % 128;
            Iterator<String> keys = optJSONObject.keys();
            int i6 = f9760i + 13;
            while (true) {
                f9759h = i6 % 128;
                if (!keys.hasNext()) {
                    break;
                }
                String next = keys.next();
                f9757e.put(next, Integer.valueOf(optJSONObject.optInt(next)));
                i6 = f9760i + 85;
            }
        }
        int i9 = f9760i + 11;
        f9759h = i9 % 128;
        if (i9 % 2 != 0) {
            throw null;
        }
    }

    private static void k(String str, int i6, Object[] objArr) {
        Object obj;
        int i9 = $10 + 73;
        $11 = i9 % 128;
        if (i9 % 2 != 0) {
            if (str != null) {
                obj = str.toCharArray();
            } else {
                obj = str;
            }
            hg hgVar = new hg();
            char[] b9 = hg.b(f9755c ^ -2999983094288759713L, (char[]) obj, i6);
            hgVar.f11805e = 4;
            while (true) {
                int i10 = hgVar.f11805e;
                if (i10 < b9.length) {
                    int i11 = i10 - 4;
                    hgVar.f11804d = i11;
                    long j5 = (long) (b9[i10] ^ b9[i10 % 4]);
                    long j9 = (long) i11;
                    try {
                        Object[] objArr2 = new Object[3];
                        objArr2[2] = Long.valueOf(f9755c);
                        objArr2[1] = Long.valueOf(j9);
                        objArr2[0] = Long.valueOf(j5);
                        Object c9 = jf.c(-797244403);
                        if (c9 == null) {
                            int indexOf = TextUtils.indexOf("", '0', 0, 0) + 25;
                            char gidForName = (char) (-1 - Process.getGidForName(""));
                            int rgb = -16776852 - Color.rgb(0, 0, 0);
                            byte b10 = (byte) 0;
                            byte b11 = (byte) b10;
                            String $$c = $$c(b10, b11, (byte) b11);
                            Class cls = Long.TYPE;
                            c9 = jf.c(indexOf, gidForName, rgb, 14696483, false, $$c, new Class[]{cls, cls, cls});
                        }
                        b9[i10] = ((Character) ((Method) c9).invoke((Object) null, objArr2)).charValue();
                        Object[] objArr3 = new Object[2];
                        objArr3[1] = hgVar;
                        objArr3[0] = hgVar;
                        Object c10 = jf.c(789480839);
                        if (c10 == null) {
                            Class<Object> cls2 = Object.class;
                            c10 = jf.c((ViewConfiguration.getScrollBarSize() >> 8) + 22, (char) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 61294), 192 - (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)), -6962775, false, "y", new Class[]{cls2, cls2});
                        }
                        ((Method) c10).invoke((Object) null, objArr3);
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause != null) {
                            throw cause;
                        }
                        throw th;
                    }
                } else {
                    String str2 = new String(b9, 4, b9.length - 4);
                    $11 = ($10 + 51) % 128;
                    objArr[0] = str2;
                    return;
                }
            }
        } else {
            throw null;
        }
    }

    public static int a(Context context) {
        f9759h = (f9760i + 23) % 128;
        if (!f9757e.containsKey("FC")) {
            b(context);
            f9759h = (f9760i + 51) % 128;
        }
        return f9757e.get("FC").intValue();
    }

    public static void b(Context context) {
        f9759h = (f9760i + 83) % 128;
        if (f9756d) {
            if (f9757e.get("FC") == null) {
                f9757e.put("FC", 1);
            } else {
                HashMap<String, Integer> hashMap = f9757e;
                hashMap.put("FC", Integer.valueOf(hashMap.get("FC").intValue() + 1));
            }
            e(context);
            int i6 = f9759h + 69;
            f9760i = i6 % 128;
            if (i6 % 2 == 0) {
                throw null;
            }
        }
    }

    private static void c(Context context) {
        int b9 = ey.AnonymousClass5.b();
        int d9 = fa.AnonymousClass17.d();
        int d10 = fa.AnonymousClass17.d();
        b(14370566, b9, FaceTecInitialLoadingAnimationCustomization.b(), d10, d9, new Object[]{context}, -14370565);
    }

    private static /* synthetic */ Object a(Object[] objArr) {
        StringBuilder sb = new StringBuilder();
        sb.append(f9754b);
        sb.append(f9753a);
        sb.append("history_key");
        byte[] e9 = bk.e(sb.toString());
        int i6 = f9759h + 33;
        f9760i = i6 % 128;
        if (i6 % 2 != 0) {
            return e9;
        }
        throw null;
    }

    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static /* synthetic */ java.lang.Object b(java.lang.Object[] r2) {
        /*
            r0 = 0
            r2 = r2[r0]
            android.content.Context r2 = (android.content.Context) r2
            int r0 = f9759h
            int r0 = r0 + 107
            int r1 = r0 % 128
            f9760i = r1
            int r0 = r0 % 2
            r1 = 0
            if (r0 == 0) goto L_0x0025
            j(r2)     // Catch:{ FileNotFoundException -> 0x0035, Exception -> 0x0023 }
            int r2 = f9760i
            int r2 = r2 + 103
            int r0 = r2 % 128
            f9759h = r0
            int r2 = r2 % 2
            if (r2 != 0) goto L_0x0022
            return r1
        L_0x0022:
            throw r1
        L_0x0023:
            r2 = move-exception
            goto L_0x002b
        L_0x0025:
            j(r2)     // Catch:{ FileNotFoundException -> 0x0035, Exception -> 0x0023 }
            throw r1     // Catch:{ Exception -> 0x0023, all -> 0x0029 }
        L_0x0029:
            r2 = move-exception
            throw r2
        L_0x002b:
            java.lang.String r0 = r2.getMessage()
            com.facetec.sdk.ba.d((java.lang.String) r0)
            r2.getStackTrace()
        L_0x0035:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ap.b(java.lang.Object[]):java.lang.Object");
    }

    private static void e(Context context) {
        f9760i = (f9759h + 33) % 128;
        if (context != null) {
            db.e(new L(context, 1));
            int i6 = f9759h + 91;
            f9760i = i6 % 128;
            if (i6 % 2 == 0) {
                int i9 = 33 / 0;
            }
        }
    }

    public static int d() {
        f9760i = (f9759h + 103) % 128;
        if (f9757e.containsKey("FC")) {
            return f9757e.get("FC").intValue();
        }
        f9759h = (f9760i + 85) % 128;
        return 0;
    }

    private static byte[] e() {
        int b9 = FaceTecInitialLoadingAnimationCustomization.b();
        int b10 = oc.e.b();
        int d9 = fa.AnonymousClass17.d();
        return (byte[]) b(-1846698557, b9, en.d(), d9, b10, new Object[0], 1846698557);
    }

    private static String b() {
        StringBuilder sb = new StringBuilder();
        sb.append(f9754b);
        sb.append(f9753a);
        sb.append("history_file_internal");
        String b9 = bk.b(sb.toString());
        f9760i = (f9759h + 109) % 128;
        return b9;
    }

    private static void d(File file) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("history", new JSONObject(f9757e));
        Object[] objArr = new Object[1];
        k("﹫茑雿쳱︙", Color.argb(0, 0, 0, 0) + 1, objArr);
        jSONObject.put(((String) objArr[0]).intern(), ba.e(16, 128));
        int b9 = FaceTecInitialLoadingAnimationCustomization.b();
        int b10 = oc.e.b();
        int d9 = fa.AnonymousClass17.d();
        int d10 = en.d();
        bi.b(new File(file, b()), (byte[]) b(-1846698557, b9, d10, d9, b10, new Object[0], 1846698557), jSONObject.toString().getBytes(StandardCharsets.UTF_8));
        f9759h = (f9760i + 39) % 128;
    }

    private static String d(FaceTecSessionStatus faceTecSessionStatus) {
        switch (AnonymousClass3.f9761e[faceTecSessionStatus.ordinal()]) {
            case 1:
                return "LI";
            case 2:
                return "DM";
            case 3:
                return "UC";
            case 4:
                f9759h = (f9760i + 13) % 128;
                return "CH";
            case 5:
                return "PS";
            case 6:
                return "NP";
            case 7:
                f9759h = (f9760i + 37) % 128;
                return "CD";
            case 8:
                return "EI";
            case 9:
                return "TO";
            case 10:
                return "CS";
            case 11:
                return "CE";
            case 12:
                return "IE";
            case 13:
                return "LA";
            case 14:
                return "RP";
            case 15:
                return "UL";
            case 16:
                return "GI";
            case 17:
                return "IN";
            case 18:
                return "RS";
            case 19:
                return "SE";
            case 20:
                return "DN";
            default:
                return "NA";
        }
    }
}
