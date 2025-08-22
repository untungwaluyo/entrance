package b3;

import I2.D;
import java.math.BigInteger;
import java.util.List;
import java.util.Locale;

public final class P extends J {

    /* renamed from: d  reason: collision with root package name */
    public String f8300d;

    /* renamed from: e  reason: collision with root package name */
    public String f8301e;

    /* renamed from: f  reason: collision with root package name */
    public int f8302f;

    /* renamed from: g  reason: collision with root package name */
    public String f8303g;

    /* renamed from: h  reason: collision with root package name */
    public String f8304h;

    /* renamed from: i  reason: collision with root package name */
    public long f8305i;
    public final long j;

    /* renamed from: k  reason: collision with root package name */
    public final long f8306k;

    /* renamed from: l  reason: collision with root package name */
    public List f8307l;

    /* renamed from: m  reason: collision with root package name */
    public String f8308m;

    /* renamed from: n  reason: collision with root package name */
    public int f8309n;

    /* renamed from: o  reason: collision with root package name */
    public String f8310o;

    /* renamed from: p  reason: collision with root package name */
    public String f8311p;

    /* renamed from: q  reason: collision with root package name */
    public long f8312q = 0;

    /* renamed from: r  reason: collision with root package name */
    public String f8313r = null;

    public P(C0389s0 s0Var, long j5, long j9) {
        super(s0Var);
        this.j = j5;
        this.f8306k = j9;
    }

    public final boolean p() {
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:106:0x0293  */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x02af  */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x02bb  */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x02c5  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0175  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0178  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0192  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x0195  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x01b3  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x01b5  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x01c8  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x01df  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x01e6  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x0227  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x022a  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x0243  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x0247 A[SYNTHETIC, Splitter:B:91:0x0247] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final b3.R1 q(java.lang.String r52) {
        /*
            r51 = this;
            r1 = r51
            r3 = 0
            r51.m()
            b3.R1 r44 = new b3.R1
            java.lang.String r5 = r51.s()
            java.lang.String r6 = r51.t()
            r51.n()
            java.lang.String r7 = r1.f8301e
            r51.n()
            int r0 = r1.f8302f
            long r8 = (long) r0
            r51.n()
            java.lang.String r0 = r1.f8303g
            I2.D.g(r0)
            java.lang.String r10 = r1.f8303g
            java.lang.Object r0 = r1.f2148b
            r4 = r0
            b3.s0 r4 = (b3.C0389s0) r4
            b3.g r0 = r4.f8735d
            r0.r()
            r51.n()
            r51.m()
            long r11 = r1.f8305i
            android.content.Context r13 = r4.f8732a
            b3.P1 r14 = r4.f8740i
            r15 = 0
            int r0 = (r11 > r15 ? 1 : (r11 == r15 ? 0 : -1))
            if (r0 != 0) goto L_0x00bd
            b3.C0389s0.j(r14)
            java.lang.String r0 = r13.getPackageName()
            r14.m()
            I2.D.d(r0)
            android.content.pm.PackageManager r11 = r13.getPackageManager()
            java.security.MessageDigest r12 = b3.P1.D()
            r17 = -1
            java.lang.Object r15 = r14.f2148b
            b3.s0 r15 = (b3.C0389s0) r15
            if (r12 != 0) goto L_0x006d
            b3.Y r0 = r15.f8737f
            b3.C0389s0.l(r0)
            java.lang.String r11 = "Could not get MD5 instance"
            b3.W r0 = r0.f8421g
            r0.a(r11)
        L_0x006a:
            r11 = r17
            goto L_0x00bb
        L_0x006d:
            if (r11 == 0) goto L_0x00b9
            boolean r0 = r14.Q(r13, r0)     // Catch:{ NameNotFoundException -> 0x009b }
            if (r0 != 0) goto L_0x00aa
            L1.d r0 = O2.b.a(r13)     // Catch:{ NameNotFoundException -> 0x009b }
            android.content.Context r11 = r15.f8732a     // Catch:{ NameNotFoundException -> 0x009b }
            java.lang.String r11 = r11.getPackageName()     // Catch:{ NameNotFoundException -> 0x009b }
            r2 = 64
            android.content.pm.PackageInfo r0 = r0.b(r2, r11)     // Catch:{ NameNotFoundException -> 0x009b }
            android.content.pm.Signature[] r0 = r0.signatures     // Catch:{ NameNotFoundException -> 0x009b }
            if (r0 == 0) goto L_0x009d
            int r2 = r0.length     // Catch:{ NameNotFoundException -> 0x009b }
            if (r2 <= 0) goto L_0x009d
            r0 = r0[r3]     // Catch:{ NameNotFoundException -> 0x009b }
            byte[] r0 = r0.toByteArray()     // Catch:{ NameNotFoundException -> 0x009b }
            byte[] r0 = r12.digest(r0)     // Catch:{ NameNotFoundException -> 0x009b }
            long r17 = b3.P1.E(r0)     // Catch:{ NameNotFoundException -> 0x009b }
            goto L_0x006a
        L_0x009b:
            r0 = move-exception
            goto L_0x00ad
        L_0x009d:
            b3.Y r0 = r15.f8737f     // Catch:{ NameNotFoundException -> 0x009b }
            b3.C0389s0.l(r0)     // Catch:{ NameNotFoundException -> 0x009b }
            b3.W r0 = r0.j     // Catch:{ NameNotFoundException -> 0x009b }
            java.lang.String r2 = "Could not get signatures"
            r0.a(r2)     // Catch:{ NameNotFoundException -> 0x009b }
            goto L_0x006a
        L_0x00aa:
            r17 = 0
            goto L_0x006a
        L_0x00ad:
            b3.Y r2 = r15.f8737f
            b3.C0389s0.l(r2)
            java.lang.String r11 = "Package name not found"
            b3.W r2 = r2.f8421g
            r2.b(r0, r11)
        L_0x00b9:
            r11 = 0
        L_0x00bb:
            r1.f8305i = r11
        L_0x00bd:
            r17 = r11
            boolean r0 = r4.b()
            b3.h0 r2 = r4.f8736e
            b3.C0389s0.j(r2)
            boolean r11 = r2.f8598s
            r12 = 1
            r21 = r11 ^ 1
            r51.m()
            boolean r11 = r4.b()
            r12 = 0
            b3.g r15 = r4.f8735d
            if (r11 != 0) goto L_0x00e2
            r27 = r0
            r28 = r8
            r24 = r10
            r0 = r12
            goto L_0x0164
        L_0x00e2:
            com.google.android.gms.internal.measurement.h4 r11 = com.google.android.gms.internal.measurement.h4.f13554b
            S3.g r11 = r11.f13555a
            java.lang.Object r11 = r11.f5284a
            com.google.android.gms.internal.measurement.i4 r11 = (com.google.android.gms.internal.measurement.i4) r11
            b3.G r11 = b3.H.f8115I0
            boolean r11 = r15.w(r12, r11)
            b3.Y r12 = r4.f8737f
            if (r11 == 0) goto L_0x0106
            b3.C0389s0.l(r12)
            java.lang.String r11 = "Disabled IID for tests."
            b3.W r12 = r12.f8428o
            r12.a(r11)
        L_0x00fe:
            r27 = r0
            r28 = r8
            r24 = r10
        L_0x0104:
            r0 = 0
            goto L_0x0164
        L_0x0106:
            java.lang.ClassLoader r11 = r13.getClassLoader()     // Catch:{ ClassNotFoundException -> 0x00fe }
            java.lang.String r3 = "com.google.firebase.analytics.FirebaseAnalytics"
            java.lang.Class r3 = r11.loadClass(r3)     // Catch:{ ClassNotFoundException -> 0x00fe }
            if (r3 != 0) goto L_0x0113
            goto L_0x00fe
        L_0x0113:
            java.lang.String r11 = "getInstance"
            r27 = r0
            r24 = r10
            r10 = 1
            java.lang.Class[] r0 = new java.lang.Class[r10]     // Catch:{ Exception -> 0x0150 }
            java.lang.Class<android.content.Context> r16 = android.content.Context.class
            r10 = 0
            r0[r10] = r16     // Catch:{ Exception -> 0x0150 }
            java.lang.reflect.Method r0 = r3.getDeclaredMethod(r11, r0)     // Catch:{ Exception -> 0x0150 }
            r28 = r8
            r11 = 1
            java.lang.Object[] r8 = new java.lang.Object[r11]     // Catch:{ Exception -> 0x0159 }
            r8[r10] = r13     // Catch:{ Exception -> 0x0159 }
            r9 = 0
            java.lang.Object r0 = r0.invoke(r9, r8)     // Catch:{ Exception -> 0x0159 }
            if (r0 != 0) goto L_0x0134
            goto L_0x0104
        L_0x0134:
            java.lang.String r8 = "getFirebaseInstanceId"
            java.lang.Class[] r9 = new java.lang.Class[r10]     // Catch:{ Exception -> 0x0145 }
            java.lang.reflect.Method r3 = r3.getDeclaredMethod(r8, r9)     // Catch:{ Exception -> 0x0145 }
            java.lang.Object[] r8 = new java.lang.Object[r10]     // Catch:{ Exception -> 0x0145 }
            java.lang.Object r0 = r3.invoke(r0, r8)     // Catch:{ Exception -> 0x0145 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x0145 }
            goto L_0x0164
        L_0x0145:
            b3.C0389s0.l(r12)
            java.lang.String r0 = "Failed to retrieve Firebase Instance Id"
            b3.W r3 = r12.f8425l
            r3.a(r0)
            goto L_0x0104
        L_0x0150:
            r28 = r8
            goto L_0x0159
        L_0x0153:
            r27 = r0
            r28 = r8
            r24 = r10
        L_0x0159:
            b3.C0389s0.l(r12)
            java.lang.String r0 = "Failed to obtain Firebase Analytics instance"
            b3.W r3 = r12.f8424k
            r3.a(r0)
            goto L_0x0104
        L_0x0164:
            b3.C0389s0.j(r2)
            b3.g0 r3 = r2.f8587g
            long r8 = r3.a()
            long r10 = r4.f8731D
            r12 = 0
            int r3 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r3 != 0) goto L_0x0178
            r30 = r10
            goto L_0x017e
        L_0x0178:
            long r8 = java.lang.Math.min(r10, r8)
            r30 = r8
        L_0x017e:
            r51.n()
            int r3 = r1.f8309n
            java.lang.String r8 = "google_analytics_adid_collection_enabled"
            java.lang.Boolean r8 = r15.y(r8)
            if (r8 == 0) goto L_0x0195
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L_0x0192
            goto L_0x0195
        L_0x0192:
            r32 = 0
            goto L_0x0197
        L_0x0195:
            r32 = 1
        L_0x0197:
            b3.C0389s0.j(r2)
            r2.m()
            android.content.SharedPreferences r8 = r2.q()
            java.lang.String r9 = "deferred_analytics_collection"
            r10 = 0
            boolean r33 = r8.getBoolean(r9, r10)
            java.lang.String r8 = "google_analytics_default_allow_ad_personalization_signals"
            r9 = 1
            b3.B0 r10 = r15.B(r8, r9)
            b3.B0 r9 = b3.B0.GRANTED
            if (r10 == r9) goto L_0x01b5
            r12 = 1
            goto L_0x01b6
        L_0x01b5:
            r12 = 0
        L_0x01b6:
            java.lang.Boolean r35 = java.lang.Boolean.valueOf(r12)
            java.util.List r13 = r1.f8307l
            b3.E0 r9 = r2.t()
            java.lang.String r36 = r9.g()
            java.lang.String r9 = r1.f8308m
            if (r9 != 0) goto L_0x01d1
            b3.C0389s0.j(r14)
            java.lang.String r9 = r14.f0()
            r1.f8308m = r9
        L_0x01d1:
            java.lang.String r10 = r1.f8308m
            b3.E0 r9 = r2.t()
            b3.D0 r11 = b3.D0.ANALYTICS_STORAGE
            boolean r9 = r9.i(r11)
            if (r9 != 0) goto L_0x01e6
            r37 = r10
            r19 = 0
            r38 = 0
            goto L_0x021f
        L_0x01e6:
            r51.m()
            long r11 = r1.f8312q
            r19 = 0
            int r9 = (r11 > r19 ? 1 : (r11 == r19 ? 0 : -1))
            if (r9 != 0) goto L_0x01f4
            r37 = r10
            goto L_0x0214
        L_0x01f4:
            M2.a r9 = r4.f8741k
            r9.getClass()
            long r11 = java.lang.System.currentTimeMillis()
            r37 = r10
            long r9 = r1.f8312q
            long r11 = r11 - r9
            java.lang.String r9 = r1.f8311p
            if (r9 == 0) goto L_0x0214
            r9 = 86400000(0x5265c00, double:4.2687272E-316)
            int r25 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r25 <= 0) goto L_0x0214
            java.lang.String r9 = r1.f8313r
            if (r9 != 0) goto L_0x0214
            r51.r()
        L_0x0214:
            java.lang.String r9 = r1.f8311p
            if (r9 != 0) goto L_0x021b
            r51.r()
        L_0x021b:
            java.lang.String r9 = r1.f8311p
            r38 = r9
        L_0x021f:
            java.lang.String r9 = "google_analytics_sgtm_upload_enabled"
            java.lang.Boolean r9 = r15.y(r9)
            if (r9 != 0) goto L_0x022a
            r39 = 0
            goto L_0x0230
        L_0x022a:
            boolean r9 = r9.booleanValue()
            r39 = r9
        L_0x0230:
            b3.C0389s0.j(r14)
            java.lang.String r9 = r51.s()
            java.lang.Object r10 = r14.f2148b
            b3.s0 r10 = (b3.C0389s0) r10
            android.content.Context r11 = r10.f8732a
            android.content.pm.PackageManager r11 = r11.getPackageManager()
            if (r11 != 0) goto L_0x0247
            r45 = r19
            r12 = 0
            goto L_0x026a
        L_0x0247:
            android.content.Context r11 = r10.f8732a     // Catch:{ NameNotFoundException -> 0x0259 }
            L1.d r11 = O2.b.a(r11)     // Catch:{ NameNotFoundException -> 0x0259 }
            r12 = 0
            android.content.pm.ApplicationInfo r11 = r11.a(r12, r9)     // Catch:{ NameNotFoundException -> 0x025a }
            if (r11 == 0) goto L_0x0257
            int r10 = r11.targetSdkVersion     // Catch:{ NameNotFoundException -> 0x025a }
            goto L_0x0267
        L_0x0257:
            r10 = 0
            goto L_0x0267
        L_0x0259:
            r12 = 0
        L_0x025a:
            b3.Y r10 = r10.f8737f
            b3.C0389s0.l(r10)
            java.lang.String r11 = "PackageManager failed to find running app: app_id"
            b3.W r10 = r10.f8426m
            r10.b(r9, r11)
            goto L_0x0257
        L_0x0267:
            long r9 = (long) r10
            r45 = r9
        L_0x026a:
            b3.C0389s0.j(r2)
            b3.E0 r9 = r2.t()
            b3.C0389s0.j(r2)
            r2.m()
            android.content.SharedPreferences r2 = r2.q()
            java.lang.String r10 = "dma_consent_settings"
            r11 = 0
            java.lang.String r2 = r2.getString(r10, r11)
            b3.q r2 = b3.C0383q.b(r2)
            java.lang.String r2 = r2.f8707b
            com.google.android.gms.internal.measurement.M3.a()
            b3.G r10 = b3.H.f8132R0
            boolean r23 = r15.w(r11, r10)
            if (r23 == 0) goto L_0x02af
            b3.C0389s0.j(r14)
            int r11 = android.os.Build.VERSION.SDK_INT
            r12 = 30
            if (r11 < r12) goto L_0x02aa
            int r11 = android.os.ext.SdkExtensions.getExtensionVersion(30)
            r12 = 3
            if (r11 <= r12) goto L_0x02aa
            int r11 = android.os.ext.SdkExtensions.getExtensionVersion(1000000)
            r23 = r11
            goto L_0x02ac
        L_0x02aa:
            r23 = 0
        L_0x02ac:
            r40 = r23
            goto L_0x02b1
        L_0x02af:
            r40 = 0
        L_0x02b1:
            com.google.android.gms.internal.measurement.M3.a()
            r11 = 0
            boolean r10 = r15.w(r11, r10)
            if (r10 == 0) goto L_0x02c5
            b3.C0389s0.j(r14)
            long r10 = r14.I()
            r47 = r10
            goto L_0x02c7
        L_0x02c5:
            r47 = r19
        L_0x02c7:
            java.lang.String r14 = r15.f8560d
            r10 = 1
            b3.B0 r8 = r15.B(r8, r10)
            char r8 = b3.E0.h(r8)
            java.lang.String r49 = java.lang.String.valueOf(r8)
            b3.V0 r8 = r4.f8751u
            b3.C0389s0.i(r8)
            b3.V0 r8 = r4.f8751u
            int r8 = r8.r()
            int r9 = r9.f8073b
            r34 = r9
            int r43 = android.support.v4.media.session.h.f(r8)
            r11 = 130000(0x1fbd0, double:6.42285E-319)
            long r8 = r1.j
            r25 = r8
            long r8 = r4.f8731D
            r41 = r8
            r4 = r44
            r8 = r28
            r29 = r37
            r10 = r24
            r28 = r13
            r50 = r14
            r13 = r17
            r15 = r52
            r16 = r27
            r17 = r21
            r18 = r0
            r19 = r30
            r21 = r3
            r22 = r32
            r23 = r33
            r24 = r35
            r27 = r28
            r28 = r36
            r30 = r38
            r31 = r39
            r32 = r45
            r35 = r2
            r36 = r40
            r37 = r47
            r39 = r50
            r40 = r49
            r4.<init>((java.lang.String) r5, (java.lang.String) r6, (java.lang.String) r7, (long) r8, (java.lang.String) r10, (long) r11, (long) r13, (java.lang.String) r15, (boolean) r16, (boolean) r17, (java.lang.String) r18, (long) r19, (int) r21, (boolean) r22, (boolean) r23, (java.lang.Boolean) r24, (long) r25, (java.util.List) r27, (java.lang.String) r28, (java.lang.String) r29, (java.lang.String) r30, (boolean) r31, (long) r32, (int) r34, (java.lang.String) r35, (int) r36, (long) r37, (java.lang.String) r39, (java.lang.String) r40, (long) r41, (int) r43)
            return r44
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.P.q(java.lang.String):b3.R1");
    }

    public final void r() {
        String str;
        String str2;
        m();
        C0389s0 s0Var = (C0389s0) this.f2148b;
        C0357h0 h0Var = s0Var.f8736e;
        C0389s0.j(h0Var);
        boolean i6 = h0Var.t().i(D0.ANALYTICS_STORAGE);
        Y y8 = s0Var.f8737f;
        if (!i6) {
            C0389s0.l(y8);
            y8.f8427n.a("Analytics Storage consent is not granted");
            str = null;
        } else {
            byte[] bArr = new byte[16];
            P1 p12 = s0Var.f8740i;
            C0389s0.j(p12);
            p12.k0().nextBytes(bArr);
            str = String.format(Locale.US, "%032x", new Object[]{new BigInteger(1, bArr)});
        }
        C0389s0.l(y8);
        if (str == null) {
            str2 = "null";
        } else {
            str2 = "not null";
        }
        y8.f8427n.a("Resetting session stitching token to ".concat(str2));
        this.f8311p = str;
        s0Var.f8741k.getClass();
        this.f8312q = System.currentTimeMillis();
    }

    public final String s() {
        n();
        D.g(this.f8300d);
        return this.f8300d;
    }

    public final String t() {
        m();
        n();
        D.g(this.f8310o);
        return this.f8310o;
    }
}
