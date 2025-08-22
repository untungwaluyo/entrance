package com.facetec.sdk;

import android.content.Context;
import android.hardware.Camera;
import android.os.Build;
import android.util.Size;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.facetec.sdk.k  reason: case insensitive filesystem */
final class C0485k {

    /* renamed from: a  reason: collision with root package name */
    static JSONObject f11939a = new JSONObject();

    /* renamed from: b  reason: collision with root package name */
    static JSONObject f11940b = new JSONObject();

    /* renamed from: c  reason: collision with root package name */
    static String f11941c = "";

    /* renamed from: d  reason: collision with root package name */
    static int f11942d = 1;

    /* renamed from: e  reason: collision with root package name */
    static int f11943e = 0;

    /* renamed from: f  reason: collision with root package name */
    static String f11944f = "";

    /* renamed from: g  reason: collision with root package name */
    static boolean f11945g = false;

    /* renamed from: h  reason: collision with root package name */
    private static String f11946h = "";

    /* renamed from: i  reason: collision with root package name */
    static int f11947i = 0;
    private static final List<String> j = Arrays.asList(new String[]{"ro_kernel", "ro_product", "ro_boot", "ro_hardware", "ro_build"});

    /* renamed from: k  reason: collision with root package name */
    private static String f11948k = "";

    /* renamed from: l  reason: collision with root package name */
    private static String f11949l = "";

    /* renamed from: m  reason: collision with root package name */
    private static String f11950m = "";

    /* renamed from: o  reason: collision with root package name */
    private static StringBuilder f11951o = new StringBuilder();

    /* renamed from: com.facetec.sdk.k$5  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass5 {

        /* renamed from: e  reason: collision with root package name */
        static final /* synthetic */ int[] f11952e;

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
                com.facetec.sdk.FaceTecSDK$c[] r0 = com.facetec.sdk.FaceTecSDK.c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f11952e = r0
                com.facetec.sdk.FaceTecSDK$c r1 = com.facetec.sdk.FaceTecSDK.c.NORMAL     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f11952e     // Catch:{ NoSuchFieldError -> 0x001d }
                com.facetec.sdk.FaceTecSDK$c r1 = com.facetec.sdk.FaceTecSDK.c.BRIGHT_LIGHT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f11952e     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.facetec.sdk.FaceTecSDK$c r1 = com.facetec.sdk.FaceTecSDK.c.LOW_LIGHT_FROM_PHX_FACE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f11952e     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.facetec.sdk.FaceTecSDK$c r1 = com.facetec.sdk.FaceTecSDK.c.LOW_LIGHT_FROM_PHX_ENV     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f11952e     // Catch:{ NoSuchFieldError -> 0x003e }
                com.facetec.sdk.FaceTecSDK$c r1 = com.facetec.sdk.FaceTecSDK.c.LOW_LIGHT_FROM_SENSOR     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.C0485k.AnonymousClass5.<clinit>():void");
        }
    }

    public static void a() {
        cp.c(as.f9801T, f11940b.toString());
        cp.c(as.f9804W, f11939a.toString());
        cp.E(as.f9803V, f11945g ? 1 : 0);
    }

    public static void b() {
        cp.E(as.ab, f11943e);
        cp.E(as.ag, f11947i);
    }

    public static void c() {
        cp.L(as.f9803V, f11945g ? 1 : 0);
    }

    public static void d() {
        cp.H(as.f9790H, String.valueOf(av.e("BT")));
        cp.H(as.f9794L, String.valueOf(av.e("RWT")));
        cp.H(as.f9795M, String.valueOf(av.e("CTOT")));
        cp.H(as.f9793K, String.valueOf(av.e("CLOT")));
        cp.H(as.f9800S, String.valueOf(av.e("CTCPT")));
        cp.H(as.Q, String.valueOf(av.e("CLCPT")));
        cp.H(as.f9798P, String.valueOf(av.e("CTCCST")));
        cp.H(as.f9797O, String.valueOf(av.e("CTPRT")));
        cp.H(as.f9799R, String.valueOf(av.e("CTFFT")));
        cp.H(as.f9805X, String.valueOf(av.e("CLFFT")));
    }

    public static void e() {
        cp.E(as.f9827u, f11942d);
        cp.H(as.f9783A, f11946h);
        cp.H(as.f9786D, f11949l);
        cp.H(as.f9785C, f11948k);
        cp.H(as.f9831z, f11950m);
    }

    public static void f() {
        cp.H(as.f9830y, f11944f);
        cp.K(as.f9830y, f11944f);
    }

    public static void g() {
        cp.K(as.as, Build.FINGERPRINT);
        cp.K(as.ax, Build.MANUFACTURER);
        cp.K(as.az, Build.BRAND);
        cp.K(as.aB, Build.BOOTLOADER);
        cp.L(as.aA, Build.VERSION.SDK_INT);
        cp.K(as.ay, Arrays.toString(Build.SUPPORTED_ABIS));
        cp.K(as.f9783A, f11946h);
        cp.K(as.f9786D, f11949l);
        cp.K(as.f9785C, f11948k);
        cp.K(as.f9831z, f11950m);
    }

    public static void h() {
        int i6 = AnonymousClass5.f11952e[FaceTecSDK.f9399b.ordinal()];
        if (i6 == 1) {
            c(0);
        } else if (i6 == 2) {
            c(4);
        } else if (i6 == 3) {
            c(1);
        } else if (i6 == 4) {
            c(2);
        } else if (i6 == 5) {
            c(3);
        }
    }

    public static void j() {
        int i6 = AnonymousClass5.f11952e[FaceTecSDK.f9399b.ordinal()];
        if (i6 == 3 || i6 == 4 || i6 == 5) {
            boolean z9 = new de().f10785d;
            cp.E(as.af, z9 ? 1 : 0);
            cp.L(as.af, z9);
        }
    }

    private static void c(int i6) {
        cp.E("dlm", i6);
        cp.L("dlm", i6);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00af, code lost:
        if (r2 == null) goto L_0x00b2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a(android.content.Context r9) {
        /*
            java.lang.String r0 = ""
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r2 = 0
            java.lang.Runtime r3 = java.lang.Runtime.getRuntime()     // Catch:{ IOException -> 0x0040 }
            java.lang.String r4 = "getprop"
            java.lang.Process r2 = r3.exec(r4)     // Catch:{ IOException -> 0x0040 }
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch:{ IOException -> 0x0040 }
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch:{ IOException -> 0x0040 }
            java.io.InputStream r5 = r2.getInputStream()     // Catch:{ IOException -> 0x0040 }
            r4.<init>(r5)     // Catch:{ IOException -> 0x0040 }
            r3.<init>(r4)     // Catch:{ IOException -> 0x0040 }
            java.lang.String r4 = r3.readLine()     // Catch:{ IOException -> 0x0040 }
        L_0x0024:
            if (r4 == 0) goto L_0x009c
            boolean r5 = r4.isEmpty()     // Catch:{ IOException -> 0x0040 }
            if (r5 != 0) goto L_0x009c
            java.lang.String r5 = "]: \\["
            java.lang.String[] r5 = r4.split(r5)     // Catch:{ IOException -> 0x0040 }
            int r6 = r5.length     // Catch:{ IOException -> 0x0040 }
            r7 = 2
            if (r6 == r7) goto L_0x0042
            java.lang.String r5 = ":"
            java.lang.String[] r5 = r4.split(r5)     // Catch:{ IOException -> 0x0040 }
            goto L_0x0042
        L_0x003d:
            r9 = move-exception
            goto L_0x00ca
        L_0x0040:
            r0 = move-exception
            goto L_0x00a0
        L_0x0042:
            int r6 = r5.length     // Catch:{ IOException -> 0x0040 }
            if (r6 < r7) goto L_0x008f
            r6 = 0
            r6 = r5[r6]     // Catch:{ IOException -> 0x0040 }
            java.lang.String r7 = "."
            java.lang.String r8 = "_"
            java.lang.String r6 = r6.replace(r7, r8)     // Catch:{ IOException -> 0x0040 }
            java.lang.String r7 = "["
            java.lang.String r6 = r6.replace(r7, r0)     // Catch:{ IOException -> 0x0040 }
            r7 = 1
            r5 = r5[r7]     // Catch:{ IOException -> 0x0040 }
            java.lang.String r7 = "]"
            java.lang.String r5 = r5.replace(r7, r0)     // Catch:{ IOException -> 0x0040 }
            java.util.List<java.lang.String> r7 = j     // Catch:{ IOException -> 0x0040 }
            java.util.Iterator r7 = r7.iterator()     // Catch:{ IOException -> 0x0040 }
        L_0x0065:
            boolean r8 = r7.hasNext()     // Catch:{ IOException -> 0x0040 }
            if (r8 == 0) goto L_0x008f
            java.lang.Object r8 = r7.next()     // Catch:{ IOException -> 0x0040 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ IOException -> 0x0040 }
            boolean r8 = r6.contains(r8)     // Catch:{ IOException -> 0x0040 }
            if (r8 == 0) goto L_0x0065
            boolean r8 = r5.isEmpty()     // Catch:{ IOException -> 0x0040 }
            if (r8 != 0) goto L_0x0065
            java.lang.StringBuilder r7 = f11951o     // Catch:{ IOException -> 0x0040 }
            r7.append(r6)     // Catch:{ IOException -> 0x0040 }
            java.lang.String r6 = ": "
            r7.append(r6)     // Catch:{ IOException -> 0x0040 }
            r7.append(r5)     // Catch:{ IOException -> 0x0040 }
            java.lang.String r5 = ", "
            r7.append(r5)     // Catch:{ IOException -> 0x0040 }
        L_0x008f:
            r1.append(r4)     // Catch:{ IOException -> 0x0040 }
            java.lang.String r4 = "\n"
            r1.append(r4)     // Catch:{ IOException -> 0x0040 }
            java.lang.String r4 = r3.readLine()     // Catch:{ IOException -> 0x0040 }
            goto L_0x0024
        L_0x009c:
            r2.destroy()
            goto L_0x00b2
        L_0x00a0:
            com.facetec.sdk.c r3 = com.facetec.sdk.C0469c.DEVICE_SYSTEM_PROPERTY_ANNOTATION_ERROR     // Catch:{ all -> 0x003d }
            java.lang.String r4 = "Error getting device system property: "
            java.lang.String r5 = java.lang.String.valueOf(r0)     // Catch:{ all -> 0x003d }
            java.lang.String r4 = r4.concat(r5)     // Catch:{ all -> 0x003d }
            com.facetec.sdk.C0497q.d((android.content.Context) r9, (com.facetec.sdk.C0469c) r3, (java.lang.String) r4, (java.lang.Throwable) r0)     // Catch:{ all -> 0x003d }
            if (r2 == 0) goto L_0x00b2
            goto L_0x009c
        L_0x00b2:
            int r9 = r1.length()
            if (r9 == 0) goto L_0x00be
            java.lang.String r9 = r1.toString()
            f11941c = r9
        L_0x00be:
            java.lang.StringBuilder r9 = f11951o
            java.lang.String r9 = r9.toString()
            java.lang.String r0 = com.facetec.sdk.as.f9807Z
            com.facetec.sdk.cp.K(r0, r9)
            return
        L_0x00ca:
            if (r2 == 0) goto L_0x00cf
            r2.destroy()
        L_0x00cf:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.C0485k.a(android.content.Context):void");
    }

    public static void e(Context context) {
        cp.H("duas", au.b(context));
    }

    public static void e(Size[] sizeArr) {
        if (f11948k.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (Size size : sizeArr) {
                sb.append(size.getWidth());
                sb.append("x");
                sb.append(size.getHeight());
                sb.append(",");
            }
            f11948k = sb.toString();
        }
    }

    public static void d(List<Camera.Size> list) {
        if (f11946h.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (Camera.Size next : list) {
                sb.append(next.width);
                sb.append("x");
                sb.append(next.height);
                sb.append(",");
            }
            f11946h = sb.toString();
        }
    }
}
