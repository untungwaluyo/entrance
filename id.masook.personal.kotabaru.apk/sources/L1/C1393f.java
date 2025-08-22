package l1;

import D8.a;
import H6.k;
import I0.B;
import I7.l;
import I7.m;
import N7.c;
import S4.q;
import S4.s;
import S6.e;
import V3.b;
import a5.C0263a;
import a8.C0271a;
import a8.C0273c;
import android.animation.TimeInterpolator;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.os.Debug;
import android.provider.Settings;
import android.util.TypedValue;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import c1.K;
import c7.C0463a;
import c8.C0464a;
import d1.o;
import d8.C0857a;
import g6.C1006w;
import id.masook.masookpersonal.data.remote.models.User;
import id.masook.masookpersonal.util.security.Security;
import io.sentry.A1;
import io.sentry.C1194d;
import io.sentry.C1266x0;
import io.sentry.C1267x1;
import io.sentry.ILogger;
import io.sentry.protocol.C1241d;
import io.sentry.protocol.D;
import io.sentry.protocol.E;
import io.sentry.protocol.n;
import io.sentry.protocol.r;
import io.sentry.protocol.t;
import io.sentry.util.h;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.security.MessageDigest;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import k4.u0;
import q8.C1621E;
import q8.C1628L;
import q8.C1641g;
import v7.C1806a;
import w.C1807a;
import y1.C1867d;
import y1.C1868e;

/* renamed from: l1.f  reason: case insensitive filesystem */
public abstract class C1393f {

    /* renamed from: a  reason: collision with root package name */
    public static volatile C1868e f20355a;

    /* renamed from: b  reason: collision with root package name */
    public static volatile C1867d f20356b;

    public static String A(String str, int i6, int i9) {
        if (i6 < 0) {
            return C1806a.p("%s (%s) must not be negative", str, Integer.valueOf(i6));
        } else if (i9 >= 0) {
            return C1806a.p("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i6), Integer.valueOf(i9));
        } else {
            StringBuilder sb = new StringBuilder(String.valueOf(i9).length() + 15);
            sb.append("negative size: ");
            sb.append(i9);
            throw new IllegalArgumentException(sb.toString());
        }
    }

    public static a a(a aVar) {
        if (((Double) aVar.f673e) != null) {
            return aVar;
        }
        return new a((Boolean) aVar.f671c, (Double) aVar.f672d, b((Boolean) aVar.f671c, (Double) null, (Double) aVar.f672d), (Boolean) aVar.f674f, (Double) aVar.f670b);
    }

    public static Double b(Boolean bool, Double d9, Double d10) {
        if (d9 != null) {
            return d9;
        }
        double c9 = h.a().c();
        if (d10 == null || bool == null) {
            return Double.valueOf(c9);
        }
        if (bool.booleanValue()) {
            return Double.valueOf(d10.doubleValue() * c9);
        }
        return Double.valueOf(((1.0d - d10.doubleValue()) * c9) + d10.doubleValue());
    }

    /* JADX WARNING: Removed duplicated region for block: B:35:0x008a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int c(android.content.Context r8, java.lang.String r9) {
        /*
            int r0 = android.os.Process.myPid()
            int r1 = android.os.Process.myUid()
            java.lang.String r2 = r8.getPackageName()
            int r0 = r8.checkPermission(r9, r0, r1)
            r3 = -1
            if (r0 != r3) goto L_0x0015
            goto L_0x008c
        L_0x0015:
            int r0 = android.os.Build.VERSION.SDK_INT
            r4 = 23
            if (r0 < r4) goto L_0x0020
            java.lang.String r9 = I.C0033b.d(r9)
            goto L_0x0021
        L_0x0020:
            r9 = 0
        L_0x0021:
            r5 = 0
            if (r9 != 0) goto L_0x0027
        L_0x0024:
            r3 = 0
            goto L_0x008c
        L_0x0027:
            if (r2 != 0) goto L_0x0039
            android.content.pm.PackageManager r2 = r8.getPackageManager()
            java.lang.String[] r2 = r2.getPackagesForUid(r1)
            if (r2 == 0) goto L_0x008c
            int r6 = r2.length
            if (r6 > 0) goto L_0x0037
            goto L_0x008c
        L_0x0037:
            r2 = r2[r5]
        L_0x0039:
            int r3 = android.os.Process.myUid()
            java.lang.String r6 = r8.getPackageName()
            r7 = 1
            if (r3 != r1) goto L_0x007a
            boolean r3 = java.util.Objects.equals(r6, r2)
            if (r3 == 0) goto L_0x007a
            r3 = 29
            if (r0 < r3) goto L_0x006d
            android.app.AppOpsManager r0 = I.C0039h.b(r8)
            int r3 = android.os.Binder.getCallingUid()
            if (r0 != 0) goto L_0x005a
            r2 = 1
            goto L_0x005e
        L_0x005a:
            int r2 = r0.checkOpNoThrow(r9, r3, r2)
        L_0x005e:
            if (r2 == 0) goto L_0x0061
            goto L_0x0087
        L_0x0061:
            java.lang.String r8 = I.C0039h.a(r8)
            if (r0 != 0) goto L_0x0068
            goto L_0x0086
        L_0x0068:
            int r7 = r0.checkOpNoThrow(r9, r1, r8)
            goto L_0x0086
        L_0x006d:
            if (r0 < r4) goto L_0x0086
            java.lang.Object r8 = I.C0033b.b(r8)
            android.app.AppOpsManager r8 = (android.app.AppOpsManager) r8
            int r7 = I.C0033b.c(r8, r9, r2)
            goto L_0x0086
        L_0x007a:
            if (r0 < r4) goto L_0x0086
            java.lang.Object r8 = I.C0033b.b(r8)
            android.app.AppOpsManager r8 = (android.app.AppOpsManager) r8
            int r7 = I.C0033b.c(r8, r9, r2)
        L_0x0086:
            r2 = r7
        L_0x0087:
            if (r2 != 0) goto L_0x008a
            goto L_0x0024
        L_0x008a:
            r8 = -2
            r3 = -2
        L_0x008c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: l1.C1393f.c(android.content.Context, java.lang.String):int");
    }

    public static final void d(boolean z9, Number number) {
        if (!z9) {
            throw new IllegalArgumentException("Step must be positive, was: " + number + '.');
        }
    }

    public static long f(long j, long j5, long j9) {
        if (j5 > j9) {
            throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j9 + " is less than minimum " + j5 + '.');
        } else if (j < j5) {
            return j5;
        } else {
            if (j > j9) {
                return j9;
            }
            return j;
        }
    }

    public static boolean g(A1 a12, String str, C1266x0 x0Var, ILogger iLogger) {
        char c9 = 65535;
        switch (str.hashCode()) {
            case -1840434063:
                if (str.equals("debug_meta")) {
                    c9 = 0;
                    break;
                }
                break;
            case -758770169:
                if (str.equals("server_name")) {
                    c9 = 1;
                    break;
                }
                break;
            case -567312220:
                if (str.equals("contexts")) {
                    c9 = 2;
                    break;
                }
                break;
            case -85904877:
                if (str.equals("environment")) {
                    c9 = 3;
                    break;
                }
                break;
            case -51457840:
                if (str.equals("breadcrumbs")) {
                    c9 = 4;
                    break;
                }
                break;
            case 113722:
                if (str.equals("sdk")) {
                    c9 = 5;
                    break;
                }
                break;
            case 3083686:
                if (str.equals("dist")) {
                    c9 = 6;
                    break;
                }
                break;
            case 3552281:
                if (str.equals("tags")) {
                    c9 = 7;
                    break;
                }
                break;
            case 3599307:
                if (str.equals("user")) {
                    c9 = 8;
                    break;
                }
                break;
            case 96965648:
                if (str.equals("extra")) {
                    c9 = 9;
                    break;
                }
                break;
            case 278118624:
                if (str.equals("event_id")) {
                    c9 = 10;
                    break;
                }
                break;
            case 1090594823:
                if (str.equals("release")) {
                    c9 = 11;
                    break;
                }
                break;
            case 1095692943:
                if (str.equals("request")) {
                    c9 = 12;
                    break;
                }
                break;
            case 1874684019:
                if (str.equals("platform")) {
                    c9 = 13;
                    break;
                }
                break;
        }
        switch (c9) {
            case 0:
                a12.f17975n = (C1241d) x0Var.v0(iLogger, new io.sentry.clientreport.a(8));
                return true;
            case 1:
                a12.f17972k = x0Var.x0();
                return true;
            case 2:
                a12.f17964b.k(io.sentry.clientreport.a.c(x0Var, iLogger));
                return true;
            case 3:
                a12.f17969g = x0Var.x0();
                return true;
            case 4:
                a12.f17974m = x0Var.p0(iLogger, new C1194d(0));
                return true;
            case 5:
                a12.f17965c = (r) x0Var.v0(iLogger, new io.sentry.clientreport.a(20));
                return true;
            case 6:
                a12.f17973l = x0Var.x0();
                return true;
            case 7:
                a12.f17967e = K.s((Map) x0Var.u0());
                return true;
            case 8:
                a12.f17971i = (E) x0Var.v0(iLogger, new D(0));
                return true;
            case 9:
                a12.f17976o = K.s((Map) x0Var.u0());
                return true;
            case 10:
                a12.f17963a = (t) x0Var.v0(iLogger, new io.sentry.clientreport.a(22));
                return true;
            case 11:
                a12.f17968f = x0Var.x0();
                return true;
            case 12:
                a12.f17966d = (n) x0Var.v0(iLogger, new io.sentry.clientreport.a(18));
                return true;
            case 13:
                a12.f17970h = x0Var.x0();
                return true;
            default:
                return false;
        }
    }

    public static final Object h(B b9, String str, c cVar) {
        Object d9 = b9.d(str, new k(3), cVar);
        if (d9 == M7.a.f4149a) {
            return d9;
        }
        return H7.r.f2055a;
    }

    public static float i(int i6, String[] strArr) {
        float parseFloat = Float.parseFloat(strArr[i6]);
        if (parseFloat >= 0.0f && parseFloat <= 1.0f) {
            return parseFloat;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + parseFloat);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x001f, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001b, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001c, code lost:
        android.support.v4.media.session.i.i(r2, r0);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final int j(R0.a r2) {
        /*
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.k.f(r2, r0)
            java.lang.String r0 = "SELECT changes()"
            R0.c r2 = r2.C(r0)
            r2.e0()     // Catch:{ all -> 0x0019 }
            r0 = 0
            long r0 = r2.getLong(r0)     // Catch:{ all -> 0x0019 }
            int r1 = (int) r0
            r0 = 0
            android.support.v4.media.session.i.i(r2, r0)
            return r1
        L_0x0019:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x001b }
        L_0x001b:
            r1 = move-exception
            android.support.v4.media.session.i.i(r2, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: l1.C1393f.j(R0.a):int");
    }

    public static boolean k(C1628L l5, C1621E e9) {
        int i6 = l5.f22481d;
        if (!(i6 == 200 || i6 == 410 || i6 == 414 || i6 == 501 || i6 == 203 || i6 == 204)) {
            if (i6 != 307) {
                if (!(i6 == 308 || i6 == 404 || i6 == 405)) {
                    switch (i6) {
                        case 300:
                        case 301:
                            break;
                        case 302:
                            break;
                        default:
                            return false;
                    }
                }
            }
            if (C1628L.c("Expires", l5) == null && l5.b().f22542c == -1 && !l5.b().f22545f && !l5.b().f22544e) {
                return false;
            }
        }
        if (l5.b().f22541b) {
            return false;
        }
        C1641g gVar = e9.f22455f;
        if (gVar == null) {
            int i9 = C1641g.f22539n;
            gVar = O2.a.j(e9.f22452c);
            e9.f22455f = gVar;
        }
        if (!gVar.f22541b) {
            return true;
        }
        return false;
    }

    public static final boolean l() {
        List G9 = b.G("frida", "frida-server", "gum-js-loop", "gadget");
        List<String> G10 = b.G("/system/bin/frida-server", "/system/xbin/frida-server", "/data/local/tmp/frida-server", "/data/local/tmp/re.frida.server", "/data/local/tmp/gadget.so");
        try {
            InputStream inputStream = Runtime.getRuntime().exec("ps").getInputStream();
            kotlin.jvm.internal.k.e(inputStream, "getInputStream(...)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, C0857a.f15772a), 8192);
            try {
                Iterator it = ((C0464a) c8.h.q(new l(bufferedReader, 2))).iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    Iterator it2 = G9.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (d8.l.D(str, (String) it2.next(), true)) {
                                C1807a.d(bufferedReader, (Throwable) null);
                                return true;
                            }
                        }
                    }
                }
                C1807a.d(bufferedReader, (Throwable) null);
                for (String file : G10) {
                    if (new File(file).exists()) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                C1807a.d(bufferedReader, th);
                throw th;
            }
        } catch (Exception unused) {
        }
    }

    public static final boolean m(Activity activity) {
        Signature[] signatureArr;
        byte[] bArr;
        String str;
        Signature signature;
        kotlin.jvm.internal.k.f(activity, "context");
        byte[] bArr2 = null;
        if (Build.VERSION.SDK_INT >= 28) {
            SigningInfo c9 = activity.getPackageManager().getPackageInfo(activity.getPackageName(), 134217728).signingInfo;
            if (c9 != null) {
                signatureArr = c9.getApkContentsSigners();
            } else {
                signatureArr = null;
            }
        } else {
            signatureArr = activity.getPackageManager().getPackageInfo(activity.getPackageName(), 64).signatures;
        }
        if (signatureArr == null || (signature = signatureArr[0]) == null) {
            bArr = null;
        } else {
            bArr = signature.toByteArray();
        }
        MessageDigest instance = MessageDigest.getInstance("SHA-256");
        if (bArr != null) {
            bArr2 = instance.digest(bArr);
        }
        if (bArr2 == null || (str = m.j0(bArr2, ":", new e(11), 30)) == null) {
            str = "";
        }
        return !str.equals(Security.f17954a.getAllowedCertNative());
    }

    public static boolean n(String str, String str2) {
        if (!str.startsWith(str2.concat("(")) || !str.endsWith(")")) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0060, code lost:
        if (d8.s.A(r3, "generic", false) == false) goto L_0x0062;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean o() {
        /*
            java.lang.String r0 = android.os.Build.FINGERPRINT
            java.lang.String r1 = android.os.Build.MODEL
            java.lang.String r2 = android.os.Build.BRAND
            java.lang.String r3 = android.os.Build.DEVICE
            java.lang.String r4 = android.os.Build.PRODUCT
            java.lang.String r5 = android.os.Build.MANUFACTURER
            java.lang.String r6 = android.os.Build.HARDWARE
            kotlin.jvm.internal.k.c(r0)
            java.lang.String r7 = "generic"
            r8 = 0
            boolean r9 = d8.s.A(r0, r7, r8)
            if (r9 != 0) goto L_0x009b
            java.lang.String r9 = "vbox"
            boolean r9 = d8.l.D(r0, r9, r8)
            if (r9 != 0) goto L_0x009b
            java.lang.String r9 = "test-keys"
            boolean r0 = d8.l.D(r0, r9, r8)
            if (r0 != 0) goto L_0x009b
            kotlin.jvm.internal.k.c(r1)
            java.lang.String r0 = "google_sdk"
            boolean r9 = d8.l.D(r1, r0, r8)
            if (r9 != 0) goto L_0x009b
            java.lang.String r9 = "Emulator"
            boolean r9 = d8.l.D(r1, r9, r8)
            if (r9 != 0) goto L_0x009b
            java.lang.String r9 = "Android SDK built for x86"
            boolean r1 = d8.l.D(r1, r9, r8)
            if (r1 != 0) goto L_0x009b
            kotlin.jvm.internal.k.c(r5)
            java.lang.String r1 = "Genymotion"
            boolean r1 = d8.l.D(r5, r1, r8)
            if (r1 != 0) goto L_0x009b
            kotlin.jvm.internal.k.c(r2)
            boolean r1 = d8.s.A(r2, r7, r8)
            if (r1 == 0) goto L_0x0062
            kotlin.jvm.internal.k.c(r3)
            boolean r1 = d8.s.A(r3, r7, r8)
            if (r1 != 0) goto L_0x009b
        L_0x0062:
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L_0x009b
            kotlin.jvm.internal.k.c(r6)
            java.lang.String r0 = "goldfish"
            boolean r0 = d8.l.D(r6, r0, r8)
            if (r0 != 0) goto L_0x009b
            java.lang.String r0 = "ranchu"
            boolean r0 = d8.l.D(r6, r0, r8)
            if (r0 != 0) goto L_0x009b
            java.lang.String r0 = "vbox86"
            boolean r0 = d8.l.D(r6, r0, r8)
            if (r0 != 0) goto L_0x009b
            java.lang.String r0 = "emulator"
            boolean r0 = d8.l.D(r4, r0, r8)
            if (r0 != 0) goto L_0x009b
            java.lang.String r0 = "bluestacks"
            boolean r0 = d8.l.D(r4, r0, r8)
            if (r0 != 0) goto L_0x009b
            java.lang.String r0 = "Bluestacks"
            boolean r0 = d8.l.D(r5, r0, r8)
            if (r0 == 0) goto L_0x009c
        L_0x009b:
            r8 = 1
        L_0x009c:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: l1.C1393f.o():boolean");
    }

    public static boolean p(Double d9, boolean z9) {
        if (d9 == null) {
            return z9;
        }
        if (d9.isNaN() || d9.doubleValue() < 0.0d || d9.doubleValue() > 1.0d) {
            return false;
        }
        return true;
    }

    public static C1867d q(Context context) {
        Context applicationContext = context.getApplicationContext();
        C1867d dVar = f20356b;
        if (dVar == null) {
            synchronized (C1867d.class) {
                try {
                    dVar = f20356b;
                    if (dVar == null) {
                        dVar = new C1867d(new o(applicationContext), 0);
                        f20356b = dVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return dVar;
    }

    public static q r(String str) {
        try {
            C0263a aVar = new C0263a(new StringReader(str));
            q s3 = s(aVar);
            s3.getClass();
            if (!(s3 instanceof s)) {
                if (aVar.z0() != 10) {
                    throw new RuntimeException("Did not consume the entire document.");
                }
            }
            return s3;
        } catch (a5.c | NumberFormatException e9) {
            throw new RuntimeException(e9);
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static q s(C0263a aVar) {
        int i6 = aVar.f6710o;
        if (i6 == 2) {
            aVar.f6710o = 1;
        }
        try {
            q i9 = U4.h.i(aVar);
            aVar.C0(i6);
            return i9;
        } catch (OutOfMemoryError | StackOverflowError e9) {
            throw new RuntimeException("Failed parsing JSON source: " + aVar + " to Json", e9);
        } catch (Throwable th) {
            aVar.C0(i6);
            throw th;
        }
    }

    public static int t(Context context, int i6, int i9) {
        TypedValue m4 = com.bumptech.glide.c.m(context, i6);
        if (m4 == null || m4.type != 16) {
            return i9;
        }
        return m4.data;
    }

    public static TimeInterpolator u(Context context, int i6, Interpolator interpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i6, typedValue, true)) {
            return interpolator;
        }
        if (typedValue.type == 3) {
            String valueOf = String.valueOf(typedValue.string);
            if (!n(valueOf, "cubic-bezier") && !n(valueOf, "path")) {
                return AnimationUtils.loadInterpolator(context, typedValue.resourceId);
            }
            if (n(valueOf, "cubic-bezier")) {
                String[] split = valueOf.substring(13, valueOf.length() - 1).split(",");
                if (split.length == 4) {
                    return new PathInterpolator(i(0, split), i(1, split), i(2, split), i(3, split));
                }
                throw new IllegalArgumentException("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: " + split.length);
            } else if (n(valueOf, "path")) {
                return new PathInterpolator(b.i(valueOf.substring(5, valueOf.length() - 1)));
            } else {
                throw new IllegalArgumentException("Invalid motion easing type: ".concat(valueOf));
            }
        } else {
            throw new IllegalArgumentException("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
        }
    }

    /* JADX WARNING: type inference failed for: r6v1, types: [io.sentry.protocol.E, java.lang.Object] */
    public static final boolean v(Activity activity) {
        String str;
        kotlin.jvm.internal.k.f(activity, "context");
        activity.getSharedPreferences("masookPTokenHolder", 0).edit();
        SharedPreferences sharedPreferences = activity.getSharedPreferences("masookPLocalStorage", 0);
        sharedPreferences.edit();
        sharedPreferences.getInt("retryCount", 1);
        C1006w wVar = new C1006w((Object) activity);
        if (!m(activity) && !wVar.m() && !u0.n() && !Debug.isDebuggerConnected() && !Debug.waitingForDebugger() && !o() && !l() && !Security.f17954a.isFridaDetectedNative()) {
            return true;
        }
        if (m(activity)) {
            str = "Aplikasi diinstall dengan keystore palsu";
        } else if (wVar.m()) {
            str = "Root Beer mendeteksi perangkat dalam kondisi di-root";
        } else if (u0.n()) {
            str = "Perangkat dalam kondisi di-root";
        } else if (Debug.isDebuggerConnected() || Debug.waitingForDebugger()) {
            str = "Perangkat dalam kondisi debugable";
        } else if (Settings.Global.getInt(activity.getContentResolver(), "adb_enabled", 0) == 1) {
            str = "Perangkat dalam kondisi adb / usb debugging aktif";
        } else if (o()) {
            str = "Perangkat di-install di emulator";
        } else if (!l() && !Security.f17954a.isFridaDetectedNative()) {
            str = "Tidak diketahui";
        } else {
            str = "Mendeteksi frida terinstall di perangkat";
        }
        B5.c cVar = new B5.c(activity);
        AlertDialog.Builder builder = cVar.f415a;
        builder.setTitle("Peringatan");
        builder.setMessage("Perangkat ponsel Anda terindikasi tidak memenuhi syarat keamanan dari Masook.\n\nInformasi lebih lanjut untuk solusi tersebut atas penggunaan aplikasi, akses panduan ini.");
        cVar.a("Tutup", new c7.b(activity, 0));
        cVar.c("Panduan", new c7.b(activity, 1));
        cVar.d();
        cVar.e().setOnDismissListener(new C0463a(activity));
        ? obj = new Object();
        String str2 = null;
        User user = (User) new S4.n().b(User.class, sharedPreferences.getString("user", (String) null));
        if (user != null) {
            str2 = user.getEmail();
        }
        obj.f19094a = str2;
        C1267x1.g(obj);
        C1267x1.b().K(str);
        return false;
    }

    public static C0271a w(C0273c cVar, int i6) {
        boolean z9;
        kotlin.jvm.internal.k.f(cVar, "<this>");
        if (i6 > 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        d(z9, Integer.valueOf(i6));
        if (cVar.f6750c <= 0) {
            i6 = -i6;
        }
        return new C0271a(cVar.f6748a, cVar.f6749b, i6);
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [a8.c, a8.a] */
    public static C0273c x(int i6, int i9) {
        if (i9 > Integer.MIN_VALUE) {
            return new C0271a(i6, i9 - 1, 1);
        }
        C0273c cVar = C0273c.f6755d;
        return C0273c.f6755d;
    }

    public static void y(int i6, int i9) {
        String str;
        if (i6 < 0 || i6 >= i9) {
            if (i6 < 0) {
                str = C1806a.p("%s (%s) must not be negative", "index", Integer.valueOf(i6));
            } else if (i9 < 0) {
                StringBuilder sb = new StringBuilder(String.valueOf(i9).length() + 15);
                sb.append("negative size: ");
                sb.append(i9);
                throw new IllegalArgumentException(sb.toString());
            } else {
                str = C1806a.p("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i6), Integer.valueOf(i9));
            }
            throw new IndexOutOfBoundsException(str);
        }
    }

    public static void z(int i6, int i9, int i10) {
        String str;
        if (i6 < 0 || i9 < i6 || i9 > i10) {
            if (i6 < 0 || i6 > i10) {
                str = A("start index", i6, i10);
            } else if (i9 < 0 || i9 > i10) {
                str = A("end index", i9, i10);
            } else {
                str = C1806a.p("end index (%s) must not be less than start index (%s)", Integer.valueOf(i9), Integer.valueOf(i6));
            }
            throw new IndexOutOfBoundsException(str);
        }
    }

    public abstract List e(String str, List list);
}
