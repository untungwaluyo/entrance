package H2;

import F2.b;
import I2.C0084p;
import I2.C0085q;
import I2.O;
import I2.r;
import K2.c;
import O2.a;
import S2.d;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import u.f;

public final class e implements Handler.Callback {

    /* renamed from: p  reason: collision with root package name */
    public static final Status f1901p = new Status(4, "Sign-out occurred while this API call was in progress.", (PendingIntent) null, (b) null);

    /* renamed from: q  reason: collision with root package name */
    public static final Status f1902q = new Status(4, "The user must be signed in to make this API call.", (PendingIntent) null, (b) null);

    /* renamed from: r  reason: collision with root package name */
    public static final Object f1903r = new Object();

    /* renamed from: s  reason: collision with root package name */
    public static e f1904s;

    /* renamed from: a  reason: collision with root package name */
    public long f1905a = 10000;

    /* renamed from: b  reason: collision with root package name */
    public boolean f1906b = false;

    /* renamed from: c  reason: collision with root package name */
    public r f1907c;

    /* renamed from: d  reason: collision with root package name */
    public c f1908d;

    /* renamed from: e  reason: collision with root package name */
    public final Context f1909e;

    /* renamed from: f  reason: collision with root package name */
    public final F2.e f1910f;

    /* renamed from: g  reason: collision with root package name */
    public final io.sentry.internal.debugmeta.c f1911g;

    /* renamed from: h  reason: collision with root package name */
    public final AtomicInteger f1912h;

    /* renamed from: i  reason: collision with root package name */
    public final AtomicInteger f1913i;
    public final ConcurrentHashMap j;

    /* renamed from: k  reason: collision with root package name */
    public l f1914k;

    /* renamed from: l  reason: collision with root package name */
    public final f f1915l;

    /* renamed from: m  reason: collision with root package name */
    public final f f1916m;

    /* renamed from: n  reason: collision with root package name */
    public final S2.e f1917n;

    /* renamed from: o  reason: collision with root package name */
    public volatile boolean f1918o;

    /* JADX WARNING: type inference failed for: r2v6, types: [S2.e, android.os.Handler] */
    public e(Context context, Looper looper) {
        F2.e eVar = F2.e.f1142d;
        boolean z9 = true;
        this.f1912h = new AtomicInteger(1);
        this.f1913i = new AtomicInteger(0);
        this.j = new ConcurrentHashMap(5, 0.75f, 1);
        this.f1914k = null;
        this.f1915l = new f(0);
        this.f1916m = new f(0);
        this.f1918o = true;
        this.f1909e = context;
        ? handler = new Handler(looper, this);
        Looper.getMainLooper();
        this.f1917n = handler;
        this.f1910f = eVar;
        this.f1911g = new io.sentry.internal.debugmeta.c(23);
        PackageManager packageManager = context.getPackageManager();
        if (M2.b.f3918f == null) {
            M2.b.f3918f = Boolean.valueOf((!M2.b.b() || !packageManager.hasSystemFeature("android.hardware.type.automotive")) ? false : z9);
        }
        if (M2.b.f3918f.booleanValue()) {
            this.f1918o = false;
        }
        handler.sendMessage(handler.obtainMessage(6));
    }

    public static Status d(C0029b bVar, b bVar2) {
        String valueOf = String.valueOf(bVar2);
        return new Status(17, "API: " + ((String) bVar.f1893b.f18996c) + " is not available on this device. Connection failed with: " + valueOf, bVar2.f1133c, bVar2);
    }

    public static e g(Context context) {
        e eVar;
        synchronized (f1903r) {
            try {
                if (f1904s == null) {
                    Looper looper = O.b().getLooper();
                    Context applicationContext = context.getApplicationContext();
                    Object obj = F2.e.f1141c;
                    f1904s = new e(applicationContext, looper);
                }
                eVar = f1904s;
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }

    public final void a(l lVar) {
        synchronized (f1903r) {
            try {
                if (this.f1914k != lVar) {
                    this.f1914k = lVar;
                    this.f1915l.clear();
                }
                this.f1915l.addAll(lVar.f1929f);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean b() {
        if (this.f1906b) {
            return false;
        }
        C0085q qVar = (C0085q) C0084p.b().f2542a;
        if (qVar != null && !qVar.f2544b) {
            return false;
        }
        int i6 = ((SparseIntArray) this.f1911g.f18995b).get(203400000, -1);
        if (i6 == -1 || i6 == 0) {
            return true;
        }
        return false;
    }

    public final boolean c(b bVar, int i6) {
        boolean z9;
        int i9;
        F2.e eVar = this.f1910f;
        eVar.getClass();
        Context context = this.f1909e;
        if (a.h(context)) {
            return false;
        }
        int i10 = bVar.f1132b;
        PendingIntent pendingIntent = bVar.f1133c;
        if (i10 == 0 || pendingIntent == null) {
            z9 = false;
        } else {
            z9 = true;
        }
        if (!z9) {
            pendingIntent = null;
            Intent a3 = eVar.a(context, (String) null, i10);
            if (a3 != null) {
                if (Build.VERSION.SDK_INT >= 23) {
                    i9 = 201326592;
                } else {
                    i9 = 134217728;
                }
                pendingIntent = PendingIntent.getActivity(context, 0, a3, i9);
            }
        }
        if (pendingIntent == null) {
            return false;
        }
        int i11 = GoogleApiActivity.f13183b;
        Intent intent = new Intent(context, GoogleApiActivity.class);
        intent.putExtra("pending_intent", pendingIntent);
        intent.putExtra("failing_client_id", i6);
        intent.putExtra("notify_manager", true);
        eVar.f(context, i10, PendingIntent.getActivity(context, 0, intent, d.f5275a | 134217728));
        return true;
    }

    public final o e(G2.f fVar) {
        ConcurrentHashMap concurrentHashMap = this.j;
        C0029b bVar = fVar.f1402e;
        o oVar = (o) concurrentHashMap.get(bVar);
        if (oVar == null) {
            oVar = new o(this, fVar);
            concurrentHashMap.put(bVar, oVar);
        }
        if (oVar.f1935h.m()) {
            this.f1916m.add(bVar);
        }
        oVar.m();
        return oVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x0067  */
    /* JADX WARNING: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f(f3.C0933j r9, int r10, G2.f r11) {
        /*
            r8 = this;
            if (r10 == 0) goto L_0x0077
            H2.b r3 = r11.f1402e
            boolean r11 = r8.b()
            if (r11 != 0) goto L_0x000b
            goto L_0x0047
        L_0x000b:
            I2.p r11 = I2.C0084p.b()
            java.lang.Object r11 = r11.f2542a
            I2.q r11 = (I2.C0085q) r11
            r0 = 1
            if (r11 == 0) goto L_0x0049
            boolean r1 = r11.f2544b
            if (r1 == 0) goto L_0x0047
            java.util.concurrent.ConcurrentHashMap r1 = r8.j
            java.lang.Object r1 = r1.get(r3)
            H2.o r1 = (H2.o) r1
            if (r1 == 0) goto L_0x0044
            G2.c r2 = r1.f1935h
            boolean r4 = r2 instanceof I2.C0073e
            if (r4 == 0) goto L_0x0047
            I2.e r2 = (I2.C0073e) r2
            I2.K r4 = r2.f2495v
            if (r4 == 0) goto L_0x0044
            boolean r4 = r2.g()
            if (r4 != 0) goto L_0x0044
            I2.h r11 = H2.t.a(r1, r2, r10)
            if (r11 == 0) goto L_0x0047
            int r2 = r1.f1944r
            int r2 = r2 + r0
            r1.f1944r = r2
            boolean r0 = r11.f2507c
            goto L_0x0049
        L_0x0044:
            boolean r0 = r11.f2545c
            goto L_0x0049
        L_0x0047:
            r10 = 0
            goto L_0x0065
        L_0x0049:
            H2.t r11 = new H2.t
            r1 = 0
            if (r0 == 0) goto L_0x0054
            long r4 = java.lang.System.currentTimeMillis()
            goto L_0x0055
        L_0x0054:
            r4 = r1
        L_0x0055:
            if (r0 == 0) goto L_0x005d
            long r0 = android.os.SystemClock.elapsedRealtime()
            r6 = r0
            goto L_0x005e
        L_0x005d:
            r6 = r1
        L_0x005e:
            r0 = r11
            r1 = r8
            r2 = r10
            r0.<init>(r1, r2, r3, r4, r6)
            r10 = r11
        L_0x0065:
            if (r10 == 0) goto L_0x0077
            f3.p r9 = r9.f16151a
            S2.e r11 = r8.f1917n
            r11.getClass()
            H2.m r0 = new H2.m
            r1 = 0
            r0.<init>(r11, r1)
            r9.b(r0, r10)
        L_0x0077:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: H2.e.f(f3.j, int, G2.f):void");
    }

    public final void h(b bVar, int i6) {
        if (!c(bVar, i6)) {
            S2.e eVar = this.f1917n;
            eVar.sendMessage(eVar.obtainMessage(5, i6, 0, bVar));
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:147:0x0331  */
    /* JADX WARNING: Removed duplicated region for block: B:201:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:225:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00b2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean handleMessage(android.os.Message r17) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            int r2 = r1.what
            S2.e r3 = r0.f1917n
            java.util.concurrent.ConcurrentHashMap r4 = r0.j
            I2.s r9 = I2.C0086s.f2550c
            r5 = 300000(0x493e0, double:1.482197E-318)
            r11 = 17
            r7 = 0
            r12 = 0
            r13 = 1
            switch(r2) {
                case 1: goto L_0x0403;
                case 2: goto L_0x03fc;
                case 3: goto L_0x03db;
                case 4: goto L_0x03a2;
                case 5: goto L_0x0335;
                case 6: goto L_0x02ab;
                case 7: goto L_0x02a2;
                case 8: goto L_0x03a2;
                case 9: goto L_0x0282;
                case 10: goto L_0x025b;
                case 11: goto L_0x01fd;
                case 12: goto L_0x01b3;
                case 13: goto L_0x03a2;
                case 14: goto L_0x01ac;
                case 15: goto L_0x0178;
                case 16: goto L_0x00f6;
                case 17: goto L_0x00cc;
                case 18: goto L_0x001d;
                case 19: goto L_0x0018;
                default: goto L_0x0017;
            }
        L_0x0017:
            return r7
        L_0x0018:
            r0.f1906b = r7
        L_0x001a:
            r1 = 1
            goto L_0x0436
        L_0x001d:
            java.lang.Object r1 = r1.obj
            H2.u r1 = (H2.u) r1
            long r4 = r1.f1962c
            I2.n r2 = r1.f1960a
            r14 = 0
            int r10 = r1.f1961b
            int r6 = (r4 > r14 ? 1 : (r4 == r14 ? 0 : -1))
            if (r6 != 0) goto L_0x0053
            I2.r r1 = new I2.r
            I2.n[] r3 = new I2.C0082n[r13]
            r3[r7] = r2
            java.util.List r2 = java.util.Arrays.asList(r3)
            r1.<init>(r10, r2)
            K2.c r2 = r0.f1908d
            if (r2 != 0) goto L_0x004d
            K2.c r2 = new K2.c
            G2.e r10 = G2.e.f1396b
            io.sentry.internal.debugmeta.c r8 = K2.c.f3411i
            android.content.Context r6 = r0.f1909e
            r7 = 0
            r5 = r2
            r5.<init>(r6, r7, r8, r9, r10)
            r0.f1908d = r2
        L_0x004d:
            K2.c r2 = r0.f1908d
            r2.d(r1)
            goto L_0x001a
        L_0x0053:
            I2.r r4 = r0.f1907c
            if (r4 == 0) goto L_0x007a
            java.util.List r5 = r4.f2549b
            int r4 = r4.f2548a
            if (r4 != r10) goto L_0x007c
            if (r5 == 0) goto L_0x0068
            int r4 = r5.size()
            int r5 = r1.f1963d
            if (r4 < r5) goto L_0x0068
            goto L_0x007c
        L_0x0068:
            I2.r r4 = r0.f1907c
            java.util.List r5 = r4.f2549b
            if (r5 != 0) goto L_0x0075
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r4.f2549b = r5
        L_0x0075:
            java.util.List r4 = r4.f2549b
            r4.add(r2)
        L_0x007a:
            r13 = r10
            goto L_0x00ae
        L_0x007c:
            r3.removeMessages(r11)
            I2.r r4 = r0.f1907c
            if (r4 == 0) goto L_0x007a
            int r5 = r4.f2548a
            if (r5 > 0) goto L_0x0090
            boolean r5 = r16.b()
            if (r5 == 0) goto L_0x008e
            goto L_0x0090
        L_0x008e:
            r13 = r10
            goto L_0x00ac
        L_0x0090:
            K2.c r5 = r0.f1908d
            if (r5 != 0) goto L_0x00a6
            K2.c r14 = new K2.c
            G2.e r15 = G2.e.f1396b
            android.content.Context r6 = r0.f1909e
            r7 = 0
            io.sentry.internal.debugmeta.c r8 = K2.c.f3411i
            r5 = r14
            r13 = r10
            r10 = r15
            r5.<init>(r6, r7, r8, r9, r10)
            r0.f1908d = r14
            goto L_0x00a7
        L_0x00a6:
            r13 = r10
        L_0x00a7:
            K2.c r5 = r0.f1908d
            r5.d(r4)
        L_0x00ac:
            r0.f1907c = r12
        L_0x00ae:
            I2.r r4 = r0.f1907c
            if (r4 != 0) goto L_0x001a
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r4.add(r2)
            I2.r r2 = new I2.r
            r2.<init>(r13, r4)
            r0.f1907c = r2
            android.os.Message r2 = r3.obtainMessage(r11)
            long r4 = r1.f1962c
            r3.sendMessageDelayed(r2, r4)
            goto L_0x001a
        L_0x00cc:
            I2.r r1 = r0.f1907c
            if (r1 == 0) goto L_0x001a
            int r2 = r1.f2548a
            if (r2 > 0) goto L_0x00da
            boolean r2 = r16.b()
            if (r2 == 0) goto L_0x00f2
        L_0x00da:
            K2.c r2 = r0.f1908d
            if (r2 != 0) goto L_0x00ed
            K2.c r2 = new K2.c
            G2.e r10 = G2.e.f1396b
            android.content.Context r6 = r0.f1909e
            r7 = 0
            io.sentry.internal.debugmeta.c r8 = K2.c.f3411i
            r5 = r2
            r5.<init>(r6, r7, r8, r9, r10)
            r0.f1908d = r2
        L_0x00ed:
            K2.c r2 = r0.f1908d
            r2.d(r1)
        L_0x00f2:
            r0.f1907c = r12
            goto L_0x001a
        L_0x00f6:
            java.lang.Object r1 = r1.obj
            H2.p r1 = (H2.p) r1
            H2.b r2 = r1.f1946a
            boolean r2 = r4.containsKey(r2)
            if (r2 == 0) goto L_0x001a
            H2.b r2 = r1.f1946a
            java.lang.Object r2 = r4.get(r2)
            H2.o r2 = (H2.o) r2
            java.util.ArrayList r3 = r2.f1942p
            boolean r3 = r3.remove(r1)
            if (r3 == 0) goto L_0x001a
            H2.e r3 = r2.f1945s
            S2.e r4 = r3.f1917n
            r5 = 15
            r4.removeMessages(r5, r1)
            S2.e r3 = r3.f1917n
            r4 = 16
            r3.removeMessages(r4, r1)
            java.util.LinkedList r3 = r2.f1934g
            java.util.ArrayList r4 = new java.util.ArrayList
            int r5 = r3.size()
            r4.<init>(r5)
            java.util.Iterator r5 = r3.iterator()
        L_0x0131:
            boolean r6 = r5.hasNext()
            F2.d r8 = r1.f1947b
            if (r6 == 0) goto L_0x015e
            java.lang.Object r6 = r5.next()
            H2.s r6 = (H2.s) r6
            boolean r9 = r6 instanceof H2.s
            if (r9 == 0) goto L_0x0131
            F2.d[] r9 = r6.b(r2)
            if (r9 == 0) goto L_0x0131
            int r10 = r9.length
            r11 = 0
        L_0x014b:
            if (r11 >= r10) goto L_0x0131
            r12 = r9[r11]
            boolean r12 = I2.D.j(r12, r8)
            if (r12 == 0) goto L_0x015b
            if (r11 < 0) goto L_0x0131
            r4.add(r6)
            goto L_0x0131
        L_0x015b:
            r12 = 1
            int r11 = r11 + r12
            goto L_0x014b
        L_0x015e:
            int r1 = r4.size()
        L_0x0162:
            if (r7 >= r1) goto L_0x001a
            java.lang.Object r2 = r4.get(r7)
            H2.s r2 = (H2.s) r2
            r3.remove(r2)
            G2.k r5 = new G2.k
            r5.<init>(r8)
            r2.d(r5)
            r2 = 1
            int r7 = r7 + r2
            goto L_0x0162
        L_0x0178:
            java.lang.Object r1 = r1.obj
            H2.p r1 = (H2.p) r1
            H2.b r2 = r1.f1946a
            boolean r2 = r4.containsKey(r2)
            if (r2 == 0) goto L_0x001a
            H2.b r2 = r1.f1946a
            java.lang.Object r2 = r4.get(r2)
            H2.o r2 = (H2.o) r2
            java.util.ArrayList r3 = r2.f1942p
            boolean r1 = r3.contains(r1)
            if (r1 != 0) goto L_0x0196
            goto L_0x001a
        L_0x0196:
            boolean r1 = r2.f1941o
            if (r1 != 0) goto L_0x001a
            G2.c r1 = r2.f1935h
            boolean r1 = r1.a()
            if (r1 != 0) goto L_0x01a7
            r2.m()
            goto L_0x001a
        L_0x01a7:
            r2.f()
            goto L_0x001a
        L_0x01ac:
            java.lang.Object r1 = r1.obj
            java.lang.ClassCastException r1 = kotlin.jvm.internal.j.d(r1)
            throw r1
        L_0x01b3:
            java.lang.Object r2 = r1.obj
            boolean r2 = r4.containsKey(r2)
            if (r2 == 0) goto L_0x001a
            java.lang.Object r1 = r1.obj
            java.lang.Object r1 = r4.get(r1)
            H2.o r1 = (H2.o) r1
            H2.e r2 = r1.f1945s
            S2.e r2 = r2.f1917n
            I2.D.c(r2)
            G2.c r2 = r1.f1935h
            boolean r3 = r2.a()
            if (r3 == 0) goto L_0x001a
            java.util.HashMap r3 = r1.f1938l
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L_0x001a
            io.sentry.internal.debugmeta.c r3 = r1.j
            java.lang.Object r4 = r3.f18995b
            java.util.Map r4 = (java.util.Map) r4
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L_0x01f8
            java.lang.Object r3 = r3.f18996c
            java.util.Map r3 = (java.util.Map) r3
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L_0x01f1
            goto L_0x01f8
        L_0x01f1:
            java.lang.String r1 = "Timing out service connection."
            r2.d(r1)
            goto L_0x001a
        L_0x01f8:
            r1.j()
            goto L_0x001a
        L_0x01fd:
            java.lang.Object r2 = r1.obj
            boolean r2 = r4.containsKey(r2)
            if (r2 == 0) goto L_0x001a
            java.lang.Object r1 = r1.obj
            java.lang.Object r1 = r4.get(r1)
            H2.o r1 = (H2.o) r1
            H2.e r2 = r1.f1945s
            S2.e r3 = r2.f1917n
            I2.D.c(r3)
            boolean r3 = r1.f1941o
            if (r3 == 0) goto L_0x001a
            if (r3 == 0) goto L_0x022e
            H2.e r3 = r1.f1945s
            S2.e r4 = r3.f1917n
            r5 = 11
            H2.b r6 = r1.f1936i
            r4.removeMessages(r5, r6)
            S2.e r3 = r3.f1917n
            r4 = 9
            r3.removeMessages(r4, r6)
            r1.f1941o = r7
        L_0x022e:
            int r3 = F2.f.f1143a
            android.content.Context r4 = r2.f1909e
            F2.e r2 = r2.f1910f
            int r2 = r2.b(r4, r3)
            r3 = 18
            if (r2 != r3) goto L_0x0246
            com.google.android.gms.common.api.Status r2 = new com.google.android.gms.common.api.Status
            r3 = 21
            java.lang.String r4 = "Connection timed out waiting for Google Play services update to complete."
            r2.<init>(r3, r4, r12, r12)
            goto L_0x024f
        L_0x0246:
            com.google.android.gms.common.api.Status r2 = new com.google.android.gms.common.api.Status
            r3 = 22
            java.lang.String r4 = "API failed to connect while resuming due to an unknown error."
            r2.<init>(r3, r4, r12, r12)
        L_0x024f:
            r1.b(r2)
            G2.c r1 = r1.f1935h
            java.lang.String r2 = "Timing out connection while resuming."
            r1.d(r2)
            goto L_0x001a
        L_0x025b:
            u.f r1 = r0.f1916m
            r1.getClass()
            u.a r2 = new u.a
            r2.<init>((u.f) r1)
        L_0x0265:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x027d
            java.lang.Object r3 = r2.next()
            H2.b r3 = (H2.C0029b) r3
            java.lang.Object r3 = r4.remove(r3)
            H2.o r3 = (H2.o) r3
            if (r3 == 0) goto L_0x0265
            r3.q()
            goto L_0x0265
        L_0x027d:
            r1.clear()
            goto L_0x001a
        L_0x0282:
            java.lang.Object r2 = r1.obj
            boolean r2 = r4.containsKey(r2)
            if (r2 == 0) goto L_0x001a
            java.lang.Object r1 = r1.obj
            java.lang.Object r1 = r4.get(r1)
            H2.o r1 = (H2.o) r1
            H2.e r2 = r1.f1945s
            S2.e r2 = r2.f1917n
            I2.D.c(r2)
            boolean r2 = r1.f1941o
            if (r2 == 0) goto L_0x001a
            r1.m()
            goto L_0x001a
        L_0x02a2:
            java.lang.Object r1 = r1.obj
            G2.f r1 = (G2.f) r1
            r0.e(r1)
            goto L_0x001a
        L_0x02ab:
            android.content.Context r1 = r0.f1909e
            android.content.Context r2 = r1.getApplicationContext()
            boolean r2 = r2 instanceof android.app.Application
            if (r2 == 0) goto L_0x001a
            android.content.Context r1 = r1.getApplicationContext()
            android.app.Application r1 = (android.app.Application) r1
            H2.C0031d.b(r1)
            H2.d r1 = H2.C0031d.f1896e
            H2.n r2 = new H2.n
            r2.<init>(r0)
            r1.a(r2)
            java.util.concurrent.atomic.AtomicBoolean r2 = r1.f1898b
            boolean r3 = r2.get()
            java.util.concurrent.atomic.AtomicBoolean r1 = r1.f1897a
            if (r3 != 0) goto L_0x032b
            java.lang.Boolean r3 = M2.b.f3921i
            if (r3 != 0) goto L_0x030a
            int r3 = android.os.Build.VERSION.SDK_INT
            r4 = 28
            if (r3 < r4) goto L_0x02e5
            boolean r3 = android.os.Process.isIsolated()
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            goto L_0x0308
        L_0x02e5:
            java.lang.Class<android.os.Process> r3 = android.os.Process.class
            java.lang.Class[] r4 = new java.lang.Class[r7]     // Catch:{ ReflectiveOperationException -> 0x0306 }
            java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ ReflectiveOperationException -> 0x0306 }
            java.lang.String r9 = "isIsolated"
            java.lang.reflect.Method r3 = r3.getDeclaredMethod(r9, r4)     // Catch:{ ReflectiveOperationException -> 0x0306 }
            java.lang.Object r3 = r3.invoke(r12, r8)     // Catch:{ ReflectiveOperationException -> 0x0306 }
            java.lang.Object[] r4 = new java.lang.Object[r7]     // Catch:{ ReflectiveOperationException -> 0x0306 }
            if (r3 == 0) goto L_0x02fc
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch:{ ReflectiveOperationException -> 0x0306 }
            goto L_0x0308
        L_0x02fc:
            A1.a r3 = new A1.a     // Catch:{ ReflectiveOperationException -> 0x0306 }
            java.lang.String r4 = com.bumptech.glide.c.t(r4)     // Catch:{ ReflectiveOperationException -> 0x0306 }
            r3.<init>(r4)     // Catch:{ ReflectiveOperationException -> 0x0306 }
            throw r3     // Catch:{ ReflectiveOperationException -> 0x0306 }
        L_0x0306:
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
        L_0x0308:
            M2.b.f3921i = r3
        L_0x030a:
            boolean r3 = r3.booleanValue()
            if (r3 != 0) goto L_0x0329
            android.app.ActivityManager$RunningAppProcessInfo r3 = new android.app.ActivityManager$RunningAppProcessInfo
            r3.<init>()
            android.app.ActivityManager.getMyMemoryState(r3)
            r4 = 1
            boolean r2 = r2.getAndSet(r4)
            if (r2 != 0) goto L_0x032b
            int r2 = r3.importance
            r3 = 100
            if (r2 <= r3) goto L_0x032b
            r1.set(r4)
            goto L_0x032b
        L_0x0329:
            r1 = 1
            goto L_0x032f
        L_0x032b:
            boolean r1 = r1.get()
        L_0x032f:
            if (r1 != 0) goto L_0x001a
            r0.f1905a = r5
            goto L_0x001a
        L_0x0335:
            int r2 = r1.arg1
            java.lang.Object r1 = r1.obj
            F2.b r1 = (F2.b) r1
            java.util.Collection r3 = r4.values()
            java.util.Iterator r3 = r3.iterator()
        L_0x0343:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0354
            java.lang.Object r4 = r3.next()
            H2.o r4 = (H2.o) r4
            int r5 = r4.f1939m
            if (r5 != r2) goto L_0x0343
            goto L_0x0355
        L_0x0354:
            r4 = r12
        L_0x0355:
            if (r4 == 0) goto L_0x038e
            int r2 = r1.f1132b
            r3 = 13
            if (r2 != r3) goto L_0x0383
            com.google.android.gms.common.api.Status r3 = new com.google.android.gms.common.api.Status
            F2.e r5 = r0.f1910f
            r5.getClass()
            java.util.concurrent.atomic.AtomicBoolean r5 = F2.g.f1145a
            java.lang.String r2 = F2.b.a(r2)
            java.lang.String r5 = "Error resolution was canceled by the user, original error message: "
            java.lang.String r6 = ": "
            java.lang.StringBuilder r2 = android.support.v4.media.session.h.s(r5, r2, r6)
            java.lang.String r1 = r1.f1134d
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r3.<init>(r11, r1, r12, r12)
            r4.b(r3)
            goto L_0x001a
        L_0x0383:
            H2.b r2 = r4.f1936i
            com.google.android.gms.common.api.Status r1 = d(r2, r1)
            r4.b(r1)
            goto L_0x001a
        L_0x038e:
            java.lang.String r1 = "Could not find API instance "
            java.lang.String r3 = " while trying to fail enqueued calls."
            java.lang.String r1 = A1.c.g(r2, r1, r3)
            java.lang.Exception r2 = new java.lang.Exception
            r2.<init>()
            java.lang.String r3 = "GoogleApiManager"
            android.util.Log.wtf(r3, r1, r2)
            goto L_0x001a
        L_0x03a2:
            java.lang.Object r1 = r1.obj
            H2.v r1 = (H2.v) r1
            G2.f r2 = r1.f1966c
            H2.b r2 = r2.f1402e
            java.lang.Object r2 = r4.get(r2)
            H2.o r2 = (H2.o) r2
            if (r2 != 0) goto L_0x03b8
            G2.f r2 = r1.f1966c
            H2.o r2 = r0.e(r2)
        L_0x03b8:
            G2.c r3 = r2.f1935h
            boolean r3 = r3.m()
            H2.s r4 = r1.f1964a
            if (r3 == 0) goto L_0x03d6
            java.util.concurrent.atomic.AtomicInteger r3 = r0.f1913i
            int r3 = r3.get()
            int r1 = r1.f1965b
            if (r3 == r1) goto L_0x03d6
            com.google.android.gms.common.api.Status r1 = f1901p
            r4.c(r1)
            r2.q()
            goto L_0x001a
        L_0x03d6:
            r2.n(r4)
            goto L_0x001a
        L_0x03db:
            java.util.Collection r1 = r4.values()
            java.util.Iterator r1 = r1.iterator()
        L_0x03e3:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x001a
            java.lang.Object r2 = r1.next()
            H2.o r2 = (H2.o) r2
            H2.e r3 = r2.f1945s
            S2.e r3 = r3.f1917n
            I2.D.c(r3)
            r2.f1943q = r12
            r2.m()
            goto L_0x03e3
        L_0x03fc:
            java.lang.Object r1 = r1.obj
            java.lang.ClassCastException r1 = kotlin.jvm.internal.j.d(r1)
            throw r1
        L_0x0403:
            java.lang.Object r1 = r1.obj
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            r2 = 1
            if (r2 == r1) goto L_0x040f
            goto L_0x0411
        L_0x040f:
            r5 = 10000(0x2710, double:4.9407E-320)
        L_0x0411:
            r0.f1905a = r5
            r1 = 12
            r3.removeMessages(r1)
            java.util.Set r2 = r4.keySet()
            java.util.Iterator r2 = r2.iterator()
        L_0x0420:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x001a
            java.lang.Object r4 = r2.next()
            H2.b r4 = (H2.C0029b) r4
            android.os.Message r4 = r3.obtainMessage(r1, r4)
            long r5 = r0.f1905a
            r3.sendMessageDelayed(r4, r5)
            goto L_0x0420
        L_0x0436:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: H2.e.handleMessage(android.os.Message):boolean");
    }
}
