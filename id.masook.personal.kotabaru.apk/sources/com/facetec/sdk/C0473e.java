package com.facetec.sdk;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ViewConfiguration;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.facetec.sdk.e  reason: case insensitive filesystem */
final class C0473e {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10 = 0;
    private static int $11 = 1;

    /* renamed from: b  reason: collision with root package name */
    private static C0002e f11015b = C0002e.Old;

    /* renamed from: c  reason: collision with root package name */
    private static byte[] f11016c = null;

    /* renamed from: d  reason: collision with root package name */
    private static C0473e f11017d = null;

    /* renamed from: f  reason: collision with root package name */
    private static Object f11018f = new Object();

    /* renamed from: g  reason: collision with root package name */
    private static /* synthetic */ boolean f11019g = true;

    /* renamed from: h  reason: collision with root package name */
    private static int f11020h = 0;

    /* renamed from: i  reason: collision with root package name */
    private static int f11021i = 1;
    private static int[] j;

    /* renamed from: m  reason: collision with root package name */
    private static int f11022m;

    /* renamed from: n  reason: collision with root package name */
    private static int f11023n;

    /* renamed from: a  reason: collision with root package name */
    private c f11024a = new c();

    /* renamed from: e  reason: collision with root package name */
    private C0515z f11025e;

    /* renamed from: com.facetec.sdk.e$5  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass5 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f11026a;

        /* JADX WARNING: Can't wrap try/catch for region: R(18:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|18) */
        /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.facetec.sdk.e$c$a[] r0 = com.facetec.sdk.C0473e.c.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f11026a = r0
                com.facetec.sdk.e$c$a r1 = com.facetec.sdk.C0473e.c.a.ID     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f11026a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.facetec.sdk.e$c$a r1 = com.facetec.sdk.C0473e.c.a.APP_SEND_DIAGNOSTICS     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f11026a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.facetec.sdk.e$c$a r1 = com.facetec.sdk.C0473e.c.a.DIAGNOSTICS_SIZE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f11026a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.facetec.sdk.e$c$a r1 = com.facetec.sdk.C0473e.c.a.CACHE_KEY     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f11026a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.facetec.sdk.e$c$a r1 = com.facetec.sdk.C0473e.c.a.IS_VERSION_DEPRECATED     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f11026a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.facetec.sdk.e$c$a r1 = com.facetec.sdk.C0473e.c.a.RECENT_FAILURES     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f11026a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.facetec.sdk.e$c$a r1 = com.facetec.sdk.C0473e.c.a.APPLICATION_ID     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f11026a     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.facetec.sdk.e$c$a r1 = com.facetec.sdk.C0473e.c.a.IS_LATEST_VERSION     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.C0473e.AnonymousClass5.<clinit>():void");
        }
    }

    /* renamed from: com.facetec.sdk.e$c */
    public static class c {

        /* renamed from: g  reason: collision with root package name */
        public static int f11027g;

        /* renamed from: h  reason: collision with root package name */
        public static int f11028h;

        /* renamed from: a  reason: collision with root package name */
        Boolean f11029a;

        /* renamed from: b  reason: collision with root package name */
        Integer f11030b = 10;

        /* renamed from: c  reason: collision with root package name */
        String f11031c;

        /* renamed from: d  reason: collision with root package name */
        String f11032d;

        /* renamed from: e  reason: collision with root package name */
        Boolean f11033e;

        /* renamed from: f  reason: collision with root package name */
        Integer f11034f;

        /* renamed from: i  reason: collision with root package name */
        private Boolean f11035i;
        Integer j;

        /* renamed from: com.facetec.sdk.e$c$a */
        public enum a {
            ID("id"),
            APP_SEND_DIAGNOSTICS("sd"),
            DIAGNOSTICS_SIZE("ds"),
            CACHE_KEY("ck"),
            IS_VERSION_DEPRECATED("vd"),
            RECENT_FAILURES("rf"),
            APPLICATION_ID("ai"),
            IS_LATEST_VERSION("lv");
            

            /* renamed from: h  reason: collision with root package name */
            final String f11044h;

            private a(String str) {
                this.f11044h = str;
            }
        }

        public c() {
            Boolean bool = Boolean.FALSE;
            this.f11029a = bool;
            this.f11033e = bool;
            this.f11035i = Boolean.TRUE;
        }

        public static int c() {
            int i6 = f11027g;
            int i9 = i6 % 9757950;
            f11027g = i6 + 1;
            if (i9 != 0) {
                return f11028h;
            }
            int uptimeMillis = (int) SystemClock.uptimeMillis();
            f11028h = uptimeMillis;
            return uptimeMillis;
        }

        public static c e(JSONObject jSONObject) {
            c cVar = new c();
            for (a aVar : a.values()) {
                switch (AnonymousClass5.f11026a[aVar.ordinal()]) {
                    case 1:
                        cVar.f11031c = jSONObject.getString(aVar.f11044h);
                        break;
                    case 2:
                        cVar.f11029a = Boolean.valueOf(jSONObject.getBoolean(aVar.f11044h));
                        break;
                    case 3:
                        cVar.f11030b = Integer.valueOf(jSONObject.getInt(aVar.f11044h));
                        break;
                    case 4:
                        cVar.f11032d = jSONObject.getString(aVar.f11044h);
                        break;
                    case 5:
                        cVar.f11033e = Boolean.valueOf(jSONObject.getBoolean(aVar.f11044h));
                        break;
                    case 6:
                        cVar.f11034f = Integer.valueOf(jSONObject.getInt(aVar.f11044h));
                        break;
                    case 7:
                        cVar.j = Integer.valueOf(jSONObject.getInt(aVar.f11044h));
                        break;
                    case 8:
                        cVar.f11035i = Boolean.valueOf(jSONObject.getBoolean(aVar.f11044h));
                        break;
                }
            }
            return cVar;
        }

        public final String b() {
            JSONObject jSONObject = new JSONObject();
            try {
                for (a aVar : a.values()) {
                    switch (AnonymousClass5.f11026a[aVar.ordinal()]) {
                        case 1:
                            jSONObject.put(aVar.f11044h, this.f11031c);
                            break;
                        case 2:
                            jSONObject.put(aVar.f11044h, this.f11029a);
                            break;
                        case 3:
                            jSONObject.put(aVar.f11044h, this.f11030b);
                            break;
                        case 4:
                            jSONObject.put(aVar.f11044h, this.f11032d);
                            break;
                        case 5:
                            jSONObject.put(aVar.f11044h, this.f11033e);
                            break;
                        case 6:
                            jSONObject.put(aVar.f11044h, this.f11034f);
                            break;
                        case 7:
                            jSONObject.put(aVar.f11044h, this.j);
                            break;
                        case 8:
                            jSONObject.put(aVar.f11044h, this.f11035i);
                            break;
                    }
                }
            } catch (JSONException e9) {
                e9.printStackTrace();
            }
            return jSONObject.toString();
        }
    }

    /* renamed from: com.facetec.sdk.e$e  reason: collision with other inner class name */
    public enum C0002e {
        Old,
        New
    }

    /* JADX WARNING: Removed duplicated region for block: B:7:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$c(byte r4, byte r5, byte r6) {
        /*
            int r5 = r5 * 4
            int r0 = r5 + 1
            int r4 = r4 * 3
            int r4 = 4 - r4
            byte[] r1 = $$a
            int r6 = r6 * 2
            int r6 = r6 + 100
            byte[] r0 = new byte[r0]
            r2 = -1
            if (r1 != 0) goto L_0x0015
            r3 = r5
            goto L_0x0025
        L_0x0015:
            int r2 = r2 + 1
            byte r3 = (byte) r6
            r0[r2] = r3
            if (r2 != r5) goto L_0x0023
            java.lang.String r4 = new java.lang.String
            r5 = 0
            r4.<init>(r0, r5)
            return r4
        L_0x0023:
            byte r3 = r1[r4]
        L_0x0025:
            int r4 = r4 + 1
            int r6 = r6 + r3
            goto L_0x0015
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.C0473e.$$c(byte, byte, byte):java.lang.String");
    }

    static {
        init$0();
        f11022m = 0;
        f11023n = 1;
        b();
        f11023n = (f11022m + 79) % 128;
        int i6 = f11023n + 31;
        f11022m = i6 % 128;
        if (i6 % 2 != 0) {
            int i9 = 25 / 0;
        }
    }

    private C0473e(Context context) {
        this.f11025e = new C0515z(context);
        try {
            String g5 = g(context);
            byte[] f9 = f(context);
            byte[] a3 = new af(f9).a(bi.e(context, g5));
            JSONObject jSONObject = new JSONObject(new String(a3, 0, a3.length, StandardCharsets.UTF_8));
            Object[] objArr = new Object[1];
            k(new int[]{-225769208, 1433791421, 787899392, 962979663}, 8 - (ViewConfiguration.getFadingEdgeLength() >> 16), objArr);
            String optString = jSONObject.optString(((String) objArr[0]).intern(), "");
            Object[] objArr2 = new Object[1];
            k(new int[]{386543611, 1391213394, -643280996, 146570890}, 6 - (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)), objArr2);
            JSONObject optJSONObject = jSONObject.optJSONObject(((String) objArr2[0]).intern());
            if (!optString.isEmpty()) {
                this.f11024a = c.e(new JSONObject(optString));
            }
            if (optJSONObject != null) {
                this.f11025e = C0515z.a(context, optJSONObject.toString());
            }
        } catch (FileNotFoundException unused) {
        } catch (Exception e9) {
            C0493o.d(e9);
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(7:2|3|4|5|7|8|9) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0011 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static synchronized com.facetec.sdk.C0473e.C0002e a(android.content.Context r2) {
        /*
            java.lang.Class<com.facetec.sdk.e> r0 = com.facetec.sdk.C0473e.class
            monitor-enter(r0)
            int r1 = f11020h     // Catch:{ all -> 0x000f }
            int r1 = r1 + 35
            int r1 = r1 % 128
            f11021i = r1     // Catch:{ all -> 0x000f }
            j(r2)     // Catch:{ Exception -> 0x0011 }
            goto L_0x0011
        L_0x000f:
            r2 = move-exception
            goto L_0x001d
        L_0x0011:
            com.facetec.sdk.e$e r2 = f11015b     // Catch:{ all -> 0x000f }
            int r1 = f11021i     // Catch:{ all -> 0x000f }
            int r1 = r1 + 7
            int r1 = r1 % 128
            f11020h = r1     // Catch:{ all -> 0x000f }
            monitor-exit(r0)
            return r2
        L_0x001d:
            monitor-exit(r0)     // Catch:{ all -> 0x000f }
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.C0473e.a(android.content.Context):com.facetec.sdk.e$e");
    }

    private void b(Context context) {
        if (!f11019g) {
            f11021i = (f11020h + 23) % 128;
            if (Thread.currentThread().equals(Looper.getMainLooper().getThread())) {
                throw new AssertionError();
            }
        }
        f11017d = this;
        JSONObject jSONObject = new JSONObject();
        String b9 = this.f11024a.b();
        Object[] objArr = new Object[1];
        k(new int[]{-225769208, 1433791421, 787899392, 962979663}, 8 - TextUtils.indexOf("", ""), objArr);
        jSONObject.put(((String) objArr[0]).intern(), b9);
        Object[] objArr2 = new Object[1];
        k(new int[]{386543611, 1391213394, -643280996, 146570890}, (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 5, objArr2);
        jSONObject.put(((String) objArr2[0]).intern(), this.f11025e.d());
        Object[] objArr3 = new Object[1];
        k(new int[]{1372653229, -801189259, 1112692735, 156516682}, 5 - ImageFormat.getBitsPerPixel(0), objArr3);
        jSONObject.put(((String) objArr3[0]).intern(), ba.e(16, 32));
        bi.e(context, g(context), f(context), jSONObject.toString().getBytes(StandardCharsets.UTF_8));
        f11020h = (f11021i + 83) % 128;
    }

    public static byte[] c(Context context) {
        synchronized (f11018f) {
            try {
                if (f11016c == null) {
                    f11016c = j(context);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bk.e(f11016c);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: android.content.Context} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: com.facetec.sdk.z} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: android.content.Context} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: android.content.Context} */
    /* JADX WARNING: Can't wrap try/catch for region: R(4:11|12|13|14) */
    /* JADX WARNING: Code restructure failed: missing block: B:12:?, code lost:
        r1 = new com.facetec.sdk.C0515z(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0023, code lost:
        return r1;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x001d */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static synchronized com.facetec.sdk.C0515z d(android.content.Context r2) {
        /*
            java.lang.Class<com.facetec.sdk.e> r0 = com.facetec.sdk.C0473e.class
            monitor-enter(r0)
            int r1 = f11021i     // Catch:{ all -> 0x001b }
            int r1 = r1 + 15
            int r1 = r1 % 128
            f11020h = r1     // Catch:{ all -> 0x001b }
            com.facetec.sdk.e r1 = e(r2)     // Catch:{ Exception -> 0x001d }
            com.facetec.sdk.z r2 = r1.f11025e     // Catch:{ Exception -> 0x001d }
            int r1 = f11021i     // Catch:{ all -> 0x001b }
            int r1 = r1 + 35
            int r1 = r1 % 128
            f11020h = r1     // Catch:{ all -> 0x001b }
            monitor-exit(r0)
            return r2
        L_0x001b:
            r2 = move-exception
            goto L_0x0024
        L_0x001d:
            com.facetec.sdk.z r1 = new com.facetec.sdk.z     // Catch:{ all -> 0x001b }
            r1.<init>(r2)     // Catch:{ all -> 0x001b }
            monitor-exit(r0)
            return r1
        L_0x0024:
            monitor-exit(r0)     // Catch:{ all -> 0x001b }
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.C0473e.d(android.content.Context):com.facetec.sdk.z");
    }

    private static synchronized C0473e e(Context context) {
        C0473e eVar;
        synchronized (C0473e.class) {
            try {
                int i6 = f11021i + 93;
                f11020h = i6 % 128;
                if (i6 % 2 == 0) {
                    if (f11017d == null) {
                        f11017d = new C0473e(context);
                        f11020h = (f11021i + 9) % 128;
                    }
                    eVar = f11017d;
                } else {
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }

    private static byte[] f(Context context) {
        int i6 = f11021i + 111;
        f11020h = i6 % 128;
        if (i6 % 2 != 0) {
            byte[] c9 = c(context);
            Object[] objArr = new Object[1];
            k(new int[]{-1765743616, -745498606, -1099353921, -328209754, -933055964, -870612912, -642839465, 286196317}, (ViewConfiguration.getKeyRepeatTimeout() * 85) + 15, objArr);
            return bk.d(c9, ((String) objArr[0]).intern());
        }
        byte[] c10 = c(context);
        Object[] objArr2 = new Object[1];
        k(new int[]{-1765743616, -745498606, -1099353921, -328209754, -933055964, -870612912, -642839465, 286196317}, 14 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), objArr2);
        return bk.d(c10, ((String) objArr2[0]).intern());
    }

    private static String g(Context context) {
        int i6 = f11021i + 79;
        f11020h = i6 % 128;
        if (i6 % 2 != 0) {
            byte[] c9 = c(context);
            Object[] objArr = new Object[1];
            k(new int[]{-1765743616, -745498606, -1099353921, -328209754, -1059903754, -1304155527, 940394219, -1972370154}, 23 >> (ViewConfiguration.getScrollBarSize() << 47), objArr);
            return bk.c(c9, ((String) objArr[0]).intern());
        }
        byte[] c10 = c(context);
        Object[] objArr2 = new Object[1];
        k(new int[]{-1765743616, -745498606, -1099353921, -328209754, -1059903754, -1304155527, 940394219, -1972370154}, 13 - (ViewConfiguration.getScrollBarSize() >> 8), objArr2);
        return bk.c(c10, ((String) objArr2[0]).intern());
    }

    public static void init$0() {
        $$a = new byte[]{Framer.ENTER_FRAME_PREFIX, 82, 65, -58};
        $$b = 217;
    }

    private static byte[] j(Context context) {
        ContentResolver contentResolver = context.getContentResolver();
        Object[] objArr = new Object[1];
        k(new int[]{1737973374, 729428898, 52446758, -10192758, 828361323, -1510425673}, 10 - (Process.myTid() >> 22), objArr);
        String string = Settings.Secure.getString(contentResolver, ((String) objArr[0]).intern());
        StringBuilder sb = new StringBuilder();
        sb.append(context.getPackageName());
        sb.append(string);
        Object[] objArr2 = new Object[1];
        k(new int[]{-1624282231, 445595123, 1448144373, 1576128990, -1528839615, 1449381368}, (ViewConfiguration.getJumpTapTimeout() >> 16) + 10, objArr2);
        sb.append(((String) objArr2[0]).intern());
        String b9 = bk.b(sb.toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(context.getPackageName());
        sb2.append(string);
        Object[] objArr3 = new Object[1];
        k(new int[]{-971143426, -597145268}, 3 - Process.getGidForName(""), objArr3);
        sb2.append(((String) objArr3[0]).intern());
        String b10 = bk.b(sb2.toString());
        try {
            byte[] e9 = bi.e(context, b9);
            if (e9.length > 0) {
                int i6 = f11020h + 45;
                f11021i = i6 % 128;
                if (i6 % 2 == 0) {
                    try {
                        f11015b = C0002e.values()[(byte) context.openFileInput(b10).read()];
                        int i9 = 94 / 0;
                    } catch (Exception unused) {
                    }
                } else {
                    f11015b = C0002e.values()[(byte) context.openFileInput(b10).read()];
                }
                return e9;
            }
            f11020h = (f11021i + 125) % 128;
            byte[] d9 = ba.d(32, 128);
            bi.c(context, b9, d9);
            C0002e eVar = C0002e.New;
            f11015b = eVar;
            FileOutputStream openFileOutput = context.openFileOutput(b10, 0);
            openFileOutput.write((byte) eVar.ordinal());
            openFileOutput.close();
            return d9;
        } catch (FileNotFoundException unused2) {
        }
    }

    private static void k(int[] iArr, int i6, Object[] objArr) {
        Class<Object> cls;
        int[] iArr2;
        int[] iArr3 = iArr;
        int i9 = 0;
        int i10 = 1;
        gz gzVar = new gz();
        char[] cArr = new char[4];
        char[] cArr2 = new char[(iArr3.length * 2)];
        int[] iArr4 = j;
        int i11 = -1061859755;
        float f9 = 0.0f;
        if (iArr4 != null) {
            int i12 = $11;
            $10 = (i12 + 79) % 128;
            int length = iArr4.length;
            int[] iArr5 = new int[length];
            $10 = (i12 + 27) % 128;
            int i13 = 0;
            while (i13 < length) {
                try {
                    Object[] objArr2 = new Object[1];
                    objArr2[i9] = Integer.valueOf(iArr4[i13]);
                    Object c9 = jf.c(i11);
                    if (c9 == null) {
                        byte b9 = (byte) i9;
                        byte b10 = (byte) b9;
                        c9 = jf.c((TypedValue.complexToFraction(i9, f9, f9) > f9 ? 1 : (TypedValue.complexToFraction(i9, f9, f9) == f9 ? 0 : -1)) + 24, (char) (Process.myTid() >> 22), 1178 - TextUtils.getCapsMode("", i9, i9), 271452795, false, $$c(b9, b10, (byte) b10), new Class[]{Integer.TYPE});
                    }
                    iArr5[i13] = ((Integer) ((Method) c9).invoke((Object) null, objArr2)).intValue();
                    i13++;
                    i9 = 0;
                    i11 = -1061859755;
                    f9 = 0.0f;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th;
                }
            }
            iArr4 = iArr5;
        }
        int length2 = iArr4.length;
        int[] iArr6 = new int[length2];
        int[] iArr7 = j;
        if (iArr7 != null) {
            int length3 = iArr7.length;
            int[] iArr8 = new int[length3];
            int i14 = 0;
            while (i14 < length3) {
                Object[] objArr3 = new Object[i10];
                objArr3[0] = Integer.valueOf(iArr7[i14]);
                Object c10 = jf.c(-1061859755);
                if (c10 == null) {
                    byte b11 = (byte) 0;
                    byte b12 = (byte) b11;
                    iArr2 = iArr7;
                    c10 = jf.c(24 - (ViewConfiguration.getEdgeSlop() >> 16), (char) Color.red(0), 1179 - (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)), 271452795, false, $$c(b11, b12, (byte) b12), new Class[]{Integer.TYPE});
                } else {
                    iArr2 = iArr7;
                }
                iArr8[i14] = ((Integer) ((Method) c10).invoke((Object) null, objArr3)).intValue();
                i14++;
                iArr7 = iArr2;
                i10 = 1;
            }
            iArr7 = iArr8;
        } else {
            int[] iArr9 = iArr7;
        }
        char c11 = 0;
        System.arraycopy(iArr7, 0, iArr6, 0, length2);
        gzVar.f11767e = 0;
        while (true) {
            int i15 = gzVar.f11767e;
            if (i15 < iArr3.length) {
                int i16 = iArr3[i15];
                int i17 = 16;
                char c12 = (char) (i16 >> 16);
                cArr[c11] = c12;
                char c13 = (char) i16;
                cArr[1] = c13;
                char c14 = (char) (iArr3[i15 + 1] >> 16);
                cArr[2] = c14;
                char c15 = (char) iArr3[i15 + 1];
                cArr[3] = c15;
                gzVar.f11765a = (c12 << 16) + c13;
                gzVar.f11766d = (c14 << 16) + c15;
                gz.c(iArr6);
                int i18 = 0;
                while (true) {
                    cls = Object.class;
                    if (i18 >= i17) {
                        break;
                    }
                    int i19 = $11 + 45;
                    $10 = i19 % 128;
                    if (i19 % 2 != 0) {
                        int i20 = gzVar.f11765a ^ iArr6[i18];
                        gzVar.f11765a = i20;
                        int b13 = gz.b(i20);
                        Object[] objArr4 = new Object[4];
                        objArr4[3] = gzVar;
                        objArr4[2] = gzVar;
                        objArr4[1] = Integer.valueOf(b13);
                        objArr4[0] = gzVar;
                        Object c16 = jf.c(1049675146);
                        if (c16 == null) {
                            byte b14 = (byte) 0;
                            byte b15 = (byte) b14;
                            c16 = jf.c(-16777192 - Color.rgb(0, 0, 0), (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 546, -301235804, false, $$c(b14, b15, (byte) (b15 + 5)), new Class[]{cls, Integer.TYPE, cls, cls});
                        }
                        int intValue = ((Integer) ((Method) c16).invoke((Object) null, objArr4)).intValue();
                        gzVar.f11765a = gzVar.f11766d;
                        gzVar.f11766d = intValue;
                        i18 += 107;
                    } else {
                        int i21 = gzVar.f11765a ^ iArr6[i18];
                        gzVar.f11765a = i21;
                        int b16 = gz.b(i21);
                        Object[] objArr5 = new Object[4];
                        objArr5[3] = gzVar;
                        objArr5[2] = gzVar;
                        objArr5[1] = Integer.valueOf(b16);
                        objArr5[0] = gzVar;
                        Object c17 = jf.c(1049675146);
                        if (c17 == null) {
                            byte b17 = (byte) 0;
                            byte b18 = (byte) b17;
                            c17 = jf.c('H' - AndroidCharacter.getMirror('0'), (char) (ViewConfiguration.getWindowTouchSlop() >> 8), 546 - (ViewConfiguration.getWindowTouchSlop() >> 8), -301235804, false, $$c(b17, b18, (byte) (b18 + 5)), new Class[]{cls, Integer.TYPE, cls, cls});
                        }
                        int intValue2 = ((Integer) ((Method) c17).invoke((Object) null, objArr5)).intValue();
                        gzVar.f11765a = gzVar.f11766d;
                        gzVar.f11766d = intValue2;
                        i18++;
                    }
                    i17 = 16;
                }
                int i22 = gzVar.f11765a;
                int i23 = gzVar.f11766d;
                gzVar.f11765a = i23;
                gzVar.f11766d = i22;
                int i24 = i22 ^ iArr6[16];
                gzVar.f11766d = i24;
                int i25 = i23 ^ iArr6[17];
                gzVar.f11765a = i25;
                cArr[0] = (char) (i25 >>> 16);
                cArr[1] = (char) i25;
                cArr[2] = (char) (i24 >>> 16);
                cArr[3] = (char) i24;
                gz.c(iArr6);
                int i26 = gzVar.f11767e;
                cArr2[i26 * 2] = cArr[0];
                cArr2[(i26 * 2) + 1] = cArr[1];
                cArr2[(i26 * 2) + 2] = cArr[2];
                cArr2[(i26 * 2) + 3] = cArr[3];
                Object[] objArr6 = new Object[2];
                objArr6[1] = gzVar;
                objArr6[0] = gzVar;
                Object c18 = jf.c(727041434);
                if (c18 == null) {
                    byte b19 = (byte) 0;
                    c18 = jf.c(TextUtils.lastIndexOf("", '0', 0) + 24, (char) (32492 - (ViewConfiguration.getEdgeSlop() >> 16)), 2090 - AndroidCharacter.getMirror('0'), -70352460, false, $$c(b19, (byte) b19, (byte) $$a.length), new Class[]{cls, cls});
                }
                ((Method) c18).invoke((Object) null, objArr6);
                c11 = 0;
            } else {
                objArr[0] = new String(cArr2, 0, i6);
                return;
            }
        }
    }

    public static synchronized void a(Context context, C0515z zVar) {
        synchronized (C0473e.class) {
            int i6 = f11020h + 97;
            f11021i = i6 % 128;
            if (i6 % 2 != 0) {
                try {
                    C0473e e9 = e(context);
                    e9.f11025e = zVar;
                    e9.b(context);
                    int i9 = f11020h + 25;
                    f11021i = i9 % 128;
                    if (i9 % 2 == 0) {
                        int i10 = 89 / 0;
                    }
                } catch (Exception e10) {
                    C0493o.d(e10);
                }
            } else {
                C0473e e11 = e(context);
                e11.f11025e = zVar;
                e11.b(context);
                throw null;
            }
        }
    }

    public static synchronized void d(Context context, c cVar) {
        synchronized (C0473e.class) {
            int i6 = f11021i + 103;
            f11020h = i6 % 128;
            if (i6 % 2 == 0) {
                try {
                    C0473e e9 = e(context);
                    e9.f11024a = cVar;
                    e9.b(context);
                    int i9 = f11020h + 69;
                    f11021i = i9 % 128;
                    if (i9 % 2 == 0) {
                        throw null;
                    }
                } catch (Exception e10) {
                    C0493o.d(e10);
                }
            } else {
                C0473e e11 = e(context);
                e11.f11024a = cVar;
                e11.b(context);
                throw null;
            }
        }
    }

    public static int c() {
        int i6 = f11021i + 113;
        f11020h = i6 % 128;
        if (i6 % 2 == 0) {
            int intValue = e().f11030b.intValue();
            f11021i = (f11020h + 15) % 128;
            return intValue;
        }
        e().f11030b.intValue();
        throw null;
    }

    private static synchronized c e() {
        c cVar;
        synchronized (C0473e.class) {
            int i6 = f11020h;
            f11021i = (i6 + 75) % 128;
            C0473e eVar = f11017d;
            if (eVar != null) {
                cVar = eVar.f11024a;
                f11021i = (i6 + 111) % 128;
            } else {
                try {
                    Object[] objArr = new Object[1];
                    k(new int[]{551246039, -1176248000, 787899392, 962979663, -1876756247, -1440676576, 309783832, -337487771}, 16 - TextUtils.indexOf("", ""), objArr);
                    throw new RuntimeException(((String) objArr[0]).intern());
                } catch (Exception e9) {
                    C0493o.d(e9);
                    return new c();
                }
            }
        }
        return cVar;
    }

    public static void b() {
        j = new int[]{64693750, -2080142663, -621081944, 232771285, -1070939216, 122106442, 293075679, 575248613, 1124006992, -1664078630, -1898895991, 1716562559, -595973425, 1987703855, -256926794, 866218954, -1270846344, 1487302082};
    }

    public static boolean d() {
        int i6 = f11021i;
        f11020h = (i6 + 45) % 128;
        if (bd.f9992f) {
            f11020h = (i6 + 45) % 128;
            return true;
        }
        boolean booleanValue = e().f11029a.booleanValue();
        int i9 = f11020h + 111;
        f11021i = i9 % 128;
        if (i9 % 2 == 0) {
            int i10 = 84 / 0;
        }
        return booleanValue;
    }
}
