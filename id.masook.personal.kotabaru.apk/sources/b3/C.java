package b3;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.internal.measurement.C0526b3;
import com.google.android.gms.internal.measurement.C0531c3;
import com.google.android.gms.internal.measurement.C0536d3;
import com.google.android.gms.internal.measurement.C0541e3;
import com.google.android.gms.internal.measurement.C0561i3;
import com.google.android.gms.internal.measurement.C0566j3;
import com.google.android.gms.internal.measurement.C0571k3;
import com.google.android.gms.internal.measurement.C0605r3;
import com.google.android.gms.internal.measurement.C0610s3;
import com.google.android.gms.internal.measurement.C0615t3;
import com.google.android.gms.internal.measurement.D3;
import com.google.android.gms.internal.measurement.E3;
import com.google.android.gms.internal.measurement.F3;
import com.google.android.gms.internal.measurement.J3;
import com.google.android.gms.internal.measurement.L3;
import com.google.android.gms.internal.measurement.M3;
import com.google.android.gms.internal.measurement.O3;
import com.google.android.gms.internal.measurement.P3;
import com.google.android.gms.internal.measurement.Q3;
import com.google.android.gms.internal.measurement.R3;
import com.google.android.gms.internal.measurement.Z2;
import com.google.android.gms.internal.measurement.b4;
import com.google.android.gms.internal.measurement.c4;
import com.google.android.gms.internal.measurement.d4;
import f4.a;
import io.sentry.hints.h;
import java.util.List;
import q4.C1612a;
import s1.C1711b;

public /* synthetic */ class C implements C0399x, a, h, C1612a, C1711b {

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ C f8031b = new C(0);

    /* renamed from: c  reason: collision with root package name */
    public static final /* synthetic */ C f8032c = new C(1);

    /* renamed from: d  reason: collision with root package name */
    public static final /* synthetic */ C f8033d = new C(2);

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ C f8034e = new C(3);

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ C f8035f = new C(4);

    /* renamed from: g  reason: collision with root package name */
    public static final /* synthetic */ C f8036g = new C(5);

    /* renamed from: h  reason: collision with root package name */
    public static final /* synthetic */ C f8037h = new C(6);

    /* renamed from: i  reason: collision with root package name */
    public static final /* synthetic */ C f8038i = new C(7);
    public static final /* synthetic */ C j = new C(8);

    /* renamed from: k  reason: collision with root package name */
    public static final /* synthetic */ C f8039k = new C(9);

    /* renamed from: l  reason: collision with root package name */
    public static final /* synthetic */ C f8040l = new C(10);

    /* renamed from: m  reason: collision with root package name */
    public static final /* synthetic */ C f8041m = new C(11);

    /* renamed from: n  reason: collision with root package name */
    public static final /* synthetic */ C f8042n = new C(12);

    /* renamed from: o  reason: collision with root package name */
    public static final /* synthetic */ C f8043o = new C(13);

    /* renamed from: p  reason: collision with root package name */
    public static final /* synthetic */ C f8044p = new C(14);

    /* renamed from: q  reason: collision with root package name */
    public static final /* synthetic */ C f8045q = new C(15);

    /* renamed from: r  reason: collision with root package name */
    public static final /* synthetic */ C f8046r = new C(16);

    /* renamed from: s  reason: collision with root package name */
    public static final /* synthetic */ C f8047s = new C(17);

    /* renamed from: t  reason: collision with root package name */
    public static final /* synthetic */ C f8048t = new C(18);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8049a;

    public /* synthetic */ C(int i6) {
        this.f8049a = i6;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0045, code lost:
        if (java.lang.Character.isHighSurrogate(r5) != false) goto L_0x0048;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0075, code lost:
        if (r11 != false) goto L_0x006c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0082, code lost:
        if (java.lang.Character.isLowSurrogate(r5) != false) goto L_0x0085;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean j(p0.C1565b r7, android.text.Editable r8, int r9, int r10, boolean r11) {
        /*
            r0 = 0
            if (r8 == 0) goto L_0x00ef
            if (r9 < 0) goto L_0x00ef
            if (r10 >= 0) goto L_0x0009
            goto L_0x00ef
        L_0x0009:
            int r1 = android.text.Selection.getSelectionStart(r8)
            int r2 = android.text.Selection.getSelectionEnd(r8)
            r3 = -1
            if (r1 == r3) goto L_0x00ef
            if (r2 == r3) goto L_0x00ef
            if (r1 == r2) goto L_0x001a
            goto L_0x00ef
        L_0x001a:
            r4 = 1
            if (r11 == 0) goto L_0x00a5
            int r9 = java.lang.Math.max(r9, r0)
            int r11 = r8.length()
            if (r1 < 0) goto L_0x002c
            if (r11 >= r1) goto L_0x002a
            goto L_0x002c
        L_0x002a:
            if (r9 >= 0) goto L_0x002e
        L_0x002c:
            r1 = -1
            goto L_0x005d
        L_0x002e:
            r11 = 0
        L_0x002f:
            if (r9 != 0) goto L_0x0032
            goto L_0x005d
        L_0x0032:
            int r1 = r1 + -1
            if (r1 >= 0) goto L_0x003b
            if (r11 == 0) goto L_0x0039
            goto L_0x002c
        L_0x0039:
            r1 = 0
            goto L_0x005d
        L_0x003b:
            char r5 = r8.charAt(r1)
            if (r11 == 0) goto L_0x004b
            boolean r11 = java.lang.Character.isHighSurrogate(r5)
            if (r11 != 0) goto L_0x0048
            goto L_0x002c
        L_0x0048:
            int r9 = r9 + -1
            goto L_0x002e
        L_0x004b:
            boolean r6 = java.lang.Character.isSurrogate(r5)
            if (r6 != 0) goto L_0x0054
            int r9 = r9 + -1
            goto L_0x002f
        L_0x0054:
            boolean r11 = java.lang.Character.isHighSurrogate(r5)
            if (r11 == 0) goto L_0x005b
            goto L_0x002c
        L_0x005b:
            r11 = 1
            goto L_0x002f
        L_0x005d:
            int r9 = java.lang.Math.max(r10, r0)
            int r10 = r8.length()
            if (r2 < 0) goto L_0x006c
            if (r10 >= r2) goto L_0x006a
            goto L_0x006c
        L_0x006a:
            if (r9 >= 0) goto L_0x006e
        L_0x006c:
            r10 = -1
            goto L_0x00a0
        L_0x006e:
            r11 = 0
        L_0x006f:
            if (r9 != 0) goto L_0x0073
            r10 = r2
            goto L_0x00a0
        L_0x0073:
            if (r2 < r10) goto L_0x0078
            if (r11 == 0) goto L_0x00a0
            goto L_0x006c
        L_0x0078:
            char r5 = r8.charAt(r2)
            if (r11 == 0) goto L_0x008a
            boolean r11 = java.lang.Character.isLowSurrogate(r5)
            if (r11 != 0) goto L_0x0085
            goto L_0x006c
        L_0x0085:
            int r9 = r9 + -1
            int r2 = r2 + 1
            goto L_0x006e
        L_0x008a:
            boolean r6 = java.lang.Character.isSurrogate(r5)
            if (r6 != 0) goto L_0x0095
            int r9 = r9 + -1
            int r2 = r2 + 1
            goto L_0x006f
        L_0x0095:
            boolean r11 = java.lang.Character.isLowSurrogate(r5)
            if (r11 == 0) goto L_0x009c
            goto L_0x006c
        L_0x009c:
            int r2 = r2 + 1
            r11 = 1
            goto L_0x006f
        L_0x00a0:
            if (r1 == r3) goto L_0x00ef
            if (r10 != r3) goto L_0x00b3
            goto L_0x00ef
        L_0x00a5:
            int r1 = r1 - r9
            int r1 = java.lang.Math.max(r1, r0)
            int r2 = r2 + r10
            int r9 = r8.length()
            int r10 = java.lang.Math.min(r2, r9)
        L_0x00b3:
            java.lang.Class<n0.t> r9 = n0.t.class
            java.lang.Object[] r9 = r8.getSpans(r1, r10, r9)
            n0.t[] r9 = (n0.t[]) r9
            if (r9 == 0) goto L_0x00ef
            int r11 = r9.length
            if (r11 <= 0) goto L_0x00ef
            int r11 = r9.length
            r2 = 0
        L_0x00c2:
            if (r2 >= r11) goto L_0x00d9
            r3 = r9[r2]
            int r5 = r8.getSpanStart(r3)
            int r3 = r8.getSpanEnd(r3)
            int r1 = java.lang.Math.min(r5, r1)
            int r10 = java.lang.Math.max(r3, r10)
            int r2 = r2 + 1
            goto L_0x00c2
        L_0x00d9:
            int r9 = java.lang.Math.max(r1, r0)
            int r11 = r8.length()
            int r10 = java.lang.Math.min(r10, r11)
            r7.beginBatchEdit()
            r8.delete(r9, r10)
            r7.endBatchEdit()
            r0 = 1
        L_0x00ef:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.C.j(p0.b, android.text.Editable, int, int, boolean):boolean");
    }

    public Object a() {
        switch (this.f8049a) {
            case 0:
                List list = H.f8148a;
                Z2.f13404b.get();
                Long l5 = (Long) C0526b3.f13445V.b();
                l5.getClass();
                return l5;
            case 1:
                List list2 = H.f8148a;
                Z2.f13404b.get();
                Long l7 = (Long) C0526b3.f13486t0.b();
                l7.getClass();
                return l7;
            case 2:
                List list3 = H.f8148a;
                Z2.f13404b.get();
                return Integer.valueOf((int) ((Long) C0526b3.f13475o.b()).longValue());
            case 3:
                List list4 = H.f8148a;
                J3.f13264b.get();
                Boolean bool = (Boolean) L3.f13279a.b();
                bool.getClass();
                return bool;
            case 4:
                List list5 = H.f8148a;
                J3.f13264b.get();
                Long l8 = (Long) L3.f13280b.b();
                l8.getClass();
                return l8;
            case 5:
                List list6 = H.f8148a;
                Z2.f13404b.get();
                return Integer.valueOf((int) ((Long) C0526b3.f13487u.b()).longValue());
            case 6:
                List list7 = H.f8148a;
                Z2.f13404b.get();
                Long l9 = (Long) C0526b3.e0.b();
                l9.getClass();
                return l9;
            case 7:
                List list8 = H.f8148a;
                Z2.f13404b.get();
                return (String) C0526b3.f13455c0.b();
            case 8:
                List list9 = H.f8148a;
                Z2.f13404b.get();
                return (String) C0526b3.f13428D.b();
            case 9:
                List list10 = H.f8148a;
                Z2.f13404b.get();
                return Integer.valueOf((int) ((Long) C0526b3.f13482r0.b()).longValue());
            case 10:
                List list11 = H.f8148a;
                Z2.f13404b.get();
                return Integer.valueOf((int) ((Long) C0526b3.f13490w.b()).longValue());
            case 11:
                List list12 = H.f8148a;
                Z2.f13404b.get();
                return Integer.valueOf((int) ((Long) C0526b3.f13426B.b()).longValue());
            case 12:
                List list13 = H.f8148a;
                C0610s3 s3Var = (C0610s3) C0605r3.f13622b.f13623a.f5284a;
                Boolean bool2 = (Boolean) C0615t3.f13649c.b();
                bool2.getClass();
                return bool2;
            case 13:
                List list14 = H.f8148a;
                C0536d3 d3Var = (C0536d3) C0531c3.f13502b.f13503a.f5284a;
                return Integer.valueOf((int) ((Long) C0541e3.f13526a.b()).longValue());
            case 14:
                List list15 = H.f8148a;
                c4 c4Var = (c4) b4.f13494b.f13495a.f5284a;
                Boolean bool3 = (Boolean) d4.f13514a.b();
                bool3.getClass();
                return bool3;
            case 15:
                List list16 = H.f8148a;
                M3.f13292b.get();
                Boolean bool4 = (Boolean) O3.f13313h.b();
                bool4.getClass();
                return bool4;
            case 16:
                List list17 = H.f8148a;
                C0566j3 j3Var = (C0566j3) C0561i3.f13562b.f13563a.f5284a;
                Boolean bool5 = (Boolean) C0571k3.f13571b.b();
                bool5.getClass();
                return bool5;
            case 17:
                List list18 = H.f8148a;
                Q3 q32 = (Q3) P3.f13315b.f13316a.f5284a;
                Boolean bool6 = (Boolean) R3.f13341a.b();
                bool6.getClass();
                return bool6;
            default:
                E3 e32 = (E3) D3.f13220b.f13221a.f5284a;
                return new Boolean(((Boolean) F3.f13239a.b()).booleanValue());
        }
    }

    public float b() {
        return 1.0f;
    }

    public boolean c(float f9) {
        throw new IllegalStateException("not implemented");
    }

    public float d() {
        return 0.0f;
    }

    public C1.a e() {
        throw new IllegalStateException("not implemented");
    }

    public StackTraceElement[] f(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[1024];
        System.arraycopy(stackTraceElementArr, 0, stackTraceElementArr2, 0, 512);
        System.arraycopy(stackTraceElementArr, stackTraceElementArr.length - 512, stackTraceElementArr2, 512, 512);
        return stackTraceElementArr2;
    }

    public boolean g(float f9) {
        return false;
    }

    public void h(Bundle bundle) {
        Log.isLoggable("FirebaseCrashlytics", 3);
    }

    /* JADX WARNING: CFG modification limit reached, blocks count: 114 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized q8.C1619C i() {
        /*
            r2 = this;
            monitor-enter(r2)
            q8.C r0 = d7.d.f15757h     // Catch:{ all -> 0x002c }
            if (r0 != 0) goto L_0x0026
            q8.B r0 = new q8.B     // Catch:{ all -> 0x002c }
            r0.<init>()     // Catch:{ all -> 0x002c }
            r1 = 1
            r0.f22398i = r1     // Catch:{ all -> 0x002c }
            r0.j = r1     // Catch:{ all -> 0x002c }
            r0.f22395f = r1     // Catch:{ all -> 0x002c }
            r1 = 0
            r0.f22400l = r1     // Catch:{ all -> 0x002c }
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.SECONDS     // Catch:{ all -> 0x002c }
            r0.a(r1)     // Catch:{ all -> 0x002c }
            r0.c(r1)     // Catch:{ all -> 0x002c }
            r0.b(r1)     // Catch:{ all -> 0x002c }
            q8.C r1 = new q8.C     // Catch:{ all -> 0x002c }
            r1.<init>(r0)     // Catch:{ all -> 0x002c }
            d7.d.f15757h = r1     // Catch:{ all -> 0x002c }
        L_0x0026:
            q8.C r0 = d7.d.f15757h     // Catch:{ all -> 0x002c }
            monitor-exit(r2)
            return r0
        L_0x002a:
            monitor-exit(r2)     // Catch:{ all -> 0x002c }
            throw r0
        L_0x002c:
            r0 = move-exception
            goto L_0x002a
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.C.i():q8.C");
    }

    public boolean isEmpty() {
        return true;
    }

    public boolean k(CharSequence charSequence) {
        return false;
    }
}
